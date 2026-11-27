package com.gymfreaks.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="members")
public class Member {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String phone;
 private String email;
 private String plan;
 private LocalDate joinedOn;
 public Member() {}
 @PrePersist void onCreate(){ if(joinedOn==null) joinedOn=LocalDate.now(); if(plan==null||plan.isBlank()) plan="Monthly"; }
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPlan(){return plan;} public void setPlan(String v){plan=v;}
 public LocalDate getJoinedOn(){return joinedOn;} public void setJoinedOn(LocalDate v){joinedOn=v;}
}
