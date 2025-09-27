package com.pawmatch.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob; // Import for large text fields
import lombok.Data; 

/**
 * Represents a Pet available for adoption in the PawMatch system.
 * This entity maps to the 'pet' table in the MySQL database.
 */
@Entity 
@Data   
public class Pet {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String species; // Dog, Cat, e.g., "Dog"
    private String breed;
    private Integer age;
    private String gender;
    
    // Use @Lob for description, as it can be a long text block
    @Lob 
    private String description;
    
    private String imageUrl; // URL of the pet's photo
    private String location; // City/State or Shelter Location (Good for search filters)

    // Status: Available, Pending Adoption, Adopted
    private String status = "Available"; 
    
}