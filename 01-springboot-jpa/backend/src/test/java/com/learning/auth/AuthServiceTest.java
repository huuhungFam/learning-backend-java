package com.learning.auth;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.security.CustomUserDetails;
import com.learning.security.JwtTokenProvider;
import com.learning.token.RefreshTokenRepository;
import com.learning.token.RefreshToken;
import com.learning.user.Role;
import com.learning.user.RoleRepository;
import com.learning.user.User;
import com.learning.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Test
    void refresh_ValidToken_LocksUserBeforeRotationAndStoresOnlyHash() {
        User user = new User();
        user.setId(9L);
        user.setEmail("refresh@example.com");
        user.setPassword("hash");
        user.setActive(true);
        RefreshToken oldToken = new RefreshToken();
        oldToken.setUser(user);
        oldToken.setExpiryDate(LocalDateTime.now().plusDays(1));
        when(refreshTokenRepository.findUserIdByToken(anyString())).thenReturn(Optional.of(9L));
        when(userRepository.findByIdForUpdate(9L)).thenReturn(Optional.of(user));
        when(refreshTokenRepository.findByTokenForUpdate(anyString())).thenReturn(Optional.of(oldToken));
        when(tokenProvider.generateToken(any(Authentication.class))).thenReturn("new-access");
        TokenRefreshRequest request = new TokenRefreshRequest();
        request.setRefreshToken("raw-old-token");

        TokenResponse result = authService.refreshToken(request);

        assertEquals("new-access", result.getAccessToken());
        assertNotEquals(request.getRefreshToken(), result.getRefreshToken());
        assertTrue(oldToken.isRevoked());
        var stored = org.mockito.ArgumentCaptor.forClass(RefreshToken.class);
        var locks = inOrder(userRepository, refreshTokenRepository);
        locks.verify(refreshTokenRepository).findUserIdByToken(anyString());
        locks.verify(userRepository).findByIdForUpdate(9L);
        locks.verify(refreshTokenRepository).findByTokenForUpdate(anyString());
        locks.verify(refreshTokenRepository).save(stored.capture());
        assertNotEquals(result.getRefreshToken(), stored.getValue().getToken());
        assertTrue(stored.getValue().getToken().matches("[a-f0-9]{64}"));
    }

    @Test
    void refresh_TokenRevokedWhileWaitingForUserLock_DoesNotIssueNewSession() {
        User user = new User();
        user.setId(9L);
        RefreshToken revoked = new RefreshToken();
        revoked.setRevoked(true);
        when(refreshTokenRepository.findUserIdByToken(anyString())).thenReturn(Optional.of(9L));
        when(userRepository.findByIdForUpdate(9L)).thenReturn(Optional.of(user));
        when(refreshTokenRepository.findByTokenForUpdate(anyString())).thenReturn(Optional.of(revoked));
        TokenRefreshRequest request = new TokenRefreshRequest();
        request.setRefreshToken("old-session");

        AppException error = assertThrows(AppException.class, () -> authService.refreshToken(request));

        assertEquals(ErrorCode.REFRESH_TOKEN_REVOKED, error.getErrorCode());
        verifyNoInteractions(tokenProvider);
        verify(refreshTokenRepository, never()).save(any());
    }

    @Test
    void refresh_ExpiredToken_DoesNotIssueOrPretendToDeleteToken() {
        User user = new User();
        RefreshToken expired = new RefreshToken();
        expired.setExpiryDate(LocalDateTime.now().minusDays(1));
        when(refreshTokenRepository.findUserIdByToken(anyString())).thenReturn(Optional.of(9L));
        when(userRepository.findByIdForUpdate(9L)).thenReturn(Optional.of(user));
        when(refreshTokenRepository.findByTokenForUpdate(anyString())).thenReturn(Optional.of(expired));
        TokenRefreshRequest request = new TokenRefreshRequest();
        request.setRefreshToken("expired-token");

        AppException error = assertThrows(AppException.class, () -> authService.refreshToken(request));

        assertEquals(ErrorCode.REFRESH_TOKEN_EXPIRED, error.getErrorCode());
        verifyNoInteractions(tokenProvider);
        verify(refreshTokenRepository, never()).save(any());
        verify(refreshTokenRepository, never()).delete(any());
    }

    @Mock private AuthenticationManager authenticationManager;
    @Mock private UserRepository userRepository;
    @Mock private RoleRepository roleRepository;
    @Mock private CustomerRepository customerRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtTokenProvider tokenProvider;
    @Mock private RefreshTokenRepository refreshTokenRepository;

    @InjectMocks
    private AuthService authService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(authService, "refreshTokenDurationMs", 86400000L);
    }

    @Test
    void register_Success() {
        // Arrange
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@test.com");
        request.setPassword("123456");
        request.setFullName("Test User");

        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        
        Role userRole = new Role(1L, "USER");
        when(roleRepository.findByName("USER")).thenReturn(Optional.of(userRole));

        // Act
        authService.register(request);

        // Assert
        verify(userRepository, times(1)).save(any(User.class));
        verify(customerRepository, times(1)).save(any(Customer.class));
    }

    @Test
    void register_EmailExists_ThrowsAppException() {
        // Arrange
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@test.com");

        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        // Act & Assert
        AppException exception = assertThrows(AppException.class, () -> authService.register(request));
        assertEquals(ErrorCode.EMAIL_ALREADY_EXISTS, exception.getErrorCode());
    }
}
