package tn.esprit.spring.control;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tn.esprit.spring.dto.UserDto;
import tn.esprit.spring.entities.Role;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.services.IUserService;

class UserRestControlTest {

	private IUserService userService;
	private UserRestControl controller;
	private User user;

	@BeforeEach
	void setUp() {
		userService = mock(IUserService.class);
		controller = new UserRestControl();
		controller.userService = userService;
		user = new User(1L, "Aymen", "Jelassi", new Date(), Role.INGENIEUR);
	}

	@Test
	void retrieveAllUsersShouldDelegateToService() {
		when(userService.retrieveAllUsers()).thenReturn(Collections.singletonList(user));

		List<User> result = controller.retrieveAllUsers();

		assertEquals(1, result.size());
		verify(userService).retrieveAllUsers();
	}

	@Test
	void retrieveUserShouldDelegateToService() {
		when(userService.retrieveUser("1")).thenReturn(user);

		assertEquals(user, controller.retrieveUser("1"));
	}

	@Test
	void addUserShouldConvertDtoAndDelegateToService() {
		when(userService.addUser(any(User.class))).thenReturn(user);
		UserDto dto = new UserDto();
		dto.setId(1L);
		dto.setFirstName("Aymen");
		dto.setLastName("Jelassi");
		dto.setDateNaissance(new Date());
		dto.setRole(Role.INGENIEUR);

		assertEquals(user, controller.addUser(dto));
	}

	@Test
	void updateUserShouldConvertDtoAndDelegateToService() {
		when(userService.updateUser(any(User.class))).thenReturn(user);
		UserDto dto = new UserDto();
		dto.setId(1L);
		dto.setLastName("Jelassi");

		assertEquals(user, controller.updateUser(dto));
	}

	@Test
	void removeUserShouldDelegateToService() {
		controller.removeUser("1");

		verify(userService).deleteUser("1");
	}
}
