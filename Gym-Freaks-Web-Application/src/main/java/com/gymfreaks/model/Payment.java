package com.gymfreaks.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 @Column(nullable=false) private Double amount;
 private LocalDateTime paidAt;
 private String note;
 public Payment() {}
 @PrePersist void onCreate(){if(paidAt==null) paidAt=LocalDateTime.now();}
 public Long getId(){return id;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public Double getAmount(){return amount;} public void setAmount(Double v){amount=v;}
 public LocalDateTime getPaidAt(){return paidAt;} public String getNote(){return note;} public void setNote(String v){note=v;}
}
