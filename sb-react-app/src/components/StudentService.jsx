import axios from "axios";

const EDUCONNECT_URL = "http://localhost:8080/sc";

const StudentService = {

    getAllStudent: () =>
        axios.get(`${EDUCONNECT_URL}/list`),

    saveStudent: (student) =>
        axios.post(`${EDUCONNECT_URL}/save`, student),

    deleteStudent: (id) =>
        axios.delete(`${EDUCONNECT_URL}/delete/${id}`),

    getStudentById: (id) =>
        axios.get(`${EDUCONNECT_URL}/get/${id}`),

    updateStudent: (id, student) =>
        axios.put(`${EDUCONNECT_URL}/update/${id}`, student)
};

export default StudentService;