package com.datasoft.ledgerLogic.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class LedgerLogicApplication {

	
	public static void main(String[] args) {
		SpringApplication.run(LedgerLogicApplication.class, args);
	}

}
