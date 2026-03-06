package es.fichafi.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuración del encriptador de contraseñas
 */
@Configuration
public class AppConfig
    {
        /**
         * Constructor por defecto.
         */
        public AppConfig()
            {
                // Constructor por defecto.
            }

        /**
         * Encriptador de contraseñas de Usuarios,
         * siendo para este caso uno que usa
         * BCrypt.
         *
         * @return - El encriptador de contraseñas.
         */
        @Bean
        PasswordEncoder passwordEncoder()
            {
                return new BCryptPasswordEncoder();
            }
    }
