package com.birzeit.firsttodo;
import java.util.ArrayList;

public class Customer {
    public static ArrayList<Customer> customers_arraylist = new ArrayList<Customer>();
    private float weight;
    private String name;
    private float height;
    //    private String customer_gender;
    private float bmi;
    private String category;

    public Customer() {
    }

    public Customer(float weight, String name, float height, float bmi, String category) {
        this.weight = weight;
        this.name = name;
        this.height = height;
        this.bmi = bmi;
        this.category = category;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public float getBmi() {
        return bmi;
    }

    public void setBmi(float bmi) {
        this.bmi = bmi;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "weight=" + weight +
                ", name='" + name + '\'' +
                ", height=" + height +
                ", bmi=" + bmi +
                ", category='" + category + '\'' +
                '}';
    }
}

