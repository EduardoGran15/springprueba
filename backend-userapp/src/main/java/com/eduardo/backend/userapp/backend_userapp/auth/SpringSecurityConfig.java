package com.eduardo.backend.userapp.backend_userapp.auth;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.eduardo.backend.userapp.backend_userapp.auth.filters.JwtFilter;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

    @Autowired
    private JwtFilter jwtAuthFilter;
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // 1. Permitir tu origen específico
        configuration.setAllowedOrigins(List.of("http://localhost:5173","http://localhost:5174"));
        
        // 2. Definir los métodos HTTP permitidos
        configuration.setAllowedMethods(Arrays.asList("POST"));
        
        // 3. Permitir cabeceras necesarias (ej. Authorization para JWT)
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept"));
        
        // 4. Permitir credenciales si tu login usa cookies o autenticación básica
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Aplicar a todas las rutas
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

   @Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            // Permite el acceso sin que el filtro JWT interfiera o Spring bloquee
            .requestMatchers("/users/login", "/incidencias/save/reposicion", "/incidencias/save/corrimiento", "/users/api/internal/link","/admin/login","/admin/download").permitAll()
            
            
            .anyRequest().authenticated()
        )
        // Solo aplica el filtro si hay un token, pero no detengas la cadena si no lo hay
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
} 

}
