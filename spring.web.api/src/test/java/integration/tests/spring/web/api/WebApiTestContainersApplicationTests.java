package integration.tests.spring.web.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class WebApiTestContainersApplicationTests {

	@Test
	void contextLoads() {
	}

}
