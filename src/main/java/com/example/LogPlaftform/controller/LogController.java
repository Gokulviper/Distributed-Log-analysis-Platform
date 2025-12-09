package com.example.LogPlaftform.controller;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.LogPlaftform.dto.LogRequest;
import com.example.LogPlaftform.service.LogService;
import com.example.LogPlaftform.model.*;




@RestController
@RequestMapping("/api/logs")
public class LogController {
	
    
	@Autowired
    private LogService logService;

    @PostMapping
    public ResponseEntity<String> submitLog(@RequestBody LogRequest request) {
        logService.saveLog(request);
        return ResponseEntity.ok("Log saved successfully");
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<LogEntry>> searchLogs(
            @RequestParam String serviceName,
            @RequestParam Instant start,
            @RequestParam Instant end) {

        List<LogEntry> logs = logService.searchLogs(serviceName, start, end);
        return ResponseEntity.ok(logs);
    }
    
    @PostMapping("/generate")
    public ResponseEntity<String> generateDummyLogs(@RequestParam(defaultValue = "50") int count) {
        logService.generateDummyLogs(count);
        return ResponseEntity.ok(count + " dummy logs generated");
    }


}


