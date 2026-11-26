package Placement.example.demo.model;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
@Entity 
public class phone {
  
    private Long id;
    private String phoneNumber;
    private Timestamp time;
}
