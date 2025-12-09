package com.example.LogPlaftform.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.LogPlaftform.model.LogEntry;
import com.example.LogPlaftform.model.LogEntryKey;

@Repository
public interface LogRepository extends CassandraRepository<LogEntry, LogEntryKey> {

	@Query("SELECT * FROM logs WHERE service_name = :serviceName AND log_timestamp >= :start AND log_timestamp <= :end")
	List<LogEntry> searchLogs(String serviceName, Instant start, Instant end);

}