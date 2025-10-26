package com.users.fetch.users;

import com.users.fetch.users.entity.User;
import com.users.fetch.users.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
class FetchUsersApplicationTests {


	private final UserService userService = new UserService();

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAllUsers() {
		List<User> users = userService.getAllUsers();
		assertFalse(users.isEmpty());
	}
}
