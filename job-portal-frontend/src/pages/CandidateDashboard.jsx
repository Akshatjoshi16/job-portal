import { useEffect, useState } from "react";
import api from "../api/api";
import JobCard from "../components/JobCard";
import Loader from "../components/Loader";

export default function CandidateDashboard() {
  const [jobs, setJobs] = useState([]);
  const [applied, setApplied] = useState(new Set());
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    api.get("/api/jobs").then(res => {
      setJobs(res.data);
      setLoading(false);
    });
  }, []);

  const apply = async (id) => {
    await api.post(`/api/applications/${id}`);
    setApplied(new Set([...applied, id]));
  };

  if (loading) return <Loader />;

  return (
    <div className="p-6 grid md:grid-cols-2 gap-6">
      {jobs.map(job => (
        <JobCard
          key={job.id}
          job={job}
          applied={applied.has(job.id)}
          onApply={apply}
        />
      ))}
    </div>
  );
}
