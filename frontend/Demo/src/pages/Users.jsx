import { useState } from "react";
import api from "../api/axios";

export default function Users() {
  const [users, setUsers] = useState([]);

  const fetchUsers = async () => {
    try {
      const res = await api.get("/users");
      setUsers(res.data);
    } catch (err) {
      alert(err.response?.data?.message || "Lỗi hệ thống");
    }
  };

  return (
    <div className="user-container">
      <h2>Users</h2>

      <button onClick={fetchUsers}>Get All</button>

      {users.map((u) => (
        <div className="user-card" key={u.tenDangNhap}>
          <span>{u.tenDangNhap}</span>
        </div>
      ))}
    </div>
  );
}
