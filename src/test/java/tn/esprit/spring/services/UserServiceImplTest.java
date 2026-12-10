package tn.esprit.spring.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.Date;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.spring.entities.Role;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserServiceImpl userService;

	private User user;

	@BeforeEach
	void setUp() {
		user = new User(1L, "Aymen", "Jelassi", new Date(), Role.INGENIEUR);
	}

	@Test
	void retrieveAllUsersShouldReturnRepositoryContent() {
		when(userRepository.findAll()).thenReturn(Collections.singletonList(user));

		assertEquals(Collections.singletonList(user), userService.retrieveAllUsers());
	}

	@Test
	void addUserShouldReturnSavedUser() {
		when(userRepository.save(any(User.class))).thenReturn(user);

		assertSame(user, userService.addUser(new User()));
	}

	@Test
	void addUserShouldReturnNullWhenRepositoryFails() {
		when(userRepository.save(any(User.class))).thenThrow(new RuntimeException("boom"));

		assertNull(userService.addUser(new User()));
	}

	@Test
	void updateUserShouldReturnUpdatedUser() {
		when(userRepository.save(any(User.class))).thenReturn(user);

		assertSame(user, userService.updateUser(user));
	}

	@Test
	void updateUserShouldReturnNullWhenRepositoryFails() {
		when(userRepository.save(any(User.class))).thenThrow(new RuntimeException("boom"));

		assertNull(userService.updateUser(user));
	}

	@Test
	void deleteUserShouldDelegateToRepository() {
		userService.deleteUser("1");

		verify(userRepository).deleteById(1L);
	}

	@Test
	void deleteUserShouldIgnoreInvalidId() {
		userService.deleteUser("not-a-number");

		verifyNoInteractions(userRepository);
	}

	@Test
	void deleteUserShouldIgnoreRepositoryFailure() {
		doThrow(new RuntimeException("boom")).when(userRepository).deleteById(1L);

		userService.deleteUser("1");

		verify(userRepository).deleteById(1L);
	}

	@Test
	void retrieveUserShouldReturnUserWhenPresent() {
		when(userRepository.findById(1L)).thenReturn(Optional.of(user));

		assertSame(user, userService.retrieveUser("1"));
	}

	@Test
	void retrieveUserShouldReturnNullWhenAbsent() {
		when(userRepository.findById(1L)).thenReturn(Optional.empty());

		assertNull(userService.retrieveUser("1"));
	}

	@Test
	void retrieveUserShouldReturnNullOnInvalidId() {
		assertNull(userService.retrieveUser("not-a-number"));
	}
}
