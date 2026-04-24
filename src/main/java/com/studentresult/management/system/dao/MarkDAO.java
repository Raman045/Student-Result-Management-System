package com.studentresult.management.system.dao;

import com.studentresult.management.system.model.Mark;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MarkDAO {
    private final JdbcTemplate jdbcTemplate;

    public MarkDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Mark> rowMapper = (rs, rowNum) -> new Mark(
            rs.getInt("id"),
            rs.getInt("student_id"),
            rs.getInt("subject_id"),
            rs.getInt("marks_obtained"),
            rs.getInt("total_marks")
    );

    public List<Mark> findByStudentId(Integer studentId) {
        return jdbcTemplate.query("SELECT * FROM marks WHERE student_id = ?", rowMapper, studentId);
    }

    public int upsert(Mark mark) {
        List<Integer> ids = jdbcTemplate.query(
                "SELECT id FROM marks WHERE student_id = ? AND subject_id = ?",
                (rs, rowNum) -> rs.getInt("id"),
                mark.getStudentId(), mark.getSubjectId()
        );

        if (!ids.isEmpty()) {
            return jdbcTemplate.update("UPDATE marks SET marks_obtained = ?, total_marks = ? WHERE id = ?",
                    mark.getMarksObtained(), mark.getTotalMarks(), ids.get(0));
        } else {
            return jdbcTemplate.update("INSERT INTO marks (student_id, subject_id, marks_obtained, total_marks) VALUES (?, ?, ?, ?)",
                    mark.getStudentId(), mark.getSubjectId(), mark.getMarksObtained(), mark.getTotalMarks());
        }
    }

    public int deleteByStudentId(Integer studentId) {
        return jdbcTemplate.update("DELETE FROM marks WHERE student_id = ?", studentId);
    }
}
