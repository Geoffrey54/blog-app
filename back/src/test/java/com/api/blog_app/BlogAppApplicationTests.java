package com.api.blog_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Properties;

@SpringBootTest(properties = {"ADMIN_LOGIN=LOGIN", "ADMIN_PASSWORD=PASSWORD"})
class BlogAppApplicationTests {


	@Test
	void contextLoads(@Autowired Properties properties) {
	}

}
