package com.burakbaslik.jwt_token.controller;


import com.burakbaslik.jwt_token.dto.AuthRequest;
import com.burakbaslik.jwt_token.dto.CreateUserRequest;
import com.burakbaslik.jwt_token.model.User;
import com.burakbaslik.jwt_token.service.JwtService;
import com.burakbaslik.jwt_token.service.UserService;
import jakarta.servlet.ServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Slf4j
public class UserController {
    private final UserService userService;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public UserController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to Spring Security JWT Token";
    }

    @PostMapping("/addNewUser")
    public User addNewUser(@RequestBody CreateUserRequest createUserRequest, ServletRequest servletRequest){
        return userService.createUser(createUserRequest);
    }

    @PostMapping("/generateToken")
    public String generateToken(@RequestBody AuthRequest authRequest){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.username(),authRequest.password()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(authRequest.username());

        }
        log.info("invalid username" + authRequest.username());
        throw new UsernameNotFoundException("invalid username {}" + authRequest.username());
    }

    @GetMapping("/user")
    public String getUserString(){
        return "This is User";
    }

    @GetMapping("/admin")
    public String getAdminString(){
        return "This is Admin";
    }
}
