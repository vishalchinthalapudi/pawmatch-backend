package com.pawmatch.model;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Represents a user's formal application to adopt a specific pet.
 * This entity links an Adopter and a Pet.
 */
@Entity 
@Data   
public class AdoptionApplication {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Foreign Key to the Pet being applied for
    // @ManyToOne indicates that many applications can point to one pet.
    @ManyToOne(fetch = FetchType.LAZY) // Eager fetch is often not needed here
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    // Foreign Key to the Adopter submitting the application
    // @ManyToOne indicates that many applications can come from one adopter.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adopter_id", nullable = false)
    private Adopter adopter;

    private LocalDateTime applicationDate = LocalDateTime.now();
    
    private String status = "Submitted"; // Options: Submitted, Under Review, Approved, Rejected

    // Application data (e.g., answers to questions about living situation)
    @Lob // Good for storing long strings of application answers
    private String answersJson;
}