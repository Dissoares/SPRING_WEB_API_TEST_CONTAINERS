package integration.tests.spring.web.api;

import org.springframework.boot.SpringApplication;

public class TestWebApiTestContainersApplication {

	public static void main(String[] args) {
		SpringApplication.from(WebApiTestContainersApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
