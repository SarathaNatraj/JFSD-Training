package com.example.resourceallocation.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="allocation_requests")
public class AllocationRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="resource_id") private Resource resource;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private AppUser user;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private AllocationStatus status=AllocationStatus.PENDING;
 private LocalDateTime requestedAt=LocalDateTime.now();
 private LocalDateTime decidedAt;
 private String adminComment;
 public AllocationRequest() {}
 public AllocationRequest(Resource resource,AppUser user){this.resource=resource;this.user=user;}
 public Long getId(){return id;} public Resource getResource(){return resource;}
 public AppUser getUser(){return user;} public AllocationStatus getStatus(){return status;}
 public void setStatus(AllocationStatus v){status=v;} public LocalDateTime getRequestedAt(){return requestedAt;}
 public LocalDateTime getDecidedAt(){return decidedAt;} public void setDecidedAt(LocalDateTime v){decidedAt=v;}
 public String getAdminComment(){return adminComment;} public void setAdminComment(String v){adminComment=v;}
}
