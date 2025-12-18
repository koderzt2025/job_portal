package com.jobportal.jobPortalBE;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//@EnableElasticsearchRepositories(basePackages = "com.jobportal.jobPortalBE.repository")
//@EnableJpaRepositories(basePackages = "com.jobportal.jobPortalBE.repository")
@SpringBootApplication
public class JobPortalBeApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobPortalBeApplication.class, args);
	}
}
