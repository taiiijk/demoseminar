package com.example.demo.Controller;

import com.example.demo.DTO.Response.Registerresponse;
import com.example.demo.DTO.Response.loginresponse;
import com.example.demo.DTO.request.Registerrequest;
import com.example.demo.DTO.request.logindto;
import com.example.demo.Service.Authservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class Authcontroller {

    @Autowired
    private Authservice service;

    @PostMapping("/login")
    public loginresponse login(@Valid @RequestBody logindto req) {
        return service.login(req);
    }
    @PostMapping("/register")

    public Registerresponse register( @Valid @RequestBody Registerrequest req) {

        return service.register(req);
    }
}
