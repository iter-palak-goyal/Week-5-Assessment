package com.capgemini.model.dto;

import java.io.Serializable;

public class RestaurantDTO implements Serializable {

    private Integer id;
    private String name;
    private String location;

    public RestaurantDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}