package tn.esprit.spring.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Date;

import org.junit.jupiter.api.Test;

import tn.esprit.spring.entities.Role;
import tn.esprit.spring.entities.User;

class UserDtoTest {

	@Test
	void shouldExposeProperties() {
		Date date = new Date();
		UserDto dto = new UserDto();
		dto.setId(5L);
		dto.setFirstName("Aymen");
		dto.setLastName("Jelassi");
		dto.setDateNaissance(date);
		dto.setRole(Role.INGENIEUR);

		assertEquals(5L, dto.getId());
		assertEquals("Aymen", dto.getFirstName());
		assertEquals("Jelassi", dto.getLastName());
		assertEquals(date, dto.getDateNaissance());
		assertEquals(Role.INGENIEUR, dto.getRole());
	}

	@Test
	void shouldConvertToEntity() {
		Date date = new Date();
		UserDto dto = new UserDto();
		dto.setId(5L);
		dto.setFirstName("Aymen");
		dto.setLastName("Jelassi");
		dto.setDateNaissance(date);
		dto.setRole(Role.ADMINISTRATEUR);

		User user = dto.toEntity();

		assertEquals(5L, user.getId());
		assertEquals("Jelassi", user.getLastName());
		assertEquals(date, user.getDateNaissance());
		assertEquals(Role.ADMINISTRATEUR, user.getRole());
	}
}
