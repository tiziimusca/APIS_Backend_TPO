package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Role;
import com.api.tpo.marketplace.entity.User;

import java.time.LocalDate;
import java.util.List;

class UserTest {

    @Test
    void testBuilderAndGetters() {
        LocalDate birth = LocalDate.of(1990, 7, 15);

        User user = User.builder()
                .userId(1L)
                .name("Leonardo")
                .surname("da Vinci")
                .prophilePhoto("url-foto")
                .email("LeonardoDaVinci@gmail.com")
                .password("secreto")
                .birthDate(birth)
                .role(Role.CRITIC)
                .verification(true)
                .build();

        assertEquals(1L, user.getUserId());
        assertEquals("Leonardo", user.getName());
        assertEquals("da Vinci", user.getSurname());
        assertEquals("LeonardoDaVinci@gmail.com", user.getEmail());
        assertEquals(Role.CRITIC, user.getRole());
        assertTrue(user.getVerification());
    }

    @Test
    void testUserDetailsMethods() {
        User user = new User();
        user.setEmail("salvador@arte.com");
        user.setPassword("clave123");
        user.setRole(Role.ADMIN);

        assertEquals("salvador@arte.com", user.getUsername());
        assertEquals("clave123", user.getPassword());
        assertEquals(List.of("ADMIN"),
                user.getAuthorities().stream().map(Object::toString).toList());

        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
        assertTrue(user.isEnabled());
    }
}

