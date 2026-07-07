import { useState } from "react";
import axios from "axios";

export const SignUp = () => {
    const [student, setStudent] = useState({
        id: "",
        name: "",
        mark: "",
        gender: ""
    });

    const handleChange = (e) => {
        setStudent({
            ...student,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            // Convert number fields from string to number
            const studentData = {
                id: Number(student.id),
                name: student.name,
                mark: Number(student.mark),
                gender: student.gender
            };

            console.log(studentData);

            const response = await axios.post(
                "http://localhost:8080/students",
                studentData
            );

            console.log(response.data);

            alert("Student Registered Successfully");

            setStudent({
                id: "",
                name: "",
                mark: "",
                gender: ""
            });

        } catch (error) {
            console.error("Error:", error);

            if (error.response) {
                console.log("Status:", error.response.status);
                console.log("Response:", error.response.data);
            }
        }
    };

    return (
        <div className="container">
            <h2>Student Signup</h2>

            <form onSubmit={handleSubmit}>

                <div className="form-group">
                    <label>ID</label>
                    <input
                        type="number"
                        name="id"
                        value={student.id}
                        onChange={handleChange}
                        placeholder="Enter ID"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Name</label>
                    <input
                        type="text"
                        name="name"
                        value={student.name}
                        onChange={handleChange}
                        placeholder="Enter Name"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Mark</label>
                    <input
                        type="number"
                        name="mark"
                        value={student.mark}
                        onChange={handleChange}
                        placeholder="Enter Mark"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Gender</label>
                    <select
                        name="gender"
                        value={student.gender}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Select Gender</option>
                        <option value="male">Male</option>
                        <option value="female">Female</option>
                        <option value="other">Other</option>
                    </select>
                </div>

                <button type="submit">
                    Register Student
                </button>

            </form>
        </div>
    );
};