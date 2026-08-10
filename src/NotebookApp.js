import React, { useState } from "react";
function NotebookApp() {
  const [notes, setNotes] = useState([]);
  const [input, setInput] = useState("");
  const [editIndex, setEditIndex] = useState(null);
  const handleSubmit = () => {
    if (input.trim() === "") return;
    setNotes([...notes, input]);
    setInput("");
  };
  const handleUpdate = () => {
    if (editIndex === null || input.trim() === "") return;
    const updated = [...notes];
    updated[editIndex] = input;
    setNotes(updated);
    setInput("");
    setEditIndex(null);
  };
  const handleDelete = (index) => {
    const filtered = notes.filter((_, i) => i !== index);
    setNotes(filtered);
  };
  return (
    <div className="notebook-container">
      <h2>Notebook App</h2>
      <input
        type="text"
        value={input}
        onChange={(e) => setInput(e.target.value)}
        placeholder="Enter a line..."
      />
      <div className="buttons">
        <button onClick={handleSubmit}>Submit</button>
        <button onClick={handleUpdate}>Update</button>
      </div>
      <h3>Notes:</h3>
      <ul>
        {notes.map((note, index) => (
          <li key={index}>
            {note}
            <button onClick={() => setEditIndex(index)}>Edit</button>
            <button onClick={() => handleDelete(index)}>Delete</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
export default NotebookApp;