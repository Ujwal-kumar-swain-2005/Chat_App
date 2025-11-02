package com.example.ChatAppWebSock.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.*;

@Entity
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String content;
    private LocalDateTime timeStamp;

    @ManyToOne
    private User user;

    @ManyToOne
    @JoinColumn(name = "chat_id")
    private Chat chat;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "message_seen",
            joinColumns = @JoinColumn(name = "message_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> seen = new ArrayList<>();

    @ElementCollection
    private Map<String, Integer> reactions = new HashMap<>();

    public List<User> getSeen() {
        return seen;
    }

    public void addSeenUser(User user) {
        if (!seen.contains(user)) {
            seen.add(user);
        }
    }

    public void removeSeenUser(User user) {
        seen.remove(user);
    }

    public Map<String, Integer> getReactions() {
        return reactions;
    }

    public void addReaction(String reaction) {
        reactions.put(reaction, reactions.getOrDefault(reaction, 0) + 1);
    }

    public void removeReaction(String reaction) {
        if (reactions.containsKey(reaction)) {
            int count = reactions.get(reaction);
            if (count <= 1) {
                reactions.remove(reaction);
            } else {
                reactions.put(reaction, count - 1);
            }
        }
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Chat getChat() {
        return chat;
    }

    public void setChat(Chat chat) {
        this.chat = chat;
    }

    public void setSeen(List<User> seen) {
        this.seen = seen;
    }

    public void setReactions(Map<String, Integer> reactions) {
        this.reactions = reactions;
    }
}
