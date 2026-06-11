import React, { useState, useEffect } from 'react';
import StudentService from './StudentService';
import { useNavigate, useParams } from 'react-router-dom';
import '../css/reg.css'; // Custom CSS

const UpdateStudent = () => {
  const [name, setName] = useState('');
  const [age, setAge] = useState('');
  const { id  } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    StudentService.getStudentById(id)
      .then((res) => {
        const student = res.data;
        setName(student.name);
        setAge(student.age);
      })
      .catch((error) => {
        console.error('Error fetching student data:', error);
      });
  }, [id]);

  const updateStudent = (event) => {
    event.preventDefault();
    const student = { 
      id :id, 
      name:name, 
      age :age};

    StudentService.updateStudent(id, student)
      .then(() => {
        navigate('/list'); // Navigate back to the list after successful update
      })
      .catch((error) => {
        console.error('Error updating student:', error);
      });
  };

  const cancel = () => {
    navigate('/');
  };

  return (
    <div className="form-container">
      <h2>Update Student</h2>
      <form onSubmit={updateStudent}>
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
          <button type="submit" className="btn btn-save">
            Save
          </button>
          <button type="button" className="btn btn-cancel" onClick={cancel}>
            Cancel
          </button>
        </div>
      </form>
    </div>
  );
};

export default UpdateStudent;
