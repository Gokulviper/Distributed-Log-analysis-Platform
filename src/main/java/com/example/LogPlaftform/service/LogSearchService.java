package com.example.LogPlaftform.service;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.*;
import com.example.LogPlaftform.model.LogEntry;
import com.example.LogPlaftform.model.LogEntryKey;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.*;

@Service
public class LogSearchService {

    private final CqlSession session;

    public LogSearchService(CqlSession session) {
        this.session = session;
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

            // Convert byte[] -> ByteBuffer (required for Spring Boot 4)
            ByteBuffer buffer = ByteBuffer.wrap(ps.toBytes());
            builder.setPagingState(buffer);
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

        Map<String, Object> response = new HashMap<>();
        response.put("logs", logs);
        response.put("nextPageState", nextToken);

        return response;
    }
}
