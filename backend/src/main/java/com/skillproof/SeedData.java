package com.skillproof;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
@Configuration
class SeedData {
 @Bean CommandLineRunner seed(ChallengeRepository repo){return args->{
  if(repo.count()==0){
   repo.save(new Challenge("Two Sum","Easy","Arrays","Given an integer array and a target, return indices of two numbers whose sum equals the target."));
   repo.save(new Challenge("Valid Parentheses","Easy","Stack","Determine whether every opening bracket is closed in the correct order."));
   repo.save(new Challenge("Longest Substring Without Repeating Characters","Medium","Strings","Find the length of the longest substring without repeating characters."));
   repo.save(new Challenge("Merge Intervals","Medium","Arrays","Merge all overlapping intervals and return the resulting intervals."));
   repo.save(new Challenge("Binary Tree Level Order","Medium","Trees","Return the level-order traversal of a binary tree."));
  }
 };}
}
