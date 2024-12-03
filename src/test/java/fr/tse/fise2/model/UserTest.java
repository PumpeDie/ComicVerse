package fr.tse.fise2.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

class UserTest {

    @Test
    void testConstructorNouvelUtilisateur() {
        String username = "testuser";
        String password = "password123";
        
        User user = new User(username, password);
        
        assertNull(user.getId());
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertNotNull(user.getCreatedAt());
    }

    @Test
    void testConstructorUtilisateurExistant() {
        Integer id = 1;
        String username = "testuser";
        String password = "password123";
        LocalDateTime createdAt = LocalDateTime.now();
        
        User user = new User(id, username, password, createdAt);
        
        assertEquals(id, user.getId());
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertEquals(createdAt, user.getCreatedAt());
    }

    @Test
    void testIsValidAvecDonneesValides() {
        User user = new User("testuser", "password123");
        assertTrue(user.isValid());
    }

    @Test
    void testIsValidAvecUsernameNull() {
        User user = new User(null, "password123");
        assertFalse(user.isValid());
    }

    @Test
    void testIsValidAvecUsernameTropCourt() {
        User user = new User("ab", "password123");
        assertFalse(user.isValid());
    }

    @Test
    void testIsValidAvecPasswordNull() {
        User user = new User("testuser", null);
        assertFalse(user.isValid());
    }

    @Test
    void testIsValidAvecPasswordTropCourt() {
        User user = new User("testuser", "1234567");
        assertFalse(user.isValid());
    }

    @Test
    void testEquals() {
        User user1 = new User("testuser", "password123");
        User user2 = new User("testuser", "differentpassword");
        User user3 = new User("differentuser", "password123");
        
        assertEquals(user1, user2); // Même username
        assertNotEquals(user1, user3); // Username différent
        assertNotEquals(user1, null);
        assertNotEquals(user1, "testuser");
    }

    @Test
    void testHashCode() {
        User user1 = new User("testuser", "password123");
        User user2 = new User("testuser", "differentpassword");
        
        assertEquals(user1.hashCode(), user2.hashCode());
    }
}