package com.api.blog_app;

import com.api.blog_app.configuration.PropertySourceResolver;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Properties;

@SpringBootTest
class BlogAppApplicationTests {

	@Autowired
    private PropertySourceResolver propertySourceResolver;

	@Test
	void contextLoads() {
		String login = propertySourceResolver.getAdminLogin();
		String password = propertySourceResolver.getAdminPassword();
	}

}
