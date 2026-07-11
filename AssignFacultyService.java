package com.student.Spms.repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class ParentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 1. Student Marks fetch panna
    public List<Map<String, Object>> getStudentMarks(String rollNo) {
        String sql = "SELECT skill_name, mark FROM student_marks WHERE roll_no = ?";
        return jdbcTemplate.queryForList(sql, rollNo);
    }

    // 2. Attendance percentage fetch panna
    public Map<String, Object> getStudentAttendance(String rollNo) {
        try {
            String sql = "SELECT percentage FROM students_attendance WHERE roll_no = ? LIMIT 1";
            return jdbcTemplate.queryForMap(sql, rollNo);
        } catch (Exception e) {
            return null; // Data illana null
        }
    }

    // 3. Email Alert anuppa Student/Parent Email ID fetch panna
    public String getStudentEmail(String rollNo) {
        try {
            // Unga table-la 'email' or 'parent_email' nu column name check pannunga
            String sql = "SELECT email FROM students WHERE roll_no = ?";
            return jdbcTemplate.queryForObject(sql, String.class, rollNo);
        } catch (Exception e) {
            return null; // Email illana null
        }
    }
}