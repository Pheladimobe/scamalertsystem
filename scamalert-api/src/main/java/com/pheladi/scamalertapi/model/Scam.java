package com.pheladi.scamalertapi.model;

import jakarta.persistence.*;

@Entity

public class Scam {

    @Id

    @GeneratedValue(strategy =
            GenerationType.IDENTITY)

    private Long id;

    private String title;

    private String description;

    private String location;
    private String category;

    private String phone;

    private String email;

    public Scam() {
    }

    public Scam(
            String title,
            String description,
            String location
    ) {

        this.title = title;

        this.description = description;

        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}