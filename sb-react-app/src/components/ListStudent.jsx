import React, { useEffect, useState } from 'react';
import StudentService from './StudentService';
import { useNavigate } from 'react-router-dom';
import '../css/liststudent.css'; // Custom CSS

const ListStudent = () => {
  const [students, setStudents] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    StudentService.getAllStudent().then((res) => {
      setStudents(res.data);
    }).catch((error) => {
      console.error('Error fetching students:', error);
    });
  }, []);

  const deleteStudent = (id) => {
    const confirmDelete = window.confirm('Are you sure you want to delete this student?');
    if (confirmDelete) {
      StudentService.deleteStudent(id)
        .then(() => {
          setStudents(students.filter(student => student.id !== id));
        })
        .catch((error) => {
          console.error('Error deleting student:', error);
        });
    }
  };

  const updateStudent = (id) => {
    navigate(`/update/${id}`);
  };

  const goBack = () => {
    navigate('/');
  };

  return (
    <div className="list-container">
      <h1 className="title">Students List</h1>
      <table className="student-table">
        <thead>
          <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Age</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {students.map((student) => (
            <tr key={student.id}>
              <td>{student.id}</td>
              <td>{student.name}</td>
              <td>{student.age}</td>
              <td>
                <button className="btn btn-update" onClick={() => updateStudent(student.id)}>
                  Update
                </button>
                <button className="btn btn-delete" onClick={() => deleteStudent(student.id)}>
                  Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
      <button className="btn btn-back" onClick={goBack}>
        Back
      </button>
    </div>
  );
};

export default ListStudent;
