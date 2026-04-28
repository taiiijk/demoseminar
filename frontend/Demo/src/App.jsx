import { Routes, Route } from "react-router-dom";
import Login from "./pages/Login";
import Users from "./pages/Users";
import "./App.css";
export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Login />} />
      <Route path="/users" element={<Users />} />
    </Routes>
  );
}
