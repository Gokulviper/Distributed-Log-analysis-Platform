package com.example.LogPlaftform.model;

import java.time.Instant;
import lombok.Data;
import java.util.Map;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;

@Table("logs")
@Data
public class LogEntry {
	@PrimaryKey
    private LogEntryKey key;

    @Column("log_level")
    private String logLevel;

    @Column("message")
    private String message;

    @Column("metadata")
    private Map<String, String> metadata;
	    // getters & setters

	    public LogEntryKey getKey() {
	        return key;
	    }

	    public void setKey(LogEntryKey key) {
	        this.key = key;
	    }

	    public String getLogLevel() {
	        return logLevel;
	    }

	    public void setLogLevel(String logLevel) {
	        this.logLevel = logLevel;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public Map<String, String> getMetadata() {
	        return metadata;
	    }

	    public void setMetadata(Map<String, String> metadata) {
	        this.metadata = metadata;
	    }

	}
