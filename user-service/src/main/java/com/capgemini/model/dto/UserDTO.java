package com.capgemini.model.dto;

import java.io.Serializable;

public class UserDTO implements Serializable {

    private Integer id;
    private String name;
    private String email;
    private String address;

    public UserDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}