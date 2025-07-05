package com.example.ChatAppWebSock.model;

import jakarta.persistence.*;


import java.time.LocalDateTime;

@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String message;
    private Boolean is_seen;
    private LocalDateTime timeStamp;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    public Notification() {
    }

    public Notification(Integer id, String message, Boolean is_seen, LocalDateTime timeStamp, User user) {
        this.id = id;
        this.message = message;
        this.is_seen = is_seen;
        this.timeStamp = timeStamp;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getIs_seen() {
        return is_seen;
    }

    public void setIs_seen(Boolean is_seen) {
        this.is_seen = is_seen;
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
}
