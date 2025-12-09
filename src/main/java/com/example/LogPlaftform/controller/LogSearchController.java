package com.example.LogPlaftform.controller;

import com.example.LogPlaftform.service.LogSearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/logs")
public class LogSearchController {

    private final LogSearchService searchService;

    public LogSearchController(LogSearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchLogs(
            @RequestParam String serviceName,
            @RequestParam Instant start,
            @RequestParam Instant end,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String pageState
    ) {
        Map<String, Object> result = searchService.searchWithPaging(
                serviceName,
                start,
                end,
                pageSize,
                pageState
        );

        return ResponseEntity.ok(result);
    }
}
