package com.kemalkeskin.rent_service.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "rents")
public class Rent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "car_id")
    private int carId;

    @Column(name = "customer_id")
    private int customerId;

    @Column(name = "rent_date")
    private LocalDate rentDate;

    @Column(name = "return_date")
    private  LocalDate returnDate;

    @Column(name = "total_rental_day")
    private int totalRentalDay;

    @Column(name = "total_price")
    private double totalPrice;

    public Rent() {
    }

    public Rent(int id, int carId, int customerId, LocalDate rentDate, LocalDate returnDate) {
        this.id = id;
        this.carId = carId;
        this.customerId = customerId;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate = rentDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public int getTotalRentalDay() {
        return totalRentalDay;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @PrePersist
    @PreUpdate
    private void calculateTotals() {
        if (rentDate != null && returnDate != null) {
            this.totalRentalDay = (int) ChronoUnit.DAYS.between(rentDate, returnDate);
        }
    }
}
