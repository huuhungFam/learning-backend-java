package com.learning;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.auth.LoginRequest;
import com.learning.user.User;
import com.learning.user.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration test: bật cả Spring Context, chạy Flyway trên H2 test DB,
 * rồi gọi API thật bằng MockMvc giống như một request HTTP từ frontend.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class IntegrationTest {

    @Test
    void orderTotalExceedsLimit_ReturnsBusinessErrorAndLeavesDatabaseUnchanged() throws Exception {
        String token = loginAndGetAccessToken("admin@example.com", "Admin@123");
        long productId = createBoundaryProduct(token, "9999999999999.99", 2);
        Long ordersBefore = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Long.class);
        mockMvc.perform(post("/api/v1/orders")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerId":1,"shippingAddress":"Boundary test",
                                 "items":[{"productId":%d,"quantity":2}]}
                                """.formatted(productId)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("ORD_5006"));
        org.junit.jupiter.api.Assertions.assertEquals(ordersBefore,
                jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Long.class));
        org.junit.jupiter.api.Assertions.assertEquals(2,
                jdbcTemplate.queryForObject("SELECT stock_quantity FROM products WHERE id = ?", Integer.class, productId));
    }

    @Test
    void cancelBeyondStockCapacity_ReturnsBusinessErrorAndKeepsOrderPending() throws Exception {
        String token = loginAndGetAccessToken("admin@example.com", "Admin@123");
        long productId = createBoundaryProduct(token, "1.00", 1);
        String body = mockMvc.perform(post("/api/v1/orders")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerId":1,"shippingAddress":"Boundary test",
                                 "items":[{"productId":%d,"quantity":1}]}
                                """.formatted(productId)))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long orderId = objectMapper.readTree(body).path("data").path("id").asLong();
        // Mô phỏng nhập kho sau khi bán, đưa số tồn đến mức tối đa của cột INTEGER.
        jdbcTemplate.update("UPDATE products SET stock_quantity = ? WHERE id = ?", Integer.MAX_VALUE, productId);
        mockMvc.perform(patch("/api/v1/orders/{id}/status", orderId)
                        .header("Authorization", "Bearer " + token).queryParam("status", "CANCELLED"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("ORD_5007"));
        org.junit.jupiter.api.Assertions.assertEquals("PENDING",
                jdbcTemplate.queryForObject("SELECT status FROM orders WHERE id = ?", String.class, orderId));
        org.junit.jupiter.api.Assertions.assertEquals(Integer.MAX_VALUE,
                jdbcTemplate.queryForObject("SELECT stock_quantity FROM products WHERE id = ?", Integer.class, productId));
    }

    private long createBoundaryProduct(String token, String price, int stock) throws Exception {
        String body = mockMvc.perform(post("/api/v1/products")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(java.util.Map.of(
                                "name", "Boundary-" + UUID.randomUUID(), "price", new java.math.BigDecimal(price),
                                "stockQuantity", stock, "categoryId", 1))))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return objectMapper.readTree(body).path("data").path("id").asLong();
    }

    @Test
    void logout_RevokesRotatedRefreshToken_ButAccessTokenRemainsValidUntilExpiry() throws Exception {
        JsonNode initial = login("staff@example.com", "Staff@123");
        String refreshed = mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(java.util.Map.of(
                                "refreshToken", initial.path("data").path("refreshToken").asText()))))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        JsonNode tokens = objectMapper.readTree(refreshed).path("data");
        String accessToken = tokens.path("accessToken").asText();
        mockMvc.perform(post("/api/v1/auth/logout").header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk());
        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(java.util.Map.of(
                                "refreshToken", tokens.path("refreshToken").asText()))))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH_1006"));
        mockMvc.perform(get("/api/v1/products").header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk());
    }

    @Test
    void newLogin_RevokesPreviousRefreshToken() throws Exception {
        String previous = login("staff@example.com", "Staff@123")
                .path("data").path("refreshToken").asText();
        login("staff@example.com", "Staff@123");
        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(java.util.Map.of("refreshToken", previous))))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH_1006"));
    }

    @Test
    @org.junit.jupiter.api.extension.ExtendWith(org.springframework.boot.test.system.OutputCaptureExtension.class)
    void invalidRegistration_DoesNotLogRejectedPassword(
            org.springframework.boot.test.system.CapturedOutput output) throws Exception {
        String rejectedPassword = "private-password-marker-".repeat(7);
        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(java.util.Map.of(
                                "email", "invalid-length@example.com", "password", rejectedPassword,
                                "fullName", "Validation Test"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.password").exists());
        org.junit.jupiter.api.Assertions.assertFalse(output.getAll().contains(rejectedPassword));
    }

    @Test
    void createOrder_WithNullItem_ReturnsValidationErrorWithoutChangingStock() throws Exception {
        String accessToken = loginAndGetAccessToken("user@example.com", "User@123");
        Integer stockBefore = jdbcTemplate.queryForObject(
                "SELECT stock_quantity FROM products WHERE id = 1", Integer.class);
        mockMvc.perform(post("/api/v1/orders")
                        .header("Authorization", "Bearer " + accessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"shippingAddress":"123 Test Street","items":[null]}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("SYS_4000"))
                .andExpect(jsonPath("$.fieldErrors").isNotEmpty());
        org.junit.jupiter.api.Assertions.assertEquals(stockBefore, jdbcTemplate.queryForObject(
                "SELECT stock_quantity FROM products WHERE id = 1", Integer.class));
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void login_WithSeededAdmin_ReturnsTokenPair() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail("admin@example.com");
        request.setPassword("Admin@123");

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.data.accessToken").isNotEmpty())
                .andExpect(jsonPath("$.data.refreshToken").isNotEmpty())
                .andExpect(jsonPath("$.data.tokenType").value("Bearer"));
    }

    @Test
    void login_WithWrongPassword_Returns401Contract() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail("admin@example.com");
        request.setPassword("wrong-password");

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH_1010"));
    }

    @Test
    void protectedEndpoint_WithoutToken_ReturnsUnauthorizedContract() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .header("X-Request-Id", "client-401-test"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.code").value("AUTH_1008"))
                .andExpect(header().string("X-Request-Id", "client-401-test"));
    }

    @Test
    void protectedEndpoint_WithInvalidToken_ReturnsUnauthorizedContract() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .header("Authorization", "Bearer invalid.jwt.token"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.code").value("AUTH_1008"));
    }

    @Test
    void normalUser_CanViewOwnOrders_ButCannotViewAllOrders() throws Exception {
        String accessToken = loginAndGetAccessToken("user@example.com", "User@123");

        mockMvc.perform(get("/api/v1/orders/me")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.page").value(1));

        mockMvc.perform(get("/api/v1/orders")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isForbidden());
    }

    @Test
    void normalUser_CannotCreateOrderForAnotherCustomer() throws Exception {
        String accessToken = loginAndGetAccessToken("user@example.com", "User@123");
        String body = """
                {
                  "customerId": 2,
                  "shippingAddress": "123 Test Street",
                  "items": [{"productId": 1, "quantity": 1}]
                }
                """;

        mockMvc.perform(post("/api/v1/orders")
                        .header("Authorization", "Bearer " + accessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("ORD_5003"));
    }

    @Test
    void refreshToken_IsRotated_AndOldTokenCannotBeReused() throws Exception {
        JsonNode login = login("staff@example.com", "Staff@123");
        String oldRefreshToken = login.path("data").path("refreshToken").asText();
        String refreshBody = objectMapper.writeValueAsString(
                java.util.Map.of("refreshToken", oldRefreshToken)
        );

        String refreshedResponse = mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(refreshBody))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        String newRefreshToken = objectMapper.readTree(refreshedResponse)
                .path("data").path("refreshToken").asText();
        org.junit.jupiter.api.Assertions.assertNotEquals(oldRefreshToken, newRefreshToken);

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(refreshBody))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH_1006"));
    }

    @Test
    void registeredUser_CanCreateOwnOrder_WithoutKnowingCustomerId() throws Exception {
        String email = "new.learner@example.com";
        String password = "Learning@123";
        String registerBody = """
                {
                  "email": "%s",
                  "password": "%s",
                  "fullName": "New Learner"
                }
                """.formatted(email, password);

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerBody))
                .andExpect(status().isCreated());

        String accessToken = loginAndGetAccessToken(email, password);
        String orderBody = """
                {
                  "shippingAddress": "123 Learning Street",
                  "items": [{"productId": 1, "quantity": 1}]
                }
                """;

        String createResponse = mockMvc.perform(post("/api/v1/orders")
                        .header("Authorization", "Bearer " + accessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.customerName").value("New Learner"))
                .andExpect(jsonPath("$.data.totalAmount").value(1200.0))
                .andReturn().getResponse().getContentAsString();

        long orderId = objectMapper.readTree(createResponse).path("data").path("id").asLong();
        org.junit.jupiter.api.Assertions.assertEquals(email, jdbcTemplate.queryForObject(
                "SELECT created_by FROM orders WHERE id = ?", String.class, orderId));
        String adminToken = loginAndGetAccessToken("admin@example.com", "Admin@123");
        mockMvc.perform(patch("/api/v1/orders/{id}/status", orderId)
                        .queryParam("status", "CANCELLED")
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("CANCELLED"));
    }

    @Test
    void disabledAccount_CannotKeepUsingAnUnexpiredAccessToken() throws Exception {
        String accessToken = loginAndGetAccessToken("user@example.com", "User@123");
        User user = userRepository.findByEmail("user@example.com").orElseThrow();
        user.setActive(false);
        userRepository.saveAndFlush(user);

        try {
            mockMvc.perform(get("/api/v1/products")
                            .header("Authorization", "Bearer " + accessToken))
                    .andExpect(status().isForbidden())
                    .andExpect(jsonPath("$.code").value("AUTH_1011"));
        } finally {
            user.setActive(true);
            userRepository.saveAndFlush(user);
        }
    }

    @Test
    void missingRequiredStatusParameter_Returns400InsteadOf500() throws Exception {
        String accessToken = loginAndGetAccessToken("admin@example.com", "Admin@123");

        mockMvc.perform(patch("/api/v1/orders/1/status")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("SYS_4001"));
    }

    @Test
    void nonPositivePathId_Returns400InsteadOfNotFound() throws Exception {
        String accessToken = loginAndGetAccessToken("admin@example.com", "Admin@123");

        mockMvc.perform(get("/api/v1/products/0")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("SYS_4000"));
    }

    @Test
    void unsafeRequestId_IsReplacedWithServerGeneratedUuid() throws Exception {
        String responseRequestId = mockMvc.perform(get("/actuator/health")
                        .header("X-Request-Id", "unsafe request id"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getHeader("X-Request-Id");

        assertNotEquals("unsafe request id", responseRequestId);
        assertDoesNotThrow(() -> UUID.fromString(responseRequestId));
    }

    @Test
    void corsPreflight_AllowsAndExposesRequestIdHeader() throws Exception {
        mockMvc.perform(options("/api/v1/products")
                        .header("Origin", "http://localhost:5173")
                        .header("Access-Control-Request-Method", "GET")
                        .header("Access-Control-Request-Headers", "X-Request-Id"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"))
                .andExpect(header().string("Access-Control-Allow-Headers", containsString("X-Request-Id")))
                .andExpect(header().string("Access-Control-Expose-Headers", containsString("X-Request-Id")));
    }

    @Test
    void databaseConstraint_RejectsNegativeProductStock() {
        assertThrows(DataIntegrityViolationException.class, () -> jdbcTemplate.update("""
                INSERT INTO products (category_id, name, price, stock_quantity, active)
                VALUES (1, 'Invalid negative stock', 100, -1, true)
                """));
    }

    @Test
    void unknownAuthenticatedApi_Returns404Contract() throws Exception {
        String accessToken = loginAndGetAccessToken("admin@example.com", "Admin@123");

        mockMvc.perform(get("/api/v1/not-existing")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("SYS_4040"));
    }

    private String loginAndGetAccessToken(String email, String password) throws Exception {
        return login(email, password).path("data").path("accessToken").asText();
    }

    private JsonNode login(String email, String password) throws Exception {
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword(password);
        String response = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return objectMapper.readTree(response);
    }
}
