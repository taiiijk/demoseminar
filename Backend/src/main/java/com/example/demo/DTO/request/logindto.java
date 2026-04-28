package com.example.demo.DTO.request;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class logindto {
    @NotBlank(message = "Username không được trống")

    private String tenDangNhap;
    @NotBlank(message = "Password không được trống")
    private String matKhau;
}
