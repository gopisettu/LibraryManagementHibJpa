package com.library.model;

import jakarta.persistence.*;

@Entity
@Table(name="authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;
    @Column(nullable = false)
    String name;
    @Column(nullable = false)
    String countary;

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

    public String getCountary() {
        return countary;
    }

    public void setCountary(String countary) {
        this.countary = countary;
    }

    public Author(Long id, String name, String countary) {
        this.id = id;
        this.name = name;
        this.countary = countary;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", countary='" + countary + '\'' +
                '}';
    }

    public Author() {
    }
}

