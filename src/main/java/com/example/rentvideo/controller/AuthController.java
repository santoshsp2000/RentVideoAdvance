
package com.example.rentvideo.controller;

import com.example.rentvideo.entity.User;
import com.example.rentvideo.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

private final AuthService authService;

@PostMapping("/register")
public User register(@RequestBody User user){
return authService.register(user);
}

}
