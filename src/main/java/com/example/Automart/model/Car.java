package com.example.Automart.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String brand;
    private String name;
    private int year;
    private int kilometers;
    private String city;
    private double price;

    private String status;
    private LocalDate listingDate;
    private String sellerEmail;
    private String fuel;
    private String model;

    // Full Constructor
    public Car(Long id, String brand, String name, int year, int kilometers, String city, double price, String imageUrl, String status, LocalDate listingDate, String sellerEmail, String fuel) {
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.year = year;
        this.kilometers = kilometers;
        this.city = city;
        this.price = price;

        this.status = status;
        this.listingDate = listingDate;
        this.sellerEmail = sellerEmail;
        this.fuel = fuel;
    }

    // Static Data Constructor (Used only for backward compatibility, though static data is removed)
    public Car(Long id, String name, int year, int kilometers, String city, double price, String imageUrl) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.kilometers = kilometers;
        this.city = city;
        this.price = price;

        this.brand = "N/A";
        this.status = "APPROVED";
        this.listingDate = LocalDate.now();
        this.sellerEmail = "static_page_data";
        this.fuel = "Petrol";
    }

    // Default Constructor (Required by JPA)
    public Car() {}

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getKilometers() { return kilometers; }
    public void setKilometers(int kilometers) { this.kilometers = kilometers; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getListingDate() { return listingDate; }
    public void setListingDate(LocalDate listingDate) { this.listingDate = listingDate; }
    public String getSellerEmail() { return sellerEmail; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }
    public String getFuel() { return fuel; }
    public void setFuel(String fuel) { this.fuel = fuel; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
}