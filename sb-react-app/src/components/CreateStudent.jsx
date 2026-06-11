import React, { useState } from 'react';
import StudentService from './StudentService';
import { useNavigate } from 'react-router-dom';
import '../css/reg.css'; // Assuming your custom CSS file

const CreateStudent = () => {
  const [name, setName] = useState('');
  const [age, setAge] = useState('');
  const navigate = useNavigate();

  const saveStudent = (e) => {
    e.preventDefault();

    const student = {
      name: name,
      age: age
    };

    StudentService.saveStudent(student)
      .then(() => {
        navigate('/list'); // Navigate to the student list after saving
      })
      .catch((error) => {
        console.error('There was an error saving the student!', error);
      });
  };

  const cancel = () => {
    navigate('/');
  };

  return (
    <div className="form-container">
      <h2>Create Student</h2>
      <form onSubmit={saveStudent}>
        <div className="form-group">
          <label htmlFor="name">Name:</label>
          <input
            type="text"
            id="name"
            placeholder="Enter Name"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </div>

        <div className="form-group">
          <label htmlFor="age">Age:</label>
          <input
            type="number"
            id="age"
            placeholder="Enter Age"
            value={age}
            onChange={(e) => setAge(e.target.value)}
            required
          />
        </div>

        <div className="button-group">
          <button type="submit" className="btn-save">
            Save
          </button>
          <button type="button" className="btn-cancel" onClick={cancel}>
            Cancel
          </button>
        </div>
      </form>
    </div>
  );
};

export default CreateStudent;
