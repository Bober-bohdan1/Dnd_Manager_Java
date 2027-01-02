package com.dnd.manager;

import com.dnd.manager.dto.PasswordChangeRequest;
import com.dnd.manager.dto.ProfileRequest;
import com.dnd.manager.dto.ProfileResponse;
import com.dnd.manager.mapper.ProfileMapper;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.ProfileRepository;
import com.dnd.manager.service.ProfileService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class ProfileServiceTest {

    @Mock
    private ProfileRepository repository;

    @Mock
    private ProfileMapper mapper;

    @Mock
    private PasswordEncoder encoder;

    @InjectMocks
    private ProfileService profileService;

    private User user;
    private ProfileResponse response;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("test_player");
        user.setName("Test Hero");
        user.setEmail("test@gmail.com");
        user.setDescription("My character");

        response = new ProfileResponse();
        response.setId(1L);
        response.setUsername("test_player");
        response.setEmail("test@gmail.com");
    }

    @Test
    void shouldViewProfile() {

        when(repository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(mapper.toResponse(user))
                .thenReturn(response);

        ProfileResponse result =
                profileService.view("test@gmail.com");

        assertNotNull(result);
        assertEquals("test_player", result.getUsername());
        assertEquals("test@gmail.com", result.getEmail());

        verify(repository).findByEmail("test@gmail.com");
        verify(mapper).toResponse(user);
    }

    @Test
    void shouldEditProfile() {

        ProfileRequest request = new ProfileRequest();
        request.setUsername("new_username");
        request.setDescription("New description");

        when(repository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(mapper.toResponse(user))
                .thenReturn(response);

        ProfileResponse result =
                profileService.edit("test@gmail.com", request);

        verify(mapper).updateUser(request, user);
        verify(mapper).toResponse(user);

        assertNotNull(result);
    }

    @Test
    void shouldChangePassword() {

        PasswordChangeRequest request =
                new PasswordChangeRequest();

        request.setPassword("NewPassword123");

        when(repository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(encoder.encode("NewPassword123"))
                .thenReturn("hashed_password");

        when(mapper.toResponse(user))
                .thenReturn(response);

        ProfileResponse result =
                profileService.changePassword(
                        "test@gmail.com", request
                );

        verify(encoder).encode("NewPassword123");
        verify(mapper).updatePassword("hashed_password", user);

        assertNotNull(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {

        when(repository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                UsernameNotFoundException.class,
                () -> profileService.view("unknown@gmail.com")
        );
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsEmpty() {

        PasswordChangeRequest request =
                new PasswordChangeRequest();

        request.setPassword("");

        when(repository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        assertThrows(
                IllegalArgumentException.class,
                () -> profileService.changePassword(
                        "test@gmail.com", request
                )
        );

        verify(encoder, never()).encode(anyString());
    }
}
