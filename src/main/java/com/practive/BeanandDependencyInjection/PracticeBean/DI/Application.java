package com.practive.BeanandDependencyInjection.PracticeBean.DI;

import com.practive.BeanandDependencyInjection.PracticeBean.DI.runner.SmartHub;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	final SmartHub smartHub;

	public Application(SmartHub smartHub) {
		this.smartHub = smartHub;
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		smartHub.activateWelcomeScene();
	}
}
