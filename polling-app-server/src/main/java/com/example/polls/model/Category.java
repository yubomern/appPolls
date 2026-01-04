package com.example.polls.model;


import com.example.polls.model.audit.DateAudit;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Category  extends DateAudit {
    @Id
    private Long id;
    private String name;
    private String description;

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
