package com.datasoft.mfs.oauth2resourceserver.config;

import com.datasoft.mfs.oauth2resourceserver.properties.ResourceServerProperties;
import com.datasoft.mfs.oauth2resourceserver.utils.RestTemplateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configurers.ResourceServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.token.RemoteTokenServices;
import org.springframework.util.Assert;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import java.util.Arrays;

/**
 * Created by sbsatter on 6/12/18.
 */
@Configuration
@EnableResourceServer
@EnableConfigurationProperties(ResourceServerProperties.class)
@Slf4j
public class ResourceServerConfiguration extends ResourceServerConfigurerAdapter {
	private static SSLSocketFactory sslSocketFactory;
	private static SSLContext sslContext;
	private static ClientHttpRequestFactory clientHttpRequestFactory;
	private static RestTemplate restTemplate;
	@Autowired
	private ResourceServerProperties resourceServerProperties;


	@Override
	public void configure(HttpSecurity http) throws Exception {
		http
				.cors()
				.and()
				.requestMatchers().antMatchers("/**")
				.and().authorizeRequests()
				.antMatchers("/**").authenticated()
				.and().formLogin().disable()
//				.and().exceptionHandling().accessDeniedHandler(new OAuth2AccessDeniedHandler())
		;
	}

	@Bean
	@ConditionalOnMissingBean
	protected CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration corsConfiguration = new CorsConfiguration();
		corsConfiguration.setAllowedOrigins(Arrays.asList("*"));
		corsConfiguration.setAllowedMethods(Arrays.asList("GET", "POST"));
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", corsConfiguration);
		return source;
	}

	public static RestTemplate getRestTemplate() {
		if (restTemplate != null) {
			return restTemplate;
		}
		restTemplate = new RestTemplate();
		restTemplate.setRequestFactory(RestTemplateUtil.getClientHttpRequestFactory());
		return restTemplate;
	}

	@Override
	public final void configure(ResourceServerSecurityConfigurer configurer) {
		Assert.notNull(resourceServerProperties, "Resource Server Configuration is missing");
		Assert.hasText(resourceServerProperties.getResourceId(), "Resource ID is missing");
		Assert.hasText(resourceServerProperties.getClientId(), "Client ID is missing");
		Assert.hasText(resourceServerProperties.getClientSecret(), "Client secret is missing");
		Assert.hasText(resourceServerProperties.getCheckTokenEndpoint(), "Check token URL is missing");
		configurer.resourceId(resourceServerProperties.getResourceId());
		RemoteTokenServices remoteTokenServices = new RemoteTokenServices();
		remoteTokenServices.setCheckTokenEndpointUrl(resourceServerProperties.getCheckTokenEndpoint());
		remoteTokenServices.setClientId(resourceServerProperties.getClientId());
		remoteTokenServices.setClientSecret(resourceServerProperties.getClientSecret());
		remoteTokenServices.setRestTemplate(getRestTemplate());
//		remoteTokenServices.readAccessToken()
		configurer.tokenServices(remoteTokenServices);
	}

}
