
package com.example.rentvideo.service;

import com.example.rentvideo.entity.*;
import com.example.rentvideo.repository.UserRepository;
import com.example.rentvideo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

private final UserRepository userRepository;
private final JwtUtil jwtUtil;
private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

public User register(User user){
user.setPassword(encoder.encode(user.getPassword()));
return userRepository.save(user);
}

public String login(String email,String password){

User user=userRepository.findByEmail(email).orElseThrow();

if(!encoder.matches(password,user.getPassword()))
throw new RuntimeException("Invalid credentials");

return jwtUtil.generateToken(email);

}

}
