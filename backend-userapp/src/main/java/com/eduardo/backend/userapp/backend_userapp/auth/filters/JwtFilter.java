package com.eduardo.backend.userapp.backend_userapp.auth.filters;

import java.io.IOException;
import java.util.ArrayList;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private static final String SECRET_KEY = "gPcgtIieTdAfWvaIwzGT4CNHY8B3QfKnSS8p4Oidgx7+TcKeT5VfUJ6YWXsQo1VXuBxsfy1CyRNg0n5W4omYrQ==";
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
                System.out.println("Usurio loggeado");
        final String authHeader = request.getHeader("Authorization");

        // Si no hay token, simplemente dejamos pasar la petición. 
        // Si la ruta requiere autenticación, Spring Security la bloqueará automáticamente con un 403.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String jwt = authHeader.substring(7);
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(jwt)
                    .getBody();

            String username = claims.getSubject();
            
            // IMPORTANTE: Debes crear un UsernamePasswordAuthenticationToken y 
            // establecerlo en el SecurityContextHolder para que Spring sepa que el usuario está logueado
            UsernamePasswordAuthenticationToken authToken = 
                new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());
            SecurityContextHolder.getContext().setAuthentication(authToken);

        } catch (JwtException e) {
            // No establecemos estado 401 aquí, permitimos que siga la cadena.
            // Si la ruta es pública, funcionará. Si es privada, Spring Security devolverá 403.
        }

        filterChain.doFilter(request, response);
    }
}
    
