package com.example.TCEDomi;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class testController {
    private final JdbcTemplate jdbcTemplate;

    public testController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/apurement")
    public List<Map<String, Object>> getApurementData() {
        String sql = "SELECT * FROM domi.APUREMENT WHERE ROWNUM <= 10";
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        return rows;
    }
}
