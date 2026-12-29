package com.api.blog_app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {"ADMIN_LOGIN=LOGIN", "ADMIN_PASSWORD=PASSWORD"})
class BlogAppApplicationTests {


	@Test
	void contextLoads() {
	}

}
