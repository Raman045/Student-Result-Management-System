package com.studentresult.management.system.dao;

import com.studentresult.management.system.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAO {
    private final JdbcTemplate jdbcTemplate;

    public StudentDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Student> rowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("roll_no"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("class_name")
    );

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM students", rowMapper);
    }

    public Student findById(Integer id) {
        return jdbcTemplate.queryForObject("SELECT * FROM students WHERE id = ?", rowMapper, id);
    }

    public int save(Student student) {
        return jdbcTemplate.update("INSERT INTO students (roll_no, name, email, class_name) VALUES (?, ?, ?, ?)",
                student.getRollNo(), student.getName(), student.getEmail(), student.getClassName());
    }

    public int update(Student student) {
        return jdbcTemplate.update("UPDATE students SET roll_no = ?, name = ?, email = ?, class_name = ? WHERE id = ?",
                student.getRollNo(), student.getName(), student.getEmail(), student.getClassName(), student.getId());
    }

    public int delete(Integer id) {
        return jdbcTemplate.update("DELETE FROM students WHERE id = ?", id);
    }
}
