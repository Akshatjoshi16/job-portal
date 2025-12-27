export default function JobCard({ job, onApply, applied }) {
  return (
    <div className="bg-white p-6 rounded-lg shadow hover:shadow-lg transition">
      <h3 className="text-xl font-bold mb-2">{job.title}</h3>
      <p className="text-gray-600">{job.company} • {job.location}</p>
      <p className="text-sm mt-3 text-gray-700">{job.description}</p>

      <button
        onClick={() => onApply(job.id)}
        disabled={applied}
        className={`mt-4 w-full py-2 rounded font-semibold ${
          applied
            ? "bg-gray-300 text-gray-600"
            : "bg-blue-600 text-white hover:bg-blue-700"
        }`}
      >
        {applied ? "Already Applied" : "Apply"}
      </button>
    </div>
  );
}
