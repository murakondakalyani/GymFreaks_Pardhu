package com.gymfreaks.controller;
import com.gymfreaks.model.*; import com.gymfreaks.repo.*;
import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api")
public class ApiController {
 private final MemberRepository members; private final TrainerRepository trainers; private final PaymentRepository payments;
 public ApiController(MemberRepository m, TrainerRepository t, PaymentRepository p){members=m;trainers=t;payments=p;}
 @GetMapping("/members") public List<Member> members(){return members.findAll();}
 @PostMapping("/members") @ResponseStatus(HttpStatus.CREATED) public Member addMember(@RequestBody Member m){
  if(m.getName()==null||m.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Member name is required");
  m.setName(m.getName().trim()); return members.save(m);
 }
 @DeleteMapping("/members/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteMember(@PathVariable Long id){
  Member m=members.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Member not found"));
  payments.deleteAll(payments.findByMemberIdOrderByPaidAtDesc(id)); members.delete(m);
 }
 @GetMapping("/trainers") public List<Trainer> trainers(){return trainers.findAll();}
 @PostMapping("/trainers") @ResponseStatus(HttpStatus.CREATED) public Trainer addTrainer(@RequestBody Trainer t){
  if(t.getName()==null||t.getName().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Trainer name is required");
  t.setName(t.getName().trim()); return trainers.save(t);
 }
 @DeleteMapping("/trainers/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void deleteTrainer(@PathVariable Long id){trainers.deleteById(id);}
 @GetMapping("/payments") public List<Payment> payments(){return payments.findAll().stream().sorted(Comparator.comparing(Payment::getPaidAt).reversed()).toList();}
 @PostMapping("/payments") @ResponseStatus(HttpStatus.CREATED) public Payment addPayment(@RequestBody Map<String,Object> body){
  Long memberId=Long.valueOf(body.get("memberId").toString()); Double amount=Double.valueOf(body.get("amount").toString());
  if(amount<=0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Amount must be greater than zero");
  Member m=members.findById(memberId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Member not found"));
  Payment p=new Payment(); p.setMember(m); p.setAmount(amount); p.setNote(Objects.toString(body.getOrDefault("note","Gym fee"),"Gym fee")); return payments.save(p);
 }
 @GetMapping("/dashboard") public Map<String,Object> dashboard(){
  double revenue=payments.findAll().stream().mapToDouble(Payment::getAmount).sum();
  return Map.of("members",members.count(),"trainers",trainers.count(),"payments",payments.count(),"revenue",revenue);
 }
}
