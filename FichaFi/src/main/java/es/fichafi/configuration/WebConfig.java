package es.fichafi.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración de recursos web
 */
@Configuration
public class WebConfig implements WebMvcConfigurer
    {
        /**
         * Constructor por defecto.
         */
        public WebConfig()
            {
                // Constructor por defecto.
            }

        /**
         * Añadimos manipuladores de recursos estáticos.
         */
        @Override
        public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry)
            {
                registry.addResourceHandler("/css/**").addResourceLocations("classpath:/static/css/");
                registry.addResourceHandler("/javascript/**").addResourceLocations("classpath:/static/javascript/");
                registry.addResourceHandler("/files/**").addResourceLocations("classpath:/static/files/");
            }
    }