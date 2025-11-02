package com.example.ChatAppWebSock.repository;

import com.example.ChatAppWebSock.model.CreateGroupJoinUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CreateGroupJoinUrlRepository extends JpaRepository<CreateGroupJoinUrl, Integer> {
    Optional<CreateGroupJoinUrl> findByToken(String token);
}
