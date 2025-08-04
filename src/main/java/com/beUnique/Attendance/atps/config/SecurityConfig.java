package com.beUnique.Attendance.atps.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.XXssProtectionHeaderWriter.HeaderValue;

@Configuration
public class SecurityConfig {
	@Bean
	SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http)
			throws Exception {

//		http.csrf(csrf -> csrf.disable())
//        .cors(cors -> cors.disable())
//        .authorizeHttpRequests(requests ->
//            requests
//                .requestMatchers("/**").permitAll() 
//                .requestMatchers("/employee/**").hasAnyRole("ADMIN", "USER")
//                .requestMatchers("/register", "/login").permitAll()
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//                .anyRequest().authenticated()
//        )
//        .formLogin(form -> 
//            form
//                .loginPage("/login")
//                .defaultSuccessUrl("/employee", true)
//                .permitAll()
//        )
//        .logout(logout -> logout
//        .logoutUrl("/perform-logout")
//        .logoutSuccessUrl("/logout")
//        .permitAll());
		
		http.securityMatcher("/**").authorizeHttpRequests(a -> a
				.anyRequest()
				.permitAll())
				.headers(headers -> headers
						.xssProtection(xss -> xss.headerValue(HeaderValue.ENABLED_MODE_BLOCK)));

    return http.build();

	}

}
