package com.skillproof;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
interface UserRepository extends JpaRepository<User,Long>{Optional<User> findByEmail(String email); boolean existsByEmail(String email);}
interface SkillRepository extends JpaRepository<Skill,Long>{List<Skill> findByUserId(Long userId);}
interface ChallengeRepository extends JpaRepository<Challenge,Long>{}
interface SubmissionRepository extends JpaRepository<Submission,Long>{List<Submission> findByUserIdOrderBySubmittedAtDesc(Long userId);}
