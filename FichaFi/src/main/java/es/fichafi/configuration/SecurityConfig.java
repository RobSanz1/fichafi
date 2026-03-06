package es.fichafi.configuration;




import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig
    {
        //Servicios usados:
        private final UserDetailsService userDetailsService;

        /**
         * Constructor que recibe el UserDetailsService para gestión de usuarios.
         *
         * @param userDetailsService - Servicio para obtener detalles de usuarios.
         */
        public SecurityConfig(UserDetailsService userDetailsService)
            {
                this.userDetailsService = userDetailsService;
            }

        /**
         * Bean para el AuthenticationManager, que usará el UserDetailsService configurado.
         *
         * @param authenticationConfiguration - Configuración de autenticación de Spring.
         * @return AuthenticationManager para gestionar autenticaciones.
         * @throws Exception En caso de fallo al obtener el manager.
         */
        @Bean
        AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception
            {
                return authenticationConfiguration.getAuthenticationManager();
            }

        /**
         * Configuración de las reglas de seguridad web (autorizaciones, login, logout, sesiones).
         *
         * @param http - Builder para la configuración HTTP de seguridad.
         * @return La cadena de filtros de seguridad configurada.
         * @throws Exception En caso de fallo en la configuración.
         */
        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception 
            {
                http
                    .cors
                        (
                            cors -> cors
                            .configurationSource
                                (
                                    request ->
                                        {
                                            CorsConfiguration config = new CorsConfiguration();
                                            config.setAllowedOrigins(List.of("https://localhost:8443", "https://www.fichafi.es"/* ,"https://192.168.6.226"*/, "http://localhost:3000"));
                                            config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                                            config.setAllowedHeaders(List.of("Content-Type", "Authorization"));
                                            config.setAllowCredentials(true);
                                            return config;
                                        }
                                )
                        )
                    .exceptionHandling(ex -> ex.accessDeniedHandler(accessDeniedHandler()))
                    .authorizeHttpRequests
                        (
                            authz -> authz
                                .requestMatchers("/css/**", "/javascript/**", "/files/**").permitAll()
                                .requestMatchers(HttpMethod.OPTIONS, "/**", "/logs/api/**").hasAnyRole("USER", "ADMIN")
                                .requestMatchers("/", "/login/**", "/logout").permitAll()
                                .requestMatchers("/index/**").authenticated()
                                .requestMatchers("/employees/**", "/companies/**").hasAuthority("ROLE_ADMIN")
                                .requestMatchers("/logs/**").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")
                        )

                    .formLogin
                        (
                            login -> login
                                .loginPage("/login")
                                .defaultSuccessUrl("/index", true)
                                .failureUrl("/login?error=true")
                                .permitAll()
                        )

                    .logout
                        (
                            logout -> logout
                                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                                .logoutSuccessUrl("/login?logout")
                                .invalidateHttpSession(true)
                                .deleteCookies("JSESSIONID")
                                .permitAll()
                        )

                    .sessionManagement
                        (
                            session -> session
                                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                                .maximumSessions(1)
                                .expiredUrl("/login")
                        )
                    .userDetailsService(userDetailsService);

                return http.build();
            }

        /**
         * Handler personalizado para errores de acceso denegado (403).
         *
         * @return - La configuración del handler.
         */
        @Bean
        AccessDeniedHandler accessDeniedHandler()
            {
                return (request, response, accessDeniedException)
                    ->
                        {
                            if (!response.isCommitted())
                                {
                                    response.resetBuffer();
                                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                                    response.setContentType("application/json");
                                    response.getWriter().write("{\"error\": \"Acceso denegado\"}");
                                    response.flushBuffer();
                                }
                        };
            }
    }