package com.shoestore.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        // Tài nguyên công khai
                        .requestMatchers("/login", "/register", "/css/**", "/js/**", "/images/**", "/error", "/403").permitAll()

                        // Chỉ ADMIN được Thêm / Sửa / Xóa Hãng, Danh mục, Sản phẩm, Biến thể & Xóa đơn hàng
                        .requestMatchers("/brands/new", "/brands/save", "/brands/*/edit", "/brands/*/delete").hasRole("ADMIN")
                        .requestMatchers("/categories/new", "/categories/save", "/categories/*/edit", "/categories/*/delete").hasRole("ADMIN")
                        .requestMatchers("/products/new", "/products/save", "/products/*/edit", "/products/*/delete").hasRole("ADMIN")
                        .requestMatchers("/products/*/variants/**").hasRole("ADMIN")
                        .requestMatchers("/orders/*/delete").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/brands/**", "/api/categories/**", "/api/products/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/brands/**", "/api/categories/**", "/api/products/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")

                        // Cả ADMIN và STAFF đều có thể xem sản phẩm/hãng/danh mục & tạo/xử lý đơn hàng
                        .requestMatchers("/", "/dashboard", "/products/**", "/brands/**", "/categories/**", "/orders/**", "/api/**").hasAnyRole("ADMIN", "STAFF")

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/403")
                );

        return http.build();
    }
}
