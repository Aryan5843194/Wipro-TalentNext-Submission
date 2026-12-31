package com.aryan.capstone.student.service;
import com.aryan.capstone.student.dto.AuthDtos.*;
import com.aryan.capstone.student.kafka.StudentEventProducer;
import com.aryan.capstone.student.model.*;
import com.aryan.capstone.student.repository.StudentRepository;
import com.aryan.capstone.student.security.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
    private final StudentRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final StudentEventProducer eventProducer;
    public AuthService(StudentRepository repository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                       StudentEventProducer eventProducer) {
        this.repository = repository; this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager; this.jwtUtil = jwtUtil;
        this.eventProducer = eventProducer;
    }
    public AuthResponse register(RegisterRequest request) {
        if (repository.existsByEmail(request.email()))
            throw new RuntimeException("Email already registered: " + request.email());
        Role role = request.role() == null ? Role.STUDENT : request.role();
        Student student = new Student(request.name(), request.email(),
                passwordEncoder.encode(request.password()), request.course(), role);
        Student saved = repository.save(student);
        eventProducer.publish("STUDENT_REGISTERED", saved.getId(), saved.getEmail());
        return login(new LoginRequest(request.email(), request.password()));
    }
    public AuthResponse login(LoginRequest request) {
        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        UserDetails user = (UserDetails) auth.getPrincipal();
        Student student = repository.findByEmail(request.email()).orElseThrow();
        return new AuthResponse(jwtUtil.generateToken(user), student.getEmail(), student.getRole());
    }
}
