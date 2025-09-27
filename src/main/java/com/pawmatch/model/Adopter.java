package com.pawmatch.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data; 

/**
 * Represents a user (Adopter) in the PawMatch system.
 * This entity stores user credentials and personal information.
 */
@Entity 
@Data   
public class Adopter {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    
    // Ensure email is unique in the database
    @Column(unique = true, nullable = false)
    private String email; 
    
    // Stores the securely HASHED password (must NEVER store raw password)
    @Column(nullable = false)
    private String password; 
    
    private String phone;
    private String address;
}