package com.api.blog_app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {"ADMIN_LOGIN=LOGIN", "ADMIN_PASSWORD=PASSWORD", "JWT_SECRET=1234567890123456789012123456789123"})
class BlogAppApplicationTests {


	@Test
	void contextLoads() {
	}

}
