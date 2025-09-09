package com.api.tpo.marketplace.EntityTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Role;

class RoleTest {

    @Test
    void testEnumValues() {
        assertEquals(Role.USER, Role.valueOf("USER"));
        assertEquals(Role.ADMIN, Role.valueOf("ADMIN"));
        assertEquals(Role.CRITIC, Role.valueOf("CRITIC"));

        Role[] roles = Role.values();
        assertEquals(3, roles.length);
    }
}

