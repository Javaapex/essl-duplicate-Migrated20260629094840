package com.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import java.time.Period;

public class UserTest {

    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetAge NullDob() {
        user.setDob(null);
        assertNull(user.getAge());
    }

    @Test
    public void testGetAge ValidDob() {
        user.setDob(LocalDate.of(1990, 1, 1));
        int age = Period.between(user.getDob(), LocalDate.now()).getYears();
        assertEquals(age, user.getAge());
    }

    @Test
    public void testGetAge EdgeCaseDob() {
        user.setDob(LocalDate.now());
        assertEquals(0, user.getAge());
    }

    @Test
    public void testSetGetId() {
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    public void testSetGetFirstname() {
        String firstname = "John";
        user.setFirstname(firstname);
        assertEquals(firstname, user.getFirstname());
    }

    @Test
    public void testSetGetLastname() {
        String lastname = "Doe";
        user.setLastname(lastname);
        assertEquals(lastname, user.getLastname());
    }

    @Test
    public void testSetGetEmail() {
        String email = "johndoe@example.com";
        user.setEmail(email);
        assertEquals(email, user.getEmail());
    }

    @Test
    public void testSetGetPassword() {
        String password = "password123";
        user.setPassword(password);
        assertEquals(password, user.getPassword());
    }

    @Test
    public void testSetGetPhone() {
        String phone = "1234567890";
        user.setPhone(phone);
        assertEquals(phone, user.getPhone());
    }

    @Test
    public void testSetGetAddress() {
        String address = "123 Main St";
        user.setAddress(address);
        assertEquals(address, user.getAddress());
    }

    @Test
    public void testEqualsAndHashCode() {
        User user1 = new User();
        user1.setId(1L);
        user1.setFirstname("John");
        user1.setLastname("Doe");
        user1.setEmail("johndoe@example.com");
        User user2 = new User();
        user2.setId(1L);
        user2.setFirstname("John");
        user2.setLastname("Doe");
        user2.setEmail("johndoe@example.com");
        assertEquals(user1, user2);
    }

    @Test
    public void testToString() {
        User user1 = new User();
        user1.setId(1L);
        user1.setFirstname("John");
        user1.setLastname("Doe");
        user1.setEmail("johndoe@example.com");
        String toString = user1.toString();
        assert toString.contains("id=1");
        assert toString.contains("firstname=John");
        assert toString.contains("lastname=Doe");
        assert toString.contains("email=johndoe@example.com");
    }
}