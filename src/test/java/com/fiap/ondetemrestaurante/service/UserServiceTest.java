package com.fiap.ondetemrestaurante.service;

import com.fiap.ondetemrestaurante.dto.AddressDTO;
import com.fiap.ondetemrestaurante.dto.ChangePasswordRequest;
import com.fiap.ondetemrestaurante.dto.CreateUserRequest;
import com.fiap.ondetemrestaurante.dto.UpdateUserRequest;
import com.fiap.ondetemrestaurante.dto.UserResponse;
import com.fiap.ondetemrestaurante.entity.Address;
import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.entity.UserType;
import com.fiap.ondetemrestaurante.exception.DuplicateResourceException;
import com.fiap.ondetemrestaurante.exception.InvalidPasswordException;
import com.fiap.ondetemrestaurante.exception.ResourceNotFoundException;
import com.fiap.ondetemrestaurante.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUserWithHashedPasswordAndLowercaseEmail() {
        // arrange
        when(passwordEncoder.encode("senha1234")).thenReturn("hash");
        when(userRepository.save(any(User.class))).thenAnswer(call -> call.getArgument(0));

        // act
        userService.create(createRequest());

        // assert
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        assertThat(captor.getValue().getPassword()).isEqualTo("hash");
        assertThat(captor.getValue().getEmail()).isEqualTo("ana@email.com");
    }

    @Test
    void shouldNotCreateUserWhenEmailExists() {
        when(userRepository.existsByEmail("ana@email.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(createRequest()))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessage("E-mail já cadastrado");

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldNotCreateUserWhenLoginExists() {
        when(userRepository.existsByLogin("ana.silva")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(createRequest()))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessage("Login já cadastrado");

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldFindUserById() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user()));

        UserResponse response = userService.findById(1L);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Ana Silva");
    }

    @Test
    void shouldThrowWhenUserIsNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.findById(1L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void shouldFindUsersByName() {
        when(userRepository.findByNameContainingIgnoreCaseOrderByName("ana"))
                .thenReturn(List.of(user()));

        List<UserResponse> response = userService.findByName("ana");

        assertThat(response).hasSize(1);
        assertThat(response.getFirst().name()).isEqualTo("Ana Silva");
    }

    @Test
    void shouldUpdateUserWithoutChangingPassword() {
        User user = user();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.saveAndFlush(user)).thenReturn(user);

        UserResponse response = userService.update(1L, updateRequest());

        assertThat(response.name()).isEqualTo("Ana Souza");
        assertThat(user.getPassword()).isEqualTo("hash");
    }

    @Test
    void shouldNotUpdateUserWhenEmailBelongsToAnother() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user()));
        when(userRepository.existsByEmailAndIdNot("souza@email.com", 1L)).thenReturn(true);

        assertThatThrownBy(() -> userService.update(1L, updateRequest()))
                .isInstanceOf(DuplicateResourceException.class);

        verify(userRepository, never()).saveAndFlush(any(User.class));
    }

    @Test
    void shouldDeleteUser() {
        User user = user();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        userService.delete(1L);

        verify(userRepository).delete(user);
    }

    @Test
    void shouldChangePassword() {
        User user = user();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("senha1234", "hash")).thenReturn(true);
        when(passwordEncoder.encode("novaSenha123")).thenReturn("novoHash");

        userService.changePassword(1L, new ChangePasswordRequest("senha1234", "novaSenha123"));

        assertThat(user.getPassword()).isEqualTo("novoHash");
    }

    @Test
    void shouldNotChangePasswordWhenCurrentIsWrong() {
        User user = user();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("errada", "hash")).thenReturn(false);

        assertThatThrownBy(() -> userService.changePassword(1L,
                new ChangePasswordRequest("errada", "novaSenha123")))
                .isInstanceOf(InvalidPasswordException.class);

        assertThat(user.getPassword()).isEqualTo("hash");
    }

    private User user() {
        return User.builder()
                .id(1L)
                .name("Ana Silva")
                .email("ana@email.com")
                .login("ana.silva")
                .password("hash")
                .userType(UserType.CUSTOMER)
                .address(new Address("Rua das Flores", "100", "Campinas", "Sao Paulo"))
                .build();
    }

    private CreateUserRequest createRequest() {
        return new CreateUserRequest("Ana Silva", "Ana@Email.com", "ana.silva",
                "senha1234", UserType.CUSTOMER, addressDto());
    }

    private UpdateUserRequest updateRequest() {
        return new UpdateUserRequest("Ana Souza", "souza@email.com", "ana.souza",
                UserType.CUSTOMER, addressDto());
    }

    private AddressDTO addressDto() {
        return new AddressDTO("Rua das Flores", "100", "Campinas", "Sao Paulo");
    }
}