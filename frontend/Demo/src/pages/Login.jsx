import { useState } from "react";
import api from "../api/axios";
import { useNavigate } from "react-router-dom";

export default function Login() {
  const [isLogin, setIsLogin] = useState(true);

  const [tenDangNhap, setTenDangNhap] = useState("");
  const [matKhau, setMatKhau] = useState("");

  const nav = useNavigate();

  const handleSubmit = async () => {
    try {
      const url = isLogin ? "/auth/login" : "/auth/register";

      const res = await api.post(url, {
        tenDangNhap,
        matKhau,
      });

      if (isLogin) {
        localStorage.setItem("token", res.data.token);
        alert(res.data.message || "Login thành công");
        nav("/users");
      } else {
        alert(res.data.message || "Đăng ký thành công");
        setIsLogin(true);
      }
    } catch (err) {
      const data = err.response?.data;

      console.log("ERROR:", data);

      // 🔥 có validation errors
      if (data?.errors && Object.keys(data.errors).length > 0) {
        const msg = Object.values(data.errors).join("\n");
        alert(msg);
        return;
      }

      // 🔥 lỗi thường (auth, runtime, server)
      alert(data?.message || "Lỗi hệ thống");
    }
  };

  return (
    <div className="login-container">
      <h2>{isLogin ? "Login" : "Register"}</h2>

      <input
        placeholder="Username"
        value={tenDangNhap}
        onChange={(e) => setTenDangNhap(e.target.value)}
      />

      <input
        type="password"
        placeholder="Password"
        value={matKhau}
        onChange={(e) => setMatKhau(e.target.value)}
      />

      <button onClick={handleSubmit}>{isLogin ? "Login" : "Register"}</button>

      <p
        style={{ cursor: "pointer", color: "blue" }}
        onClick={() => setIsLogin(!isLogin)}
      >
        {isLogin ? "Chưa có tài khoản? Đăng ký" : "Đã có tài khoản? Đăng nhập"}
      </p>
    </div>
  );
}
