package com.example.demo.Controller;

import com.example.demo.DTO.Response.userdto;
import com.example.demo.Service.userservice;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class Usercontroller {
    @Autowired
    private userservice userservice;
    @GetMapping
    public List<userdto> getAll() {
        return userservice.getAllUsers();
    }
}
