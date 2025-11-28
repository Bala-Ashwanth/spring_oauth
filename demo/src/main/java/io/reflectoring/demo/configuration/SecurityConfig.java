package io.reflectoring.demo.configuration;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Collections;
import java.util.List;

@Configuration
@Profile("!prod")
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity/*, CustomAccessDeniedHandler customAccessDeniedHandler*/) throws Exception {
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRoleConverter());
        return httpSecurity
                .cors(corsConfig -> corsConfig.configurationSource(new CorsConfigurationSource() {
                    @Override
                    public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                        CorsConfiguration configuration = new CorsConfiguration();
//                        can use set allowed methods too
                        configuration.addAllowedHeader("*");
                        configuration.setExposedHeaders(List.of("Authorization"));
                        configuration.addAllowedOrigin("http://localhost:8080");
                        configuration.setAllowCredentials(Boolean.TRUE);
//                        can use put get or somethoing needed
                        configuration.setAllowedMethods(Collections.singletonList("*"));
                        return configuration;
                    }
                }))

//                no need for oauth
//                .sessionManagement(smc -> smc.sessionCreationPolicy(SessionCreationPolicy.STATELESS).maximumSessions(3).maxSessionsPreventsLogin(true))
                .csrf(csrfConfig -> csrfConfig.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                        .csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler()).ignoringRequestMatchers("/contact", "/register", "/login"))
//                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class)
//                .addFilterAfter(new JwtTokenValidationFilter(), BasicAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/myAccount").hasAuthority("VIEWACCOUNT")
//                        .requestMatchers("/myBalance").hasAuthority("VIEWBALANCE")
//                        .requestMatchers("/myLoans").hasAuthority("VIEWLOANS")
//                        .requestMatchers("/myCards").hasAuthority("VIEWCARDS")

                        .requestMatchers("/myAccount").hasRole("USER")
                        .requestMatchers("/myBalance").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/myLoans").hasRole("USER")
                        .requestMatchers("/myCards").hasRole("USER")
                        .requestMatchers("/contact", "notices", "/register", "/invalidSession", "/login", "error").permitAll()
                .anyRequest().authenticated())
                .oauth2ResourceServer(oauthConfig -> oauthConfig.jwt(jwtConfig -> jwtConfig.jwtAuthenticationConverter(jwtAuthenticationConverter)))

//                no need for oauth
//                .formLogin((t) -> {})
            /*    .httpBasic((t) -> {
                    t.authenticationEntryPoint(new CustomAuthenticationEntryPoint());
                })
                .exceptionHandling(ehc -> ehc.accessDeniedHandler(customAccessDeniedHandler).authenticationEntryPoint(new CustomAuthenticationEntryPoint()))*/
                .build();
    }


/*    @Bean
    public UserDetailsService saveAllUsers() {
        UserDetails user1 = User.withUsername("balu").password("{bcrypt}$2a$12$3wcZMKByVq.G4QUuQjufA.FU6eAzO824SJ4guCEnkwkmj2TqjfOmW").authorities("user").build();
        UserDetails user2 = User.withUsername("akshu").password("{noop}random").authorities("admin").build();
        return new InMemoryUserDetailsManager(user1, user2);
    }*/

/*    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }*/


    @Bean
    public PasswordEncoder encoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
    //    no need foroauth
/*
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationProvider authenticationProvider) {
        return new ProviderManager(authenticationProvider);
    }*/
//    @Bean
//    public CompromisedPasswordChecker compromisedPasswordChecker() {
//        return new HaveIBeenPwnedRestApiPasswordChecker();
//    }
}

