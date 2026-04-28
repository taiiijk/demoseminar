package com.example.demo.Service;

import com.example.demo.DTO.Response.Registerresponse;
import com.example.demo.DTO.Response.loginresponse;
import com.example.demo.DTO.request.Registerrequest;
import com.example.demo.DTO.request.logindto;
import com.example.demo.Entity.Users;
import com.example.demo.Repository.Userrepository;
import com.example.demo.exception.Authexception;
import com.example.demo.jwt.jwtutil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class Authservice {
    @Autowired
    private Userrepository repo;
    @Autowired
    private BCryptPasswordEncoder encoder;
    @Autowired
    private jwtutil jwtutil;
    public loginresponse login(logindto req) {
        Users user = repo.findBytenDangNhap(req.getTenDangNhap());
        System.out.println(req.getTenDangNhap());
        System.out.println(req.getMatKhau());

        if (user == null) {
            throw new Authexception("Sai tài khoản");
        }

        if (!encoder.matches(req.getMatKhau(), user.getMatKhau())) {
            throw new Authexception("Sai mật khẩu");
        }
        String token = jwtutil.generateToken(user.getTenDangNhap());
        return new loginresponse("Login thành công",token);
    }
    public Registerresponse register(Registerrequest req) {


        Users check = repo.findBytenDangNhap(req.getTenDangNhap());
        if (check != null) {
            throw new Authexception("Tài khoản đã tồn tại");
        }

        // tạo user mới
        Users nd = new Users();
        nd.setTenDangNhap(req.getTenDangNhap());

        // hash password
        String hash = encoder.encode(req.getMatKhau());
        nd.setMatKhau(hash);

        repo.save(nd);

        return new Registerresponse("Đăng ký thành công");
    }
}
