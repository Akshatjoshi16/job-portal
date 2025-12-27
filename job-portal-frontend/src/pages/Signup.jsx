import { useState } from "react";
import api from "../api/api";
import { useNavigate } from "react-router-dom";

export default function Signup() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    role: "CANDIDATE",
  });

  const signup = async () => {
    await api.post("/api/auth/signup", form);
    navigate("/login");
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100">
      <div className="bg-white p-8 rounded-xl shadow w-96">
        <h2 className="text-xl font-bold mb-4">Signup</h2>
        <input className="w-full mb-2 p-2 border" placeholder="Name" onChange={e=>setForm({...form,name:e.target.value})}/>
        <input className="w-full mb-2 p-2 border" placeholder="Email" onChange={e=>setForm({...form,email:e.target.value})}/>
        <input type="password" className="w-full mb-2 p-2 border" placeholder="Password" onChange={e=>setForm({...form,password:e.target.value})}/>
        <select className="w-full mb-4 p-2 border" onChange={e=>setForm({...form,role:e.target.value})}>
          <option value="CANDIDATE">Candidate</option>
          <option value="RECRUITER">Recruiter</option>
        </select>
        <button onClick={signup} className="w-full bg-green-600 text-white py-2 rounded">
          Signup
        </button>
      </div>
    </div>
  );
}
