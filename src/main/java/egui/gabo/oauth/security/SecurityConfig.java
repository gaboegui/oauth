package egui.gabo.oauth.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration class for the application security.
 * <p>
 * This class configures the security filter chain to require authentication for
 * all requests
 * and enables OAuth2 login.
 * </p>
 *
 * @author gabo.egui
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configures the security filter chain.
     * <p>
     * This method defines the security rules for the application. It mandates that
     * any request
     * to the application must be authenticated. It also sets up OAuth2 login with
     * default settings.
     * </p>
     *
     * @param http the {@link HttpSecurity} to modify
     * @return the build {@link SecurityFilterChain}
     * @throws Exception if an error occurs while configuring the security chain
     */
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests.anyRequest().authenticated())
                .oauth2Login(Customizer.withDefaults());
        return http.build();
    }

}
