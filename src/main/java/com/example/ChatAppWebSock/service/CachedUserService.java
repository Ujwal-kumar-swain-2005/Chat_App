package com.example.ChatAppWebSock.service;

import com.example.ChatAppWebSock.model.User;
import com.example.ChatAppWebSock.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CachedUserService {

    private final UserRepository userRepository;

    public CachedUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Cacheable(value = "users", key = "#email", unless = "#result == null")
    public User getUserByEmail(String email) {
        System.out.println("⚡ Fetching user from DB...");
        return userRepository.findByEmail(email)
                .orElse(null);
    }

    @CacheEvict(value = "users", key = "#email")
    public void removeUserFromCache(String email) {
        System.out.println("🧹 Removed user from Redis cache");
    }
}
