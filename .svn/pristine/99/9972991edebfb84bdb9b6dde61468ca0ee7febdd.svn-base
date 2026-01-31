package com.credentek.fantailpm.config;

import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.credentek.fantailpm.service.ThreadConfigService;

@Configuration
@EnableAsync
public class AsyncConfig {

	private static final Logger LOGGER = LoggerFactory.getLogger(AsyncConfig.class);

	@Autowired
	private ThreadConfigService runtimeConfigService;

	@Bean(name = "threadPoolTaskExecutor")
	public Executor threadPoolTaskExecutor() {
		try {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        configureExecutor(executor);
	        executor.setThreadNamePrefix("EMAILALERT-Thread-");
	        executor.initialize();
	        return executor;
	    } catch (Exception e) {
	        LOGGER.error("Error creating threadPoolTaskExecutor bean", e);
	        throw new RuntimeException("Error creating threadPoolTaskExecutor bean", e);
	    }
	}

	private void configureExecutor(ThreadPoolTaskExecutor executor) {

		int corePoolSize = runtimeConfigService.getCorePoolSize();
		int maxPoolSize = runtimeConfigService.getMaxPoolSize();
		int queueCapacity = runtimeConfigService.getQueueCapacity();

		LOGGER.info("corePoolSize={}, maxPoolSize={}, queueCapacity={}", corePoolSize, maxPoolSize, queueCapacity);

		executor.setCorePoolSize(corePoolSize);
		executor.setMaxPoolSize(maxPoolSize);
		executor.setQueueCapacity(queueCapacity);

		LOGGER.info(
				"ThreadPoolTaskExecutor configured successfully with corePoolSize={}, maxPoolSize={}, queueCapacity={}",
				corePoolSize, maxPoolSize, queueCapacity);
	}

}
