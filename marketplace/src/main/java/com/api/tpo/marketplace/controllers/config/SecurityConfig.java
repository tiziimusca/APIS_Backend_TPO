package com.api.tpo.marketplace.controllers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.api.tpo.marketplace.entity.Role;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;
import org.springframework.security.config.Customizer;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        private final JwtAuthenticationFilter jwtAuthFilter;
        private final AuthenticationProvider authenticationProvider;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .cors(Customizer.withDefaults())
                                .csrf(AbstractHttpConfigurer::disable)
                                .authorizeHttpRequests(req -> req.requestMatchers("/api/v1/auth/**").permitAll()
                                                .requestMatchers("/error/**").permitAll()
                                                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**",
                                                                "/swagger-ui.html")
                                                .permitAll()
                                                // USERS
                                                .requestMatchers(HttpMethod.GET, "/users/**")
                                                .hasAnyAuthority(Role.ADMIN.name(), Role.USER.name()) // getAll
                                                .requestMatchers(HttpMethod.POST, "/users")
                                                .hasAuthority(Role.ADMIN.name()) // crear
                                                .requestMatchers("/users/**").authenticated() // la verificación por rol
                                                                                              // se hace en el
                                                                                              // controller

                                                // PUBLICATIONS
                                                .requestMatchers(HttpMethod.GET, "/publications/**").permitAll() // cualquier
                                                                                                                 // user
                                                                                                                 // puede
                                                                                                                 // ver
                                                                                                                 // las
                                                                                                                 // publicaciones
                                                .requestMatchers(HttpMethod.POST, "/publications/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name()) // crear
                                                .requestMatchers(HttpMethod.PUT, "/publications/**").authenticated() // la
                                                                                                                     // verificación
                                                                                                                     // por
                                                                                                                     // rol
                                                                                                                     // se
                                                                                                                     // hace
                                                                                                                     // en
                                                                                                                     // el
                                                                                                                     // controller
                                                .requestMatchers(HttpMethod.DELETE, "/publications/**").authenticated() // la
                                                                                                                        // verificación
                                                                                                                        // por
                                                                                                                        // rol
                                                                                                                        // se
                                                                                                                        // hace
                                                                                                                        // en
                                                                                                                        // el
                                                                                                                        // controller
                                                // FAVOURITES
                                                .requestMatchers("/favourites/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name())
                                                // COMMENTS
                                                .requestMatchers(HttpMethod.GET, "/comments/**").permitAll()
                                                // .requestMatchers(HttpMethod.POST, "/comments/**")
                                                // .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                // .requestMatchers(HttpMethod.PUT, "/comments/**")
                                                // .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                // .requestMatchers(HttpMethod.DELETE, "/comments/**")
                                                // .hasAnyAuthority(Role.ADMIN.name())
                                                // AUTHORS
                                                .requestMatchers(HttpMethod.GET, "/authors/**").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/authors/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                .requestMatchers(HttpMethod.PUT, "/authors/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                .requestMatchers(HttpMethod.DELETE, "/authors/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                // IMAGES
                                                .requestMatchers(HttpMethod.GET, "/images/**").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/images/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name(),
                                                                Role.CRITIC.name())
                                                .requestMatchers(HttpMethod.DELETE, "/images/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name())
                                                .requestMatchers(HttpMethod.PUT, "/images/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name())

                                                // VERIFICATION
                                                .requestMatchers(HttpMethod.GET, "/verifications/**").authenticated()
                                                .requestMatchers(HttpMethod.POST, "/verifications/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                .requestMatchers(HttpMethod.PUT, "/verifications/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                .requestMatchers(HttpMethod.DELETE, "/verifications/**")
                                                .hasAnyAuthority(Role.CRITIC.name(), Role.ADMIN.name())
                                                // PRODUCTS
                                                .requestMatchers(HttpMethod.GET, "/products/**").permitAll()
                                                .requestMatchers(HttpMethod.POST, "/products/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name(),
                                                                Role.CRITIC.name())
                                                .requestMatchers(HttpMethod.PUT, "/products/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name(),
                                                                Role.CRITIC.name())
                                                .requestMatchers(HttpMethod.DELETE, "/products/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name())
                                                // PURCHASE
                                                .requestMatchers("/purchases/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name()) // solo pueden los
                                                                                                      // usuarios sobre
                                                                                                      // sus compras
                                                // INVENTORY
                                                .requestMatchers("/inventory/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name()) // solo van a
                                                                                                      // poder los
                                                                                                      // usuarios sobre
                                                                                                      // su inventario
                                                // PURCHASE DETAIL
                                                .requestMatchers("/purchase-details/**")
                                                .hasAnyAuthority(Role.USER.name(), Role.ADMIN.name()) // solo van a
                                                                                                      // poder los
                                                                                                      // usuarios sobre
                                                                                                      // su compra
                                                .anyRequest()
                                                .authenticated())
                                .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
                                .authenticationProvider(authenticationProvider)
                                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }
}
