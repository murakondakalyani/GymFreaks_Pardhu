package com.gymfreaks.model;
import jakarta.persistence.*;
@Entity @Table(name="trainers")
public class Trainer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String specialty;
 private String phone;
 public Trainer() {}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getSpecialty(){return specialty;} public void setSpecialty(String v){specialty=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}
