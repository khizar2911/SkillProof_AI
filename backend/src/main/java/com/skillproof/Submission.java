package com.skillproof;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="submissions")
public class Submission {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.LAZY) public User user;
 @ManyToOne(fetch=FetchType.EAGER) public Challenge challenge;
 @Column(length=12000) public String sourceCode;
 public String language; public String status; public int score; public Instant submittedAt=Instant.now();
 protected Submission(){}
 public Submission(User u,Challenge c,String code,String language,String status,int score){this.user=u;this.challenge=c;this.sourceCode=code;this.language=language;this.status=status;this.score=score;}
}
