package com.ksy.management.config_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.bus.BusProperties;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.cloud.bus.event.RefreshRemoteApplicationEvent;

@SpringBootApplication
@EnableConfigServer
@RestController
public class ConfigServerApplication implements ApplicationEventPublisherAware {

	@Autowired
	private BusProperties busProperties;

	private ApplicationEventPublisher publisher;

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerApplication.class, args);
	}

	@Override
	public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
		this.publisher = applicationEventPublisher;
	}

	@PostMapping("/webhook")
	public String webhook(@RequestBody String payload,
			@RequestHeader("X-GitHub-Event") String event,
			@RequestHeader(value = "X-Hub-Signature-256", required = false) String signature) {

		if ("push".equals(event)) {
			// 설정 변경 시 모든 서비스에 자동으로 반영
			RefreshRemoteApplicationEvent refreshEvent = new RefreshRemoteApplicationEvent(
					this, busProperties.getId(), "**");
			publisher.publishEvent(refreshEvent);

			return "Configuration refreshed successfully";
		}

		return "Event ignored: " + event;
	}
}