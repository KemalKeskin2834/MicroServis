package com.kemal_keskin.car_service.model;

import jakarta.persistence.*;

@Table(name = "cars")
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "model_year")
    private int modelYear;

    @Column(name = "plate",unique = true)
    private String plate;

    @Column(name = "daily_price")
    private double dailyPrice;

    @Column (name = "status")
    private boolean status;    // false- rented ||  true-don't rented

    @ManyToOne
    @JoinColumn(name = "model_id")
    private Model model;

    public Car() {
    }

    public Car(int id, int modelYear, String plate, double dailyPrice, boolean status,Model model) {
        this.id = id;
        this.modelYear = modelYear;
        this.plate = plate;
        this.dailyPrice = dailyPrice;
        this.status = status;
        this.model = model;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }
}
