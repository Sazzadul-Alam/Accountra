package com.datasoft.ledgerLogic.server.commons.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource({"classpath:mail.properties"})
public class ApplicationPropertiesConfig {

}
