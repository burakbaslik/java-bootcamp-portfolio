package com.burakbaslik.userLoginAndRegister.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContentController {

    /*@GetMapping("/login")
    public String login(){
        return "login";
    }


    @GetMapping("req/signup")
    public String signup() {
        return "signup";
    }*/
    @GetMapping("/login")
    public String login() {
        return "forward:/login.html";  // login.html dosyasını gösterir, URL /login kalır
    }

    @GetMapping("/req/signup")
    public String signup() {
        return "forward:/signup.html";
    }
}
