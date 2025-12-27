import { Briefcase, LogOut, User } from "lucide-react";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const { user, logout } = useAuth();

  return (
    <nav className="bg-white shadow-md px-6 py-4 flex justify-between items-center">
      <div className="flex items-center gap-2">
        <Briefcase className="text-blue-600" size={28} />
        <span className="text-xl font-bold text-gray-800">JobPortal</span>
      </div>

      <div className="flex items-center gap-6">
        <div className="flex items-center gap-2 text-gray-700">
          <User size={18} />
          <span className="font-medium">{user.email}</span>
          <span className="ml-2 px-2 py-1 text-xs rounded-full bg-blue-100 text-blue-700 font-semibold">
            {user.role}
          </span>
        </div>

        <button
          onClick={logout}
          className="flex items-center gap-2 text-red-600 hover:bg-red-50 px-3 py-2 rounded-lg transition"
        >
          <LogOut size={18} />
          Logout
        </button>
      </div>
    </nav>
  );
}
