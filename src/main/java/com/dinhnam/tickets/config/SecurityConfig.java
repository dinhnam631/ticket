package com.dinhnam.tickets.config;

import com.dinhnam.tickets.filters.UserProvisioningFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.web.authentication.BearerTokenAuthenticationFilter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig  {
    @Bean
    //mọi request đều đi qua chuỗi filter này trước khi vào controller
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            //filter custom sẽ được thêm vào chuỗi security filter chain 
            UserProvisioningFilter userProvisioningFilter,
            JwtAuthenticationConverter jwtAuthenticationConverter) throws Exception{
                //khai báo quyền cho các url
        http
                .authorizeHttpRequests(authorize ->
                        authorize
                                .requestMatchers(HttpMethod.GET,"/api/v1/published-events/**").permitAll()
                                .requestMatchers("/api/v1/events").hasRole("ORGANIZER")
                                .requestMatchers("/api/v1/ticket-validations").hasRole("STAFF")
                                //catch all rule(không khớp rule trên thì buộc phải đăng nhập)
                                .anyRequest().authenticated())
                .csrf(csrf->csrf.disable())
                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .oauth2ResourceServer(oauth2->
                        oauth2.jwt(
                                jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter)
//                                Customizer.withDefaults()
                        ))
                        //chèn filter custom sau bearerfiler
                .addFilterAfter(userProvisioningFilter, BearerTokenAuthenticationFilter.class);
        return  http.build();
    }
}
