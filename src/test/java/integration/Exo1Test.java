package integration;

import org.example.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class Exo1Test {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void testGetUserById_callsRepositoryWithCorrectId() {
        // Arrange
        long userId = 42L;
        User mockUser = new User(userId, "Merouane");
        when(userRepository.findUserById(userId)).thenReturn(mockUser);

        // Act
        User result = userService.getUserById(userId);

        // Assert
        assertNotNull(result);
        assertEquals(userId, result.getId());
        assertEquals("Merouane", result.getName());

        // Vérifie que findUserById a été appelé avec le bon argument
        verify(userRepository, times(1)).findUserById(userId);
    }

    @Test
    void testGetUserById_userNotFound_returnsNull() {
        long userId = 99L;
        when(userRepository.findUserById(userId)).thenReturn(null);

        User result = userService.getUserById(userId);

        assertNull(result);
        verify(userRepository).findUserById(userId);
    }
}