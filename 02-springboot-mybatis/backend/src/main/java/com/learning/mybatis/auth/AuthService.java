// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

// Customer: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.customer.Customer;
// CustomerMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.customer.CustomerMapper;
// CurrentUser: Helper lấy ID và quyền của người gọi.
import com.learning.mybatis.security.CurrentUser;
// JwtService: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.security.JwtService;
// StandardCharsets: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.nio.charset.StandardCharsets;
// MessageDigest: SHA-256 token trước khi lưu DB.
import java.security.MessageDigest;
// NoSuchAlgorithmException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.security.NoSuchAlgorithmException;
// SecureRandom: Sinh bytes khó đoán cho refresh token.
import java.security.SecureRandom;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;
// ZoneOffset: Cung cấp mốc giờ UTC.
import java.time.ZoneOffset;
// Base64: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Base64;
// HexFormat: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.HexFormat;
// Locale: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Locale;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// PasswordEncoder: Hợp đồng hash/đối chiếu password.
import org.springframework.security.crypto.password.PasswordEncoder;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Điều phối đăng ký, login, refresh và logout trong transaction.
public class AuthService { // Khai báo class AuthService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private static final SecureRandom RANDOM = new SecureRandom(); // Nguồn ngẫu nhiên mật mã, không dùng Random thường cho token.
    private final AuthMapper mapper; // SQL users/roles/tokens.
    private final CustomerMapper customers; // Đăng ký đồng thời tạo hồ sơ khách.
    private final PasswordEncoder passwords; // Spring bean BCrypt.
    private final JwtService jwt; // Tạo access token có chữ ký.
    private final CurrentUser current; // Xác định user gọi logout/me.
    public AuthService(AuthMapper mapper, CustomerMapper customers, PasswordEncoder passwords, JwtService jwt, CurrentUser current) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.mapper = mapper; // Dependency đầu tiên do constructor nhận.
        this.customers = customers; // Cùng datasource nên dùng chung transaction.
        this.passwords = passwords; // Không tự viết thuật toán hash password.
        this.jwt = jwt; // Tách việc ký JWT khỏi nghiệp vụ.
        this.current = current; // Không nhận userId từ body logout.
    } // Kết thúc constructor.
    @Transactional // Nếu tạo Customer lỗi thì User/role cũng rollback.
    public AccountResponse register(RegisterRequest request) { // Tạo account và Customer cùng transaction.
        UserAccount user = createAccount(request.getEmail(), request.getPassword(), request.getFullName(), "USER"); // Client không có field role để tự nâng quyền.
        return account(user); // Response không chứa passwordHash.
    } // Kết thúc register.
    @Transactional // Login mới thu hồi refresh token cũ rồi cấp một cặp mới.
    public TokenResponse login(LoginRequest request) { // Kiểm password/active rồi cấp cặp token.
        if (request.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) { throw invalidCredentials(); } // BCrypt giới hạn theo bytes; input Unicode quá dài là login sai, không phải lỗi server.
        UserAccount found = mapper.findByEmail(normalize(request.getEmail())).orElseThrow(this::invalidCredentials); // Cùng lỗi cho email thiếu hoặc password sai.
        if (!passwords.matches(request.getPassword(), found.getPasswordHash())) { throw invalidCredentials(); } // BCrypt so sánh password với hash và salt.
        UserAccount user = mapper.lockUser(found.getId()).orElseThrow(this::invalidCredentials); // Giữ khóa dòng DB khi đổi token; không đổi trạng thái active của tài khoản.
        if (!user.isActive()) { throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Tài khoản đã bị khóa"); } // Password đúng vẫn không vượt được active=false.
        mapper.revokeAll(user.getId()); // Chính sách một phiên refresh hiện hành cho bản học.
        return tokens(user); // Tạo access token và refresh token thô cho client.
    } // Kết thúc login.
    @Transactional // Rotation là một use case nguyên tử.
    public TokenResponse refresh(RefreshRequest request) { // Rotation token với khóa và kiểm expiration/revoked.
        String hash = hash(request.getRefreshToken()); // Query bằng hash, không lưu raw token vào DB.
        RefreshTokenRow lookup = mapper.findRefresh(hash).orElseThrow(this::invalidRefresh); // Lần đọc này chỉ để biết userId.
        UserAccount user = mapper.lockUser(lookup.getUserId()).orElseThrow(this::invalidRefresh); // Giữ khóa dòng User trước dòng token, cùng thứ tự với login/logout.
        RefreshTokenRow token = mapper.lockRefresh(hash).orElseThrow(this::invalidRefresh); // Request refresh thứ hai phải đợi request đầu commit.
        if (!user.isActive()) { throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Tài khoản đã bị khóa"); } // Không gia hạn cho tài khoản đã khóa.
        if (token.isRevoked() || !token.getExpiresAt().isAfter(now())) { throw invalidRefresh(); } // Token đã dùng hoặc hết hạn không được cấp lại.
        mapper.revokeOne(token.getId()); // Thu hồi token cũ trong cùng transaction với token mới.
        return tokens(user); // Client phải thay refresh token cũ bằng giá trị mới nhận.
    } // Kết thúc refresh.
    @Transactional // Logout ảnh hưởng mọi refresh token của user hiện tại.
    public void logout() { // Thu hồi refresh của user hiện tại.
        Long id = current.id(); // Danh tính từ token, không tin body.
        mapper.lockUser(id).orElseThrow(this::invalidCredentials); // Khóa dòng DB tạm thời theo cùng thứ tự với refresh, không vô hiệu hóa tài khoản.
        mapper.revokeAll(id); // Access token vẫn sống tới expiration; client đồng thời phải xóa bản đang giữ.
    } // Kết thúc logout.
    @Transactional(readOnly = true) // Đọc thông tin tài khoản và quyền hiện tại.
    public AccountResponse me() { return account(mapper.findById(current.id()).orElseThrow(this::invalidCredentials)); } // Không serialize UserAccount.
    @Transactional // Thay role và thu hồi phiên trong một transaction.
    public void replaceRoles(Long id, RolesRequest request) { // Thay toàn bộ role của user khác và thu hồi refresh token cũ.
        if (id.equals(current.id())) { throw new ResponseStatusException(HttpStatus.CONFLICT, "Dùng tài khoản quản trị khác để đổi role của chính bạn"); } // Tránh tự tước quyền đang dùng.
        mapper.lockUser(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy tài khoản")); // Khóa user mục tiêu.
        for (String role : request.getRoles()) { // Kiểm tra toàn bộ input trước khi xóa role cũ.
            if (!mapper.roleExists(role)) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role không hợp lệ: " + role); } // Role có tên cố định từ migration.
        } // Kết thúc kiểm tra role.
        mapper.clearRoles(id); // Bắt đầu thay toàn bộ tập role.
        for (String role : request.getRoles()) { mapper.assignRole(id, role); } // Ghi bảng nối, không đổi bảng định nghĩa role.
        mapper.revokeAll(id); // Phiên refresh cũ không tiếp tục sau thay đổi quyền.
    } // Kết thúc replaceRoles.
    @Transactional // Khóa user tác động đồng thời refresh token.
    public void setActive(Long id, boolean active) { // Gán field active; setter không tự validate hay ghi DB.
        if (id.equals(current.id())) { throw new ResponseStatusException(HttpStatus.CONFLICT, "Không tự đổi trạng thái tài khoản đang dùng"); } // Tránh tự khóa tài khoản quản trị.
        mapper.lockUser(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy tài khoản")); // Bảo đảm user tồn tại.
        mapper.updateActive(id, active); // Filter sẽ đọc cờ mới ở request kế tiếp.
        if (!active) { mapper.revokeAll(id); } // Khóa user đồng thời cắt khả năng refresh.
    } // Kết thúc setActive.
    @Transactional // Runner gọi qua Spring proxy nên annotation này thực sự mở transaction.
    public void bootstrapAdmin(String email, String password) { // Tạo admin local nếu email chưa có; không reset tài khoản cũ.
        if (mapper.findByEmail(normalize(email)).isEmpty()) { // Không reset password của admin đã tồn tại.
            createAccount(email, password, "Local Administrator", "ADMIN"); // Chỉ dành cho bootstrap local có cấu hình bật.
        } // Kết thúc tạo tài khoản mẫu.
    } // Kết thúc bootstrapAdmin.
    private UserAccount createAccount(String email, String password, String fullName, String role) { // Ghi User, role và Customer trong transaction của caller.
        String normalized = normalize(email); // Cùng quy tắc email cho register và login.
        if (mapper.findByEmail(normalized).isPresent()) { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email đã có tài khoản"); } // Unique DB vẫn bảo vệ race hai request.
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mật khẩu UTF-8 không được vượt 72 bytes khi dùng BCrypt"); } // BCrypt giới hạn theo bytes, không chỉ số ký tự.
        UserAccount user = new UserAccount(); // Tạo object chưa có ID.
        user.setEmail(normalized); // Email đăng nhập đã chuẩn hóa.
        user.setPasswordHash(passwords.encode(password)); // Chỉ hash được lưu, không log raw password.
        user.setFullName(fullName.trim()); // Bỏ khoảng trắng ngoài tên.
        user.setActive(true); // Tài khoản mới hoạt động.
        mapper.insertUser(user); // MyBatis gán generated ID.
        mapper.assignRole(user.getId(), role); // Role do server quyết định.
        Customer customer = new Customer(); // Hồ sơ nghiệp vụ riêng với tài khoản bảo mật.
        customer.setUserId(user.getId()); // Liên kết một-một tùy chọn.
        customer.setFullName(user.getFullName()); // Dữ liệu ban đầu từ đăng ký.
        customer.setEmail(normalized); // Contact email có thể được người dùng sửa sau này.
        customer.setActive(true); // Có thể tự đặt hàng ngay.
        customers.insert(customer); // Nếu email đã thuộc guest khác, unique conflict rollback toàn bộ đăng ký.
        return user; // ID hiện đã có giá trị.
    } // Kết thúc createAccount.
    private TokenResponse tokens(UserAccount user) { // Tạo refresh ngẫu nhiên, lưu hash, tạo access JWT.
        byte[] bytes = new byte[32]; // 32 bytes tương đương 256 bit ngẫu nhiên.
        RANDOM.nextBytes(bytes); // Sinh token khó đoán.
        String raw = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes); // Dạng URL-safe thuận tiện gửi JSON.
        RefreshTokenRow row = new RefreshTokenRow(); // Bản ghi token dài hạn.
        row.setUserId(user.getId()); // Gắn chủ sở hữu.
        row.setTokenHash(hash(raw)); // Database chỉ nhận SHA-256.
        row.setExpiresAt(now().plusDays(7)); // Refresh token sống 7 ngày trong bản học.
        mapper.insertRefresh(row); // Lưu cùng transaction đang xử lý.
        return new TokenResponse(jwt.create(user), raw, "Bearer", jwt.expiresIn()); // Chỉ client nhận raw token.
    } // Kết thúc tokens.
    private AccountResponse account(UserAccount user) { // Mapping user và quyền thành DTO không có passwordHash.
        return new AccountResponse(user.getId(), user.getEmail(), user.getFullName(), mapper.roles(user.getId()), mapper.permissions(user.getId())); // Chọn field an toàn để xuất API.
    } // Kết thúc mapping tài khoản.
    private String normalize(String email) { return email.trim().toLowerCase(Locale.ROOT); } // Không phụ thuộc locale máy chạy.
    private LocalDateTime now() { return LocalDateTime.now(ZoneOffset.UTC); } // So sánh token theo một múi giờ thống nhất.
    private String hash(String raw) { // SHA-256 token entropy cao thành hex.
        try { // SHA-256 là thuật toán tiêu chuẩn có trong Java runtime.
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(raw.getBytes(StandardCharsets.UTF_8))); // Hash token entropy cao, không dùng cách này thay BCrypt cho password.
        } catch (NoSuchAlgorithmException exception) { // Nếu JVM thiếu SHA-256 thì đó là lỗi cấu hình/runtime nghiêm trọng.
            throw new IllegalStateException("JVM không hỗ trợ SHA-256", exception); // Giữ cause để debug phía server.
        } // Kết thúc xử lý thuật toán.
    } // Kết thúc hash.
    private ResponseStatusException invalidCredentials() { return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email hoặc mật khẩu không đúng"); } // Tránh tiết lộ email có tồn tại hay không qua message.
    private ResponseStatusException invalidRefresh() { return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token không hợp lệ, đã dùng hoặc hết hạn"); } // Client cần login lại khi gặp lỗi này.
} // Kết thúc AuthService.

