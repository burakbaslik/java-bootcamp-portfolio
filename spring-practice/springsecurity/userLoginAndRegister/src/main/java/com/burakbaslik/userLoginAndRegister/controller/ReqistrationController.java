package com.burakbaslik.userLoginAndRegister.controller;

import com.burakbaslik.userLoginAndRegister.model.MyAppUser;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReqistrationController {
    @PostMapping(value = "/req/signup", consumes = "application/json")
    public MyAppUser createUser(@RequestBody MyAppUser myAppUser) {

    }
}
