package service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import domain.Role;
import domain.User;
import presistance.InMemoryUserRepository;
import presistance.UserRepository;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AuthServiceTest {

    @Test
    public void validCredentialsLoginSuccessfully() {

        UserRepository repository = new InMemoryUserRepository();

        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );

        repository.save(user);

        AuthService authService = new AuthService(repository);

        User result = authService.login("sara", "1234");

        assertEquals(user, result);
    }
    
    @Test
    public void wrongPasswordIsRejected() {

        UserRepository repository = new InMemoryUserRepository();

        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );
        repository.save(user);

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login("sara", "wrongPassword")
        );
    }
    
    @Test
    public void unknownUsernameIsRejected() {

        UserRepository repository = new InMemoryUserRepository();

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login("unknownUser", "1234")
        );
    }
    
    @Test
    public void emptyUsernameIsRejected() {

        UserRepository repository = new InMemoryUserRepository();

        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );

        repository.save(user);

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login("", "1234")
        );
    }
    
    @Test
    public void emptyPasswordIsRejected() {

        UserRepository repository = new InMemoryUserRepository();
        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );

        repository.save(user);

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login("sara", "")
        );
    }
    
    @Test
    public void nullUsernameIsRejected() {

        UserRepository repository = new InMemoryUserRepository();

        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );

        repository.save(user);

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login(null, "1234")
        );
    }
    
    @Test
    public void nullPasswordIsRejected() {

        UserRepository repository = new InMemoryUserRepository();

        User user = new User(
                1,
                "sara",
                "1234",
                Role.Customer,
                "sara@example.com"
        );
        repository.save(user);

        AuthService authService = new AuthService(repository);

        assertThrows(
            AuthenticationException.class,
            () -> authService.login("sara", null)
        );
    }
}