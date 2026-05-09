package com.tss.MiniProject.FoodOrderingSystem.model.User;

public abstract class AbstractUser implements User {

    protected String id;
    protected String name;
    protected String username;
    protected String password;
    protected String email;

    public AbstractUser() {
    }

    protected AbstractUser( String name, String username, String password, String email) {
//        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    @Override
    public UserRole getRole() {
        return UserRole.CUSTOMER;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}