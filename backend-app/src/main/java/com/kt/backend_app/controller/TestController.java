package com.kt.backend_app.controller;

import com.kt.backend_app.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {
    
    @Autowired
    private DataSource dataSource;
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @GetMapping("/db-connection")
    public Map<String, Object> testDbConnection() {
        Map<String, Object> result = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            result.put("status", "SUCCESS");
            result.put("message", "데이터베이스 연결 성공!");
            result.put("database", connection.getMetaData().getDatabaseProductName());
            result.put("version", connection.getMetaData().getDatabaseProductVersion());
            result.put("url", connection.getMetaData().getURL());
            result.put("username", connection.getMetaData().getUserName());
            
        } catch (SQLException e) {
            result.put("status", "ERROR");
            result.put("message", "데이터베이스 연결 실패: " + e.getMessage());
            result.put("error", e.toString());
        }
        
        return result;
    }
    
    @GetMapping("/db-query")
    public Map<String, Object> testDbQuery() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 간단한 쿼리 실행
            String sql = "SELECT 1 as test_value, current_timestamp as current_time";
            Map<String, Object> queryResult = jdbcTemplate.queryForMap(sql);
            
            result.put("status", "SUCCESS");
            result.put("message", "데이터베이스 쿼리 실행 성공!");
            result.put("queryResult", queryResult);
            
        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", "데이터베이스 쿼리 실행 실패: " + e.getMessage());
            result.put("error", e.toString());
        }
        
        return result;
    }
    
    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("timestamp", java.time.LocalDateTime.now());
        result.put("message", "애플리케이션이 정상적으로 실행 중입니다.");
        return result;
    }
}
