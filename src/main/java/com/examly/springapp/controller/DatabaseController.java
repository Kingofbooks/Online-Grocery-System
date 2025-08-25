package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/db")
public class DatabaseController {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/table/{tableName}")
    public ResponseEntity<List<Map<String, Object>>> getTableData(@PathVariable String tableName) {
        List<String> allowedTables = Arrays.asList("cart_items", "categories", "order_item", "order_items", "orders",
                "product", "products", "users", "vendors");
        if (!allowedTables.contains(tableName)) {
            return ResponseEntity.badRequest().body(Collections.emptyList());
        }
        List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT * FROM " + tableName);
        return ResponseEntity.ok(rows);
    }
}
