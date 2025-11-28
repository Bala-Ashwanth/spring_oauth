/*
package io.reflectoring.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile("prod")
public class ProdSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        return httpSecurity.sessionManagement(smc -> smc.maximumSessions(1).maxSessionsPreventsLogin(true))
                .csrf((AbstractHttpConfigurer::disable)).authorizeHttpRequests(auth -> auth.requestMatchers("/contact", "/register").permitAll()
                .anyRequest().authenticated())
                .formLogin((t) -> {})
                .httpBasic((t) -> {
                    t.authenticationEntryPoint(new CustomAuthenticationEntryPoint());
                })
                .exceptionHandling(ehc -> ehc.accessDeniedHandler(new CustomAccessDeniedHandler()))
                .build();
    }

*/
/*    @Bean
    public UserDetailsService saveAllUsers() {
        UserDetails user1 = User.withUsername("balu").password("{bcrypt}$2a$12$3wcZMKByVq.G4QUuQjufA.FU6eAzO824SJ4guCEnkwkmj2TqjfOmW").authorities("user").build();
        UserDetails user2 = User.withUsername("akshu").password("{noop}random").authorities("admin").build();
        return new InMemoryUserDetailsManager(user1, user2);
    }*//*


*/
/*    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }*//*


    @Bean
    public PasswordEncoder encoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

//    @Bean
//    public CompromisedPasswordChecker compromisedPasswordChecker() {
//        return new HaveIBeenPwnedRestApiPasswordChecker();
//    }


 */
/*   public Instr securityContext() {
        return () -> SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_THREADLOCAL);
    }*//*

}
*/
