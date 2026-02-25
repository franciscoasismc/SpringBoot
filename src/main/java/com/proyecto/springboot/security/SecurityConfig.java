package com.proyecto.springboot.security;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

//=========================
// Orquesta la seguridad
//=========================

@Configuration
public class SecurityConfig {

    // Inyección de dependencias por constructor
    private final RSAKeyProperties rsaKeys;
    private final CustomAccessDeniedHandler accessDeniedHandler;
    private final CustomAuthenticationEntryPoint authenticationEntryPoint;

    public SecurityConfig(RSAKeyProperties rsaKeys,
                          CustomAccessDeniedHandler accessDeniedHandler,
                          CustomAuthenticationEntryPoint authenticationEntryPoint) {
        this.rsaKeys = rsaKeys;
        this.accessDeniedHandler = accessDeniedHandler;
        this.authenticationEntryPoint = authenticationEntryPoint;
    }


    // Codificador de contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    // Gestor de autentificación
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception { return config.getAuthenticationManager(); }


    // Verifica los tokens (clave pública)
    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withPublicKey(rsaKeys.publicKey()).build();
    }


    // Genera tokens firmados y válidos
    @Bean
    public JwtEncoder jwtEncoder() {
        // Objeto JWK (clave criptográfica) que se firma con la clave privada y se verifica con la pública
        JWK jwk = new RSAKey.Builder(rsaKeys.publicKey()).privateKey(rsaKeys.privateKey()).build();
        // Envuelve la clave RSA dentro de un conjunto de claves
        JWKSource<SecurityContext> jwks =  new ImmutableJWKSet<>(new JWKSet(jwk));
        // Devuelve el encoder para firmar tokens y generar el JWT final
        return new NimbusJwtEncoder(jwks);
    }


    // Maneja la seguridad
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        // Desactivar CSRF (para evitar ataques mediante cookies de sesión)
        return http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(auth -> auth

                        //  Públicos
                        .requestMatchers(HttpMethod.POST, "/auth/login", "/auth/registro").permitAll()

                        // Usuario (USER)
                        .requestMatchers(HttpMethod.GET, "/usuarios/yo").hasRole("USER")
                        .requestMatchers(HttpMethod.PUT, "/usuarios/yo").hasRole("USER")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/yo").hasRole("USER")

                        // Direcciones (USER)
                        .requestMatchers(HttpMethod.POST, "/direcciones").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/direcciones").hasRole("USER")
                        .requestMatchers(HttpMethod.PUT, "/direcciones/*").hasRole("USER")
                        .requestMatchers(HttpMethod.DELETE, "/direcciones/*").hasRole("USER")

                        // Tareas (USER)
                        .requestMatchers(HttpMethod.POST, "/tareas").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/tareas").hasRole("USER")
                        .requestMatchers(HttpMethod.PUT, "/tareas/*").hasRole("USER")
                        .requestMatchers(HttpMethod.DELETE, "/tareas/*").hasRole("USER")

                        // ADMIN
                        .requestMatchers(HttpMethod.GET, "/usuarios").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/usuarios/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/usuarios/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/usuarios/*/direcciones").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/*/direcciones").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/usuarios/*/tareas").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/*/tareas").hasRole("ADMIN")

                        // Cualquier otra ruta autentificación obligatoria
                        .anyRequest().authenticated()
        )
                // Configuración de OAuth2 (solo acepta JWT, ni sesiones, ni cookies)
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .httpBasic(AbstractHttpConfigurer::disable)

                // Manejo de errores personalizados
                .exceptionHandling(handling -> handling
                        .accessDeniedHandler(accessDeniedHandler)
                        .authenticationEntryPoint(authenticationEntryPoint)).build();
    }


    // Convertidor de roles a formato para Spring Security
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        // Leer roles
        JwtGrantedAuthoritiesConverter converter =  new JwtGrantedAuthoritiesConverter();

        // Formato para Spring Security
        converter.setAuthorityPrefix("ROLE_");
        converter.setAuthoritiesClaimName("roles");

        // Convierte los roles al formato de Spring Security
        JwtAuthenticationConverter jwtConverter =  new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(converter);
        return jwtConverter;
    }
}