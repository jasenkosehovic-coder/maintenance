package com.itteam.camo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class camoMaintenanceTests {

	@MockBean
	private BuildProperties buildProperties;
	@Test
	void contextLoads() {
	}

}
