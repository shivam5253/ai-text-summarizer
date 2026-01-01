import { useState } from "react";
import { summarizeText } from "./services/summaryService";
import "./index.css";

function App() {
  const [text, setText] = useState("");
  const [summary, setSummary] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleSummarize = async () => {
    if (!text.trim()) {
      alert("Please enter some text");
      return;
    }

    try {
      setLoading(true);
      setError("");
      const data = await summarizeText(text);
      setSummary(data.summary);
    } catch (err) {
      setError("Failed to summarize text");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container">
      <h1>AI Text Summarizer</h1>

      <textarea
        placeholder="Paste text here..."
        value={text}
        onChange={(e) => setText(e.target.value)}
      />

      <button onClick={handleSummarize} disabled={loading}>
        {loading ? "Summarizing..." : "Summarize"}
      </button>

      {summary && (
        <div className="result">
          <h3>Summary</h3>
          <p>{summary}</p>
        </div>
      )}

      {error && <p className="error">{error}</p>}
    </div>
  );
}

export default App;
