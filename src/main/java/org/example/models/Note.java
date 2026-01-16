package org.example.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Date;

@Entity
public class Note {
    @Id
    private Long id;
    private String title;
    private String content;
    private Date created;
    private Date updated;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private User user;

    public Note() {

    }

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.created = new Date();
        this.updated = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUsuario() {
        return user;
    }

    public void setUsuario(User user) {
        this.user = user;
    }
}
