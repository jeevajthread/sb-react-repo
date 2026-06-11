import React from 'react';
import { useNavigate } from 'react-router-dom';
import '../css/welcome.css'; 

const Welcome = () => {
  const navigate = useNavigate();

  const addStudent = () => {
   
    navigate('/add');
  };

  const listStudent = () => {
    navigate('/list');
  };

  return (
    <div className="welcome-container">
      <h1 className="welcome-title">Welcome, Admin</h1>
      <div className="button-container">
        <button className="btn btn-add" onClick={addStudent}>
          Add Student
        </button>
        <button className="btn btn-list" onClick={listStudent}>
          List Students
        </button>
      </div>
    </div>
  );
};

export default Welcome;
