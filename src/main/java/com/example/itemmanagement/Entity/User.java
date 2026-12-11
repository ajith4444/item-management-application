package com.example.itemmanagement.Entity;

import jakarta.persistence.*;

@Entity // it tells JPA that this java class represents as a Database entity that should be mapped to a database table
@Table(name = "app_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String firstName;

    private String lastName;

    @Column(nullable = false)
    private String role;

    //Parameterized constructor
    public User(String firstName, String lastName, String username, String password, String role){
        this.username =username;
        this.password=password;
        this.role=role;
        this.firstName = firstName;
        this.lastName= lastName;
    }

    //No parameterized constructor JPA needs it - helps create an object without passing any values, assign default values-String: null, int: 0
    //we need no args constructor , so  Hibernate can create empty User object - and then load the values  retrieved from MYSql into object field's
    public User() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFirstName() { // Retrieves the firstName
        return firstName;
    }

    public void setFirstName(String firstName) { // updates the firstName
        this.firstName = firstName; // assign the method parameter to object's instance variable
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
