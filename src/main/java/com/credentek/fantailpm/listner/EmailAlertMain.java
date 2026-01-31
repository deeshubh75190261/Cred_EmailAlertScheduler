package com.credentek.fantailpm.listner;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Service;

import com.credentek.fantailpm.manager.ManagerOrchestrator;
import com.credentek.fantailpm.pojo.ProcessAlertRequest;
import com.credentek.fantailpm.service.EmailAlertService;

@Service
public class EmailAlertMain implements ApplicationListener<ContextRefreshedEvent> {

	@Autowired
	private EmailAlertService emailAlertService;

	@Autowired
	private ManagerOrchestrator managerOrchestrator;

	static Logger log = LogManager.getLogger(EmailAlertMain.class);

	@Override
	public void onApplicationEvent(ContextRefreshedEvent event) {

		try {

			try {
				new java.io.File(".").getCanonicalPath();
			} catch (IOException e) {
				log.error("Exception :: ", e);
			}

			log.info("**********************************************");
			log.info("Main Method for EmailSend Started !!!");
			log.info("**********************************************");

			while (true) {

				List<ProcessAlertRequest> p_scheduleRequest = emailAlertService.GetEmailForProcessing();

				log.info("Total = " + p_scheduleRequest.size() + " New Email Send Request arrived at " + new Date());

				for (ProcessAlertRequest singleProcess : p_scheduleRequest) {

					managerOrchestrator.F510(singleProcess.m_alertID);
				}
				
				log.info("Main thread for Email Send shutdown :  " + Thread.currentThread().getId() + "   " + new Date());
				
				try {
					Thread.sleep(5000);
				} catch (Exception e) {
					log.info(e);
				}
			}

		} catch (Exception e) {
			log.info("Main Method for Exception !!!" + e);
		}
	}

}