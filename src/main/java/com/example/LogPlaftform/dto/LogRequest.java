package com.example.LogPlaftform.dto;

import java.util.Map;

import lombok.Data;


@Data
public class LogRequest {
	 private String serviceName;
	    private String logLevel;
	    private String message;
	    private Map<String, String> metadata;
		public String getServiceName() {
			return serviceName;
		}
		public void setServiceName(String serviceName) {
			this.serviceName = serviceName;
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
