package com.example.LogPlaftform.service;


import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.datastax.oss.driver.api.core.cql.SimpleStatementBuilder;
import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.PagingState;
import com.datastax.oss.driver.api.core.cql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.cassandra.core.CassandraTemplate;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import com.datastax.oss.driver.api.core.cql.PagingState;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import com.example.LogPlaftform.dto.LogRequest;
import com.example.LogPlaftform.model.LogEntry;
import com.example.LogPlaftform.model.LogEntryKey;
import com.example.LogPlaftform.repository.LogRepository;

@Service
public class LogService {
	
	 @Autowired
	    private LogRepository logRepository;
	 @Autowired
	 private CassandraTemplate cassandraTemplate;
	 @Autowired
	 private CqlSession session;
	 public void saveLog(LogRequest request) {

		    LogEntryKey key = new LogEntryKey();
		    key.setServiceName(request.getServiceName());
		    key.setLogTimestamp(Instant.now());

		    LogEntry entry = new LogEntry();
		    entry.setKey(key);
		    entry.setLogLevel(request.getLogLevel());
		    entry.setMessage(request.getMessage());
		    entry.setMetadata(request.getMetadata());

		   
		    logRepository.save(entry);
		}
	 
	 public List<LogEntry> searchLogs(String serviceName, Instant start, Instant end) {
		    return logRepository.searchLogs(serviceName, start, end);
		}
	 
	 public void generateDummyLogs(int count) {
		    for (int i = 0; i < count; i++) {

		        LogEntryKey key = new LogEntryKey();
		        key.setServiceName("test-service");
		        key.setLogTimestamp(Instant.now().minusSeconds(i * 60)); // each log 1 min older

		        LogEntry entry = new LogEntry();
		        entry.setKey(key);
		        entry.setLogLevel(i % 2 == 0 ? "INFO" : "ERROR");
		        entry.setMessage("Dummy log entry number " + i);
		        entry.setMetadata(Map.of("index", String.valueOf(i)));

		        logRepository.save(entry);
		    }
		}
	 public Map<String, Object> searchWithPaging(
		        String serviceName,
		        Instant start,
		        Instant end,
		        int pageSize,
		        String pageState
		) {

		    String cql = "SELECT * FROM logs WHERE service_name = ? AND log_timestamp >= ? AND log_timestamp <= ?";

		    SimpleStatementBuilder builder = SimpleStatement.builder(cql)
		            .addPositionalValue(serviceName)
		            .addPositionalValue(start)
		            .addPositionalValue(end)
		            .setPageSize(pageSize);

		    if (pageState != null && !pageState.isEmpty()) {
		        PagingState ps = PagingState.fromString(pageState);
		        ByteBuffer buffer = ByteBuffer.wrap(ps.toBytes());
		        builder.setPagingState(buffer);
 // <-- REQUIRED for Spring Boot 4.x
		    }

		    SimpleStatement stmt = builder.build();
		    ResultSet rs = session.execute(stmt);

		    List<LogEntry> logs = new ArrayList<>();
		    rs.forEach(row -> {
		        LogEntry entry = new LogEntry();
		        LogEntryKey key = new LogEntryKey();

		        key.setServiceName(row.getString("service_name"));
		        key.setLogTimestamp(row.getInstant("log_timestamp"));

		        entry.setKey(key);
		        entry.setLogLevel(row.getString("log_level"));
		        entry.setMessage(row.getString("message"));
		        entry.setMetadata(row.getMap("metadata", String.class, String.class));

		        logs.add(entry);
		    });

		    PagingState next = rs.getExecutionInfo().getSafePagingState();
		    String nextToken = next != null ? next.toString() : null;

		    Map<String, Object> result = new HashMap<>();
		    result.put("logs", logs);
		    result.put("nextPageState", nextToken);

		    return result;
		}

}
