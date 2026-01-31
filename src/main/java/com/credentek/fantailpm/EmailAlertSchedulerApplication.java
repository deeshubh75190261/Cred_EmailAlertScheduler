package com.credentek.fantailpm;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmailAlertSchedulerApplication {

static Logger log = LogManager.getLogger(EmailAlertSchedulerApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(EmailAlertSchedulerApplication.class, args);
		
		log.info("**************************************************");
		log.info("Main mathod start successfully......!!");
		log.info("**************************************************");
	}

}
