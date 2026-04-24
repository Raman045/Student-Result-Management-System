package com.studentresult.management.system.dao;

import com.studentresult.management.system.model.Subject;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SubjectDAO {
    private final JdbcTemplate jdbcTemplate;

    public SubjectDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Subject> rowMapper = (rs, rowNum) -> new Subject(
            rs.getInt("id"),
            rs.getString("subject_code"),
            rs.getString("subject_name")
    );

    public List<Subject> findAll() {
        return jdbcTemplate.query("SELECT * FROM subjects", rowMapper);
    }

    public Subject findById(Integer id) {
        return jdbcTemplate.queryForObject("SELECT * FROM subjects WHERE id = ?", rowMapper, id);
    }
}
