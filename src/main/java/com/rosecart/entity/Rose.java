package com.rosecart.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roses")
public class Rose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int price;

    private String description;

    @Column(name = "photo_url")
    private String photoUrl;

    private String variety;

    private int stock;

    public Rose() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public String getVariety() { return variety; }
    public void setVariety(String variety) { this.variety = variety; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}