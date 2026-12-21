package com.skillproof;
import jakarta.persistence.*;
@Entity @Table(name="challenges")
public class Challenge {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String title; public String difficulty; public String topic;
 @Column(length=3000) public String description;
 protected Challenge(){}
 public Challenge(String title,String difficulty,String topic,String description){this.title=title;this.difficulty=difficulty;this.topic=topic;this.description=description;}
}
