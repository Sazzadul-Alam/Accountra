package com.datasoft.mfs.oauth2resourceserver.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("resource-server")
@Data
public class ResourceServerProperties {
	private String message;
	private String resourceId;
	private String checkTokenEndpoint;
	private String clientId;
	private String clientSecret;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getResourceId() {
		return resourceId;
	}

	public void setResourceId(String resourceId) {
		this.resourceId = resourceId;
	}

	public String getCheckTokenEndpoint() {
		return checkTokenEndpoint;
	}

	public void setCheckTokenEndpoint(String checkTokenEndpoint) {
		this.checkTokenEndpoint = checkTokenEndpoint;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public void setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
	}
}
