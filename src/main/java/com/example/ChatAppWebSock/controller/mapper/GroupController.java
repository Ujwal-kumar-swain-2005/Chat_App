package com.example.ChatAppWebSock.controller.mapper;

import com.example.ChatAppWebSock.exception.ChatException;
import com.example.ChatAppWebSock.exception.UserException;
import com.example.ChatAppWebSock.model.Chat;
import com.example.ChatAppWebSock.model.CreateGroupJoinUrl;
import com.example.ChatAppWebSock.service.JoinLink;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/group")
public class GroupController {

    @Autowired
    private JoinLink joinLink;

    @PostMapping("/{chatId}/generate-link")
    public ResponseEntity<CreateGroupJoinUrl> createLink(
            @RequestHeader("Authorization") String jwt,
            @PathVariable Integer chatId) throws ChatException, UserException {
        return ResponseEntity.ok(joinLink.createJoinLink(jwt, chatId));
    }

    @PostMapping("/join")
    public ResponseEntity<Chat> joinGroup(
            @RequestHeader("Authorization") String jwt,
            @RequestParam String token) throws UserException, ChatException {
        return ResponseEntity.ok(joinLink.joinGroupByLink(token, jwt));
    }
}
