package com.skillproof;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.*;

@RestControllerAdvice
class ApiErrors {
 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> bad(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
 @ExceptionHandler(Exception.class) ResponseEntity<?> error(Exception e){return ResponseEntity.status(500).body(Map.of("message","Unexpected server error. Check backend logs."));}
}
@RestController @RequestMapping("/api")
class ApiController {
 private final UserRepository users; private final SkillRepository skills; private final ChallengeRepository challenges; private final SubmissionRepository submissions; private final PasswordEncoder encoder; private final JwtService jwt;
 ApiController(UserRepository users,SkillRepository skills,ChallengeRepository challenges,SubmissionRepository submissions,PasswordEncoder encoder,JwtService jwt){this.users=users;this.skills=skills;this.challenges=challenges;this.submissions=submissions;this.encoder=encoder;this.jwt=jwt;}
 record Register(@NotBlank String name,@Email @NotBlank String email,@Size(min=8) String password){}
 record Login(@Email @NotBlank String email,@NotBlank String password){}
 record AuthResponse(String token,Map<String,Object> user){}
 record SkillRequest(@NotBlank String name,@Min(0) @Max(100) int score,@NotBlank String category){}
 record SubmitRequest(@NotBlank String sourceCode,@NotBlank String language){}
 private Map<String,Object> publicUser(User u){return Map.of("id",u.id,"name",u.name,"email",u.email,"headline",u.headline);}
 private User current(Authentication a){return users.findByEmail(a.getName()).orElseThrow(()->new IllegalArgumentException("User not found"));}
 @PostMapping("/auth/register") ResponseEntity<?> register(@Valid @RequestBody Register r){
  if(users.existsByEmail(r.email().toLowerCase()))throw new IllegalArgumentException("Email is already registered");
  User u=users.save(new User(r.name().trim(),r.email().toLowerCase(),encoder.encode(r.password())));
  return ResponseEntity.ok(new AuthResponse(jwt.create(u.email),publicUser(u)));
 }
 @PostMapping("/auth/login") AuthResponse login(@Valid @RequestBody Login r){
  User u=users.findByEmail(r.email().toLowerCase()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
  if(!encoder.matches(r.password(),u.passwordHash))throw new IllegalArgumentException("Invalid email or password");
  return new AuthResponse(jwt.create(u.email),publicUser(u));
 }
 @GetMapping("/auth/me") Map<String,Object> me(Authentication a){return publicUser(current(a));}
 @GetMapping("/dashboard") Map<String,Object> dashboard(Authentication a){
  User u=current(a); List<Skill> ss=skills.findByUserId(u.id); List<Submission> subs=submissions.findByUserIdOrderBySubmittedAtDesc(u.id);
  int avg=ss.isEmpty()?0:(int)ss.stream().mapToInt(s->s.score).average().orElse(0);
  return Map.of("user",publicUser(u),"skillAverage",avg,"skills",ss.stream().map(s->Map.of("id",s.id,"name",s.name,"score",s.score,"category",s.category)).toList(),"completedChallenges",subs.size(),"recentSubmissions",subs.stream().limit(5).map(s->Map.of("id",s.id,"challenge",s.challenge.title,"status",s.status,"score",s.score)).toList());
 }
 @GetMapping("/skills") List<Map<String,Object>> getSkills(Authentication a){return skills.findByUserId(current(a).id).stream().map(s->Map.<String,Object>of("id",s.id,"name",s.name,"score",s.score,"category",s.category)).toList();}
 @PostMapping("/skills") Map<String,Object> addSkill(@Valid @RequestBody SkillRequest r,Authentication a){Skill s=skills.save(new Skill(r.name(),r.score(),r.category(),current(a)));return Map.of("id",s.id,"name",s.name,"score",s.score,"category",s.category);}
 @GetMapping("/challenges") List<Map<String,Object>> getChallenges(){return challenges.findAll().stream().map(c->Map.<String,Object>of("id",c.id,"title",c.title,"difficulty",c.difficulty,"topic",c.topic,"description",c.description)).toList();}
 @PostMapping("/challenges/{id}/submit") Map<String,Object> submit(@PathVariable Long id,@Valid @RequestBody SubmitRequest r,Authentication a){
  Challenge c=challenges.findById(id).orElseThrow(()->new IllegalArgumentException("Challenge not found"));
  // Academic MVP evaluator: stores the attempt and returns a clearly labelled demo result.
  Submission s=submissions.save(new Submission(current(a),c,r.sourceCode(),r.language(),"REVIEW_REQUIRED",0));
  return Map.of("id",s.id,"status",s.status,"score",s.score,"message","Submission saved. Connect Judge0 for isolated execution and automated test evaluation.");
 }
 @PostMapping("/ai/resume/analyze") Map<String,Object> resume(@RequestBody Map<String,String> body){
  String text=body.getOrDefault("resumeText",""); if(text.isBlank())throw new IllegalArgumentException("Paste resume text first");
  List<String> keywords=List.of("Java","Spring Boot","SQL","React","Git","REST API","Testing","Docker");
  List<String> found=keywords.stream().filter(k->text.toLowerCase().contains(k.toLowerCase())).toList();
  List<String> missing=keywords.stream().filter(k->!found.contains(k)).toList();
  return Map.of("score",Math.min(95,35+found.size()*8),"foundSkills",found,"suggestedSkills",missing,"summary","Initial keyword-based analysis. Configure Gemini API for richer contextual feedback.","recommendations",List.of("Quantify project outcomes with measurable results.","Add links to deployed projects and GitHub repositories.","Tailor the skills section to the target job description."));
 }
 @PostMapping("/ai/interview/feedback") Map<String,Object> interview(@RequestBody Map<String,String> body){
  String answer=body.getOrDefault("answer",""); if(answer.isBlank())throw new IllegalArgumentException("Enter an answer to receive feedback");
  return Map.of("score",Math.min(95,45+Math.min(40,answer.length()/12)),"strengths",List.of("You attempted to explain the concept.","Your response provides a starting point for evaluation."),"improvements",List.of("Structure the answer: definition, example, complexity, trade-offs.","Add a concrete project or coding example.","Keep the explanation concise and technically precise."),"note","Baseline feedback for the academic MVP; connect Gemini for model-generated evaluation.");
 }
 @GetMapping("/roadmap") List<Map<String,Object>> roadmap(){return List.of(Map.of("week","Week 1","title","Core Java and OOP","tasks",List.of("Review OOP principles","Solve 5 array and string problems","Write unit tests")),Map.of("week","Week 2","title","Backend engineering","tasks",List.of("Build REST endpoints","Learn JPA relationships","Add validation and error handling")),Map.of("week","Week 3","title","Full-stack delivery","tasks",List.of("Connect React to APIs","Add authentication flows","Deploy frontend and backend")),Map.of("week","Week 4","title","Interview readiness","tasks",List.of("Complete mock interviews","Improve resume bullets","Publish verified project demos")));}
}
