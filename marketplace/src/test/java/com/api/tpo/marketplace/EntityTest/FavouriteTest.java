package com.api.tpo.marketplace.EntityTest;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Favourite;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;

class FavouriteTest {

    @Test
    void testConstructorsAndGettersSetters() {
        User user = new User();
        user.setUserId(1L);

        Publication pub = new Publication();
        pub.setPublicationId(2L);

        Favourite fav = new Favourite();
        fav.setFavouriteId(100L);
        fav.setUser(user);
        fav.setPublication(pub);

        assertEquals(100L, fav.getFavouriteId());
        assertEquals(user, fav.getUser());
        assertEquals(pub, fav.getPublication());
    }

    @Test
    void testAllArgsConstructor() {
        User user = new User();
        Publication pub = new Publication();

        Favourite fav = new Favourite(200L, user, pub);

        assertEquals(200L, fav.getFavouriteId());
    }
}

