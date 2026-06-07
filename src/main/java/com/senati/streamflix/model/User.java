package com.senati.streamflix.model;

public class User {
    private long id;
    private String name;
    private int age;
    private String country;
    private String plan;

    public User() {
    }

    public User(long id, String name, int age, String country, String plan) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.plan = plan;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }
}
