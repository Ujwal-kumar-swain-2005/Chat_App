package com.example.ChatAppWebSock.DTO;
import jakarta.persistence.ManyToOne;


import java.time.LocalDateTime;

public class MessageDTO {
    private Integer id;
    private String content;
    private LocalDateTime timeStamp;

    @ManyToOne
    private UserDTO user;
    private ChatDTO chat;

    public MessageDTO() {
    }

    public MessageDTO(Integer id, String content, LocalDateTime timeStamp, UserDTO user, ChatDTO chat) {
        this.id = id;
        this.content = content;
        this.timeStamp = timeStamp;
        this.user = user;
        this.chat = chat;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }

    public ChatDTO getChat() {
        return chat;
    }

    public void setChat(ChatDTO chat) {
        this.chat = chat;
    }
}
