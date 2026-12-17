package proyecto5.tiendavideojugos.config;

import proyecto5.tiendavideojugos.handlers.CustomOAuth2FailureHandler;
import proyecto5.tiendavideojugos.handlers.CustomOAuth2SuccessHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import jakarta.servlet.DispatcherType;
import javax.sql.DataSource;

/**
 * Configura la seguridad de la aplicación, definiendo autenticación y
 * autorización
 * para diferentes roles de usuario, y gestionando la política de sesiones.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true) // Activa la seguridad basada en métodos
public class SecurityConfig {
    private static final Logger logger =
            LoggerFactory.getLogger(SecurityConfig.class);

    @Autowired
    private CustomOAuth2SuccessHandler customOAuth2SuccessHandler;

    @Autowired
    private CustomOAuth2FailureHandler customOAuth2FailureHandler;

    /**
     * Configura el filtro de seguridad para las solicitudes HTTP, especificando
     * las
     * rutas permitidas y los roles necesarios para acceder a diferentes
     * endpoints.
     *
     * @param http instancia de {@link HttpSecurity} para configurar la
     *             seguridad.
     * @return una instancia de {@link SecurityFilterChain} que contiene la
     * configuración de seguridad.
     * @throws Exception si ocurre un error en la configuración de seguridad.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws
            Exception {
        logger.info("Entrando en el método securityFilterChain");
        // Configuración de seguridad
        http
                .authorizeHttpRequests(auth -> {
                    logger.debug("Configurando autorización de solicitudes HTTP");
                    auth
                            .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                            .requestMatchers("/", "/error", "/login", "/register", "/register/**", "/css/**", "/js/**", "/images/**", "/webjars/**", "/favicon.ico").permitAll() // Acceso anónimo y recursos estáticos// Acceso anónimo y recursos estáticos
                            .requestMatchers("/*/eliminar/**").hasRole("ADMIN") // Solo ADMIN
                            .requestMatchers("/*/nuevo", "/*/editar/**", "/*/guardar", "/*/update", "/clientes", "/pedidos", "/facturas").hasAnyRole("MANAGER", "ADMIN") // ADMIN y MANAGER
                            .requestMatchers("/videojuegos/**", "/categorias", "/plataformas", "/desarrolladoras", "/fichas", "/uploads/**").authenticated() // Cualquiera registrado
                            .anyRequest().authenticated(); // Cualquier otra solicitud requiere autenticación
                })
                .formLogin(form -> {
                    logger.debug("Configurando formulario de inicio de sesión");
                    form
                            .loginPage("/login")              // Página personalizada de login
                            .defaultSuccessUrl("/", true)     // Redirige siempre al inicio después del login
                            .permitAll();                     // Permite acceso a la página de login a todos los usuarios
                })
                .oauth2Login(oauth2 -> {
                    logger.debug("Configurando inicio de sesión con OAuth2");
                    oauth2
                            .loginPage("/login")
                            .successHandler(customOAuth2SuccessHandler)
                            .failureHandler(customOAuth2FailureHandler);
                })
                .logout(logout -> {
                    logger.debug("Configurando cierre de sesión");
                    logout
                            .logoutUrl("/logout")             // Endpoint para cerrar sesión
                            .logoutSuccessUrl("/login?logout")// Redirige al login tras cerrar sesión
                            .invalidateHttpSession(true)      // Invalida la sesión HTTP actual
                            .deleteCookies("JSESSIONID")      // Elimina la cookie de sesión
                            .permitAll();
                })
                .sessionManagement(session -> {
                    logger.debug("Configurando política de gestión de sesiones");

                    session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED); // Usa sesiones cuando sea necesario
                });
        logger.info("Saliendo del método securityFilterChain");
        return http.build();
    }

    /**
     * Configura JdbcUserDetailsManager con consultas adaptadas a las tablas del proyecto.
     */
    @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager userDetailsManager = new JdbcUserDetailsManager(dataSource);

        // Las cuentas OAuth2 no tienen contraseña local, por eso se excluyen del login con usuario/contraseña.
        userDetailsManager.setUsersByUsernameQuery(
                "SELECT username, password, enabled FROM users WHERE username = ? AND password IS NOT NULL"
        );
        userDetailsManager.setAuthoritiesByUsernameQuery(
                "SELECT u.username, r.name FROM users u " +
                        "JOIN user_roles ur ON ur.user_id = u.id " +
                        "JOIN roles r ON r.id = ur.role_id " +
                        "WHERE u.username = ? AND u.password IS NOT NULL"
        );

        return userDetailsManager;
    }

    /**
     * Configura el proveedor de autenticación local para consultar usuarios y roles por JDBC.
     * El CustomUserDetailsService se conserva para los flujos de registro e inicio de sesión OAuth2.
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider(JdbcUserDetailsManager jdbcUserDetailsManager) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(jdbcUserDetailsManager);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    /**
     * Configura el codificador de contraseñas para cifrar las contraseñas de
     * los usuarios
     * utilizando BCrypt.
     *
     * @return una instancia de {@link PasswordEncoder} que utiliza BCrypt para
     * cifrar contraseñas.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        logger.info("Entrando en el método passwordEncoder");
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        logger.info("Saliendo del método passwordEncoder");
        return encoder;
    }
}
