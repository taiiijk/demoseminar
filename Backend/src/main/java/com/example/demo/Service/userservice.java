package com.example.demo.Service;

import com.example.demo.DTO.Response.userdto;
import com.example.demo.Entity.Users;
import com.example.demo.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class userservice {
    @Autowired
    private Userrepository repo;


    public List<userdto> getAllUsers() {
        List<Users> list = repo.findAll();

        return list.stream()
                .map(nd -> new userdto(
                        nd.getTenDangNhap()

                ))
                .collect(Collectors.toList());
    }

}
