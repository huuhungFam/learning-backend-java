package com.learning.product;

import com.learning.config.SecurityConfig;
import com.learning.security.CustomUserDetailsService;
import com.learning.security.JwtAuthenticationEntryPoint;
import com.learning.security.JwtAuthenticationFilter;
import com.learning.security.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Dùng SecurityConfig thật để giữ cả JWT filter và @PreAuthorize trong MVC slice.
@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class, JwtAuthenticationEntryPoint.class})
class ProductControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean ProductService productService;
    @MockitoBean JwtTokenProvider tokenProvider;
    @MockitoBean CustomUserDetailsService userDetailsService;

    @Test
    @WithMockUser(authorities = "PRODUCT_READ")
    void getOne_WhenFound_ReturnsMappedData() throws Exception {
        ProductResponse product = new ProductResponse();
        product.setId(1L);
        product.setName("Test Product");
        when(productService.getById(1L)).thenReturn(product);
        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.name").value("Test Product"));
    }

    @Test
    @WithMockUser(authorities = "PRODUCT_WRITE")
    void create_WithBlankName_ReturnsFieldErrorBeforeCallingService() throws Exception {
        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":" ","price":100,"stockQuantity":1,"categoryId":1}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("SYS_4000"))
                .andExpect(jsonPath("$.fieldErrors.name").exists());
        verifyNoInteractions(productService);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0.001", "10000000000000"})
    @WithMockUser(authorities = "PRODUCT_WRITE")
    void create_WithPriceOutsideDatabasePrecision_ReturnsFieldError(String price) throws Exception {
        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Test Price","price":%s,"stockQuantity":1,"categoryId":1}
                                """.formatted(price)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.price").exists());
        verifyNoInteractions(productService);
    }

    @Test
    @WithMockUser(authorities = "PRODUCT_READ")
    void create_WithoutWritePermission_Returns403() throws Exception {
        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Test Product","price":100,"stockQuantity":1,"categoryId":1}
                                """))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("AUTH_1009"));
        verifyNoInteractions(productService);
    }

    @Test
    void getOne_WithoutAuthentication_Returns401() throws Exception {
        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("AUTH_1008"));
        verifyNoInteractions(productService);
    }
}
