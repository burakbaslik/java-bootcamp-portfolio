package com.burakbaslik.in_memory.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/private")
public class PrivateController {

    @GetMapping
    public String helloWorldPrivate() {
        return "Hello World private";
    }

    //Alttakiler role göre verilenler
    //@PreAuthorize("hasRole('USER')") // Bunun aynısını Securityfilterchain içindef de yapabilirsin
    @GetMapping("/user")
    public String helloWorldUser() {
        return "Hello World! Private user";
    }

    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String helloWorldAdmin() {
        return "Hello World! Private admin";
    }
}
