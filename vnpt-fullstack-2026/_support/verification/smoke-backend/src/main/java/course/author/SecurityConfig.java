package course.author;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Configuration
class SecurityConfig {
 @Bean UserDetailsService users() {
  var encoder=org.springframework.security.crypto.factory.PasswordEncoderFactories.createDelegatingPasswordEncoder();
  return new InMemoryUserDetailsManager(
   User.withUsername("one").password(encoder.encode("demo-one-only")).roles("USER").build(),
   User.withUsername("two").password(encoder.encode("demo-two-only")).roles("USER").build());
 }
 @Bean SecurityFilterChain chain(HttpSecurity http) throws Exception {
  return http.authorizeHttpRequests(a->a.requestMatchers("/api/auth/csrf").permitAll().anyRequest().authenticated())
   .csrf(c->c.spa())
   .exceptionHandling(e->e.authenticationEntryPoint((q,r,x)->r.setStatus(401)).accessDeniedHandler((q,r,x)->r.setStatus(403)))
   .formLogin(f->f.loginProcessingUrl("/api/auth/login")
    .successHandler((q,r,a)->r.setStatus(200)).failureHandler((q,r,x)->r.setStatus(401)).permitAll())
   .logout(l->l.logoutUrl("/api/auth/logout").logoutSuccessHandler((q,r,a)->r.setStatus(204)))
   .build();
 }
}
