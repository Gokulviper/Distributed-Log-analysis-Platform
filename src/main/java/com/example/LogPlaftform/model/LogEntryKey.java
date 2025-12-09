package com.example.LogPlaftform.model;

import java.time.Instant;

import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;

@PrimaryKeyClass
public class LogEntryKey {
	 @PrimaryKeyColumn(name = "service_name", type = PrimaryKeyType.PARTITIONED)
	    private String serviceName;

	    @PrimaryKeyColumn(name = "log_timestamp", type = PrimaryKeyType.CLUSTERED)
	    private Instant logTimestamp;

	    // getters & setters

	    public String getServiceName() {
	        return serviceName;
	    }

	    public void setServiceName(String serviceName) {
	        this.serviceName = serviceName;
	    }

	    public Instant getLogTimestamp() {
	        return logTimestamp;
	    }

	    public void setLogTimestamp(Instant logTimestamp) {
	        this.logTimestamp = logTimestamp;
	    }
	}