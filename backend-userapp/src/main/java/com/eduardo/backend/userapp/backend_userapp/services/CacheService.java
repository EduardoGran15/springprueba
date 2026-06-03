package com.eduardo.backend.userapp.backend_userapp.services;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Service;

@Service
public class CacheService {
    // Mapa simple para guardar: Token -> ID de Usuario
    private final Map<String, Long> storage = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public void save(String token, Long userId, Duration duration) {
        storage.put(token, userId);

        // 3. Programamos la eliminación de forma limpia
        scheduler.schedule(() -> {
            storage.remove(token);
            System.out.println("Token expirado y eliminado: " + token);
        }, duration.toMillis(), TimeUnit.MILLISECONDS);

    }

    public Long get(String token) {
        return storage.get(token);
    }

    public void delete(String token) {
        storage.remove(token);
    }
}