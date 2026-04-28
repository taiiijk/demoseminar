package com.example.demo.Repository;

import com.example.demo.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Userrepository extends JpaRepository<Users, Integer> {
    Users findBytenDangNhap(String TenDangNhap);
}