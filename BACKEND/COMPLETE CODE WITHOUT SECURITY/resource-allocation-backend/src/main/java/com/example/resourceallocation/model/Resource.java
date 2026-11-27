package com.example.resourceallocation.model;
import jakarta.persistence.*;
@Entity
@Table(name="resources")
public class Resource {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String description;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private ResourceStatus status=ResourceStatus.AVAILABLE;
 public Resource() {}
 public Resource(String name,String description){this.name=name;this.description=description;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public ResourceStatus getStatus(){return status;} public void setStatus(ResourceStatus v){status=v;}
}
