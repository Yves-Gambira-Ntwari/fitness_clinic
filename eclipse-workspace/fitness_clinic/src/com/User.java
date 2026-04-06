package com;

public class User {
    private int id;
    private String fullName;
    private String email;
    private String password;
    private int roleId;

    public User(int id, String fullName, String email, String password, int roleId) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.roleId = roleId;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public int getRoleId() { return roleId; }
}