package com.skillproof;
import jakarta.persistence.*;
@Entity @Table(name="skills")
public class Skill {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String name;
 public int score;
 public String category;
 @ManyToOne(fetch=FetchType.LAZY) public User user;
 protected Skill(){}
 public Skill(String name,int score,String category,User user){this.name=name;this.score=score;this.category=category;this.user=user;}
}
