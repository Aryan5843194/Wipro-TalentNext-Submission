package com.aryan.capstone.student.security;
import com.aryan.capstone.student.repository.StudentRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final StudentRepository repository;
    public CustomUserDetailsService(StudentRepository repository) { this.repository = repository; }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findByEmail(email)
            .map(s -> new User(s.getEmail(), s.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_" + s.getRole().name()))))
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }
}
