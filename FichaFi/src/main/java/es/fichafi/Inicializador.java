package es.fichafi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Aplicación de fichaje de trabajadores utilizando Spring Boot, Thymeleaf, y Hibernate.
 *
 * Esta aplicación permite el fichaje de trabajadores en una empresa; esta
 * construida sobre Spring Boot con integración de Thymeleaf para la vista,
 * Hibernate para la persistencia de datos, y soporte para la creación de
 * interfaces de usuario con HTML, CSS y JavaScript.
 *
 * Como usar las tecnologías usadas :
 *
 * @see <a href="https://docs.oracle.com/javase/tutorial/">Java Tutorial</a> - Manual de Java.
 * @see <a href="https://www.w3schools.com/html/">HTML Tutorial</a> - Manual de HTML.
 * @see <a href="https://www.w3schools.com/css/">CSS Tutorial</a> - Manual de CSS.
 * @see <a href="https://developer.mozilla.org/en-US/docs/Web/JavaScript/Guide">JavaScript Guide</a> - Guía de JavaScript.
 * @see <a href="https://spring.io/projects/spring-boot">Spring Boot Documentation</a> - Documentación de Spring Boot.
 * @see <a href="https://hibernate.org/orm/documentation/">Hibernate Documentation</a> - Documentación de Hibernate.
 * @see <a href="https://www.thymeleaf.org/documentation.html">Thymeleaf Documentation</a> - Documentación de Thymeleaf.
 * @see <a href="https://www.baeldung.com/spring-boot">Baeldung Spring Boot Tutorials</a> - Tutoriales de Spring Boot en Baeldung.
 * @see <a href="https://www.javatpoint.com/hibernate-tutorial">Hibernate Tutorial</a> - Tutorial de Hibernate.
 * @see <a href="https://www.thymeleaf.org/doc/tutorials/3.0/thymeleafspring.html">Thymeleaf with Spring Tutorial</a> - Tutorial de Thymeleaf con Spring.
 * @see <a href="https://apvarun.github.io/toastify-js/">Toastify-JS Documentation</a> - Documentación de Toastify-JS.
 * @see <a href="https://sweetalert2.github.io/">SweetAlert2 Documentation</a> - Documentación de SweetAlert2.
 * @see <a href="https://fullcalendar.io/docs">FullCalendar Documentation</a> - Documentación de FullCalendar.
 *
 * @author Roberto Sánchez Muñoz
 *
 * @version 1.0
 *
 * @since Java 17
 */
@SpringBootApplication
@EnableScheduling
@EntityScan(basePackages = "es.fichafi.entities")
public class Inicializador
    {
        /**
         * Ejecuta la aplicación Spring Boot.
         *
         * Este método inicializa el contexto de Spring y lanza la aplicación web.
         * Al ejecutarse, la aplicación será accesible en el puerto predeterminado
         * (por lo general, 8080), pero se ha configurado para acceder a
         * través de localhost:8443 en este caso.
         *
         * @param args - Los argumentos de línea de comandos.
         */
        public static void main(String[] args)
            {
                SpringApplication.run(Inicializador.class, args);
                System.out.println(" \n Escriba en su buscador la ip del servidor, o www.fichafi.es para acceder a la página web.\n");
            }

        /**
         * Constructor por defecto.
         */
        public Inicializador()
            {
                // Constructor por defecto
            }

        /**
         *  Configura la aplicación para ser desplegada en un servidor servlet externo.
         *
         *  @param builder - El constructor de la aplicación.
         *  @return - El constructor de la aplicación configurado.
         * */
        protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) 
            {
                return builder.sources(Inicializador.class);
            }
    }