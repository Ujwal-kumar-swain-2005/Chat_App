package com.example.ChatAppWebSock.service;

import com.example.ChatAppWebSock.config.JwtTokenValidator;
import com.example.ChatAppWebSock.config.TokenProvider;
import com.example.ChatAppWebSock.exception.ChatException;
import com.example.ChatAppWebSock.exception.UserException;
import com.example.ChatAppWebSock.model.Chat;
import com.example.ChatAppWebSock.model.CreateGroupJoinUrl;
import com.example.ChatAppWebSock.model.User;
import com.example.ChatAppWebSock.repository.CreateGroupJoinUrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class JoinLink {

    @Autowired
    private UserService userService;

    @Autowired
    private ChatService chatService;

    @Autowired
    private CreateGroupJoinUrlRepository joinRepo;

    public CreateGroupJoinUrl createJoinLink(String jwt, Integer chatId) throws ChatException, UserException {

        Chat chat = chatService.findChatById(chatId);
        User user = userService.findUserByProfile(jwt);

        if (!chat.getAdmins().contains(user)) {
            throw new RuntimeException("You are not admin of the group");
        }

        CreateGroupJoinUrl joinUrl = new CreateGroupJoinUrl();
        joinUrl.setChat(chat);
        joinUrl.setToken(UUID.randomUUID().toString());
        joinUrl.setExpiresAt(LocalDateTime.now().plusHours(24));

        return joinRepo.save(joinUrl);
    }
    public Chat joinGroupByLink(String token, String jwt) throws UserException, ChatException {
        CreateGroupJoinUrl joinUrl = joinRepo.findByToken(token)
                .orElseThrow(() -> new ChatException("Invalid or expired link"));

        if (!joinUrl.getActive() || joinUrl.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Join link expired or inactive");
        }

        User user = userService.findUserByProfile(jwt);
        Chat chat = joinUrl.getChat();

        if (chat.getUsers().contains(user)) {
            throw new ChatException("You are already a member of this group");
        }

        chat.getUsers().add(user);
        return chatService.addUserToGroup(user.getId(), chat.getId());
    }

}
