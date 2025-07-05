package com.example.ChatAppWebSock.DTO;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ChatDTO {
    private Integer id;
    private String chat_name;
    private String chat_image;

    @Column(columnDefinition = "boolean default false")
    private Boolean is_group;
    @JsonBackReference
    private ChatDTO created_by;

    private Set<UserDTO> admins = new HashSet<>();
    private Set<UserDTO> users = new HashSet<>();
    private List<MessageDTO> messages= new ArrayList<>();

    public ChatDTO() {
    }

    public ChatDTO(Integer id, String chat_name, String chat_image, Boolean is_group, ChatDTO created_by, Set<UserDTO> admins, Set<UserDTO> users, List<MessageDTO> messages) {
        this.id = id;
        this.chat_name = chat_name;
        this.chat_image = chat_image;
        this.is_group = is_group;
        this.created_by = created_by;
        this.admins = admins;
        this.users = users;
        this.messages = messages;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getChat_name() {
        return chat_name;
    }

    public void setChat_name(String chat_name) {
        this.chat_name = chat_name;
    }

    public String getChat_image() {
        return chat_image;
    }

    public void setChat_image(String chat_image) {
        this.chat_image = chat_image;
    }

    public Boolean getIs_group() {
        return is_group;
    }

    public void setIs_group(Boolean is_group) {
        this.is_group = is_group;
    }

    public ChatDTO getCreated_by() {
        return created_by;
    }

    public void setCreated_by(ChatDTO created_by) {
        this.created_by = created_by;
    }

    public Set<UserDTO> getAdmins() {
        return admins;
    }

    public void setAdmins(Set<UserDTO> admins) {
        this.admins = admins;
    }

    public Set<UserDTO> getUsers() {
        return users;
    }

    public void setUsers(Set<UserDTO> users) {
        this.users = users;
    }

    public List<MessageDTO> getMessages() {
        return messages;
    }

    public void setMessages(List<MessageDTO> messages) {
        this.messages = messages;
    }
}
