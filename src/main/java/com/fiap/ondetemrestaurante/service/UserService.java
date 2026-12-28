package com.fiap.ondetemrestaurante.service;

import com.fiap.ondetemrestaurante.dto.ChangePasswordRequest;
import com.fiap.ondetemrestaurante.dto.CreateUserRequest;
import com.fiap.ondetemrestaurante.dto.UpdateUserRequest;
import com.fiap.ondetemrestaurante.dto.UserResponse;
import com.fiap.ondetemrestaurante.entity.User;
import com.fiap.ondetemrestaurante.exception.DuplicateResourceException;
import com.fiap.ondetemrestaurante.exception.InvalidPasswordException;
import com.fiap.ondetemrestaurante.exception.ResourceNotFoundException;
import com.fiap.ondetemrestaurante.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse create(CreateUserRequest request) {
        String email = normalizeEmail(request.email());
        validateUniqueness(email, request.login());

        User user = User.builder()
                .name(request.name())
                .email(email)
                .login(request.login())
                .password(passwordEncoder.encode(request.password()))
                .userType(request.userType())
                .address(request.address().toEntity())
                .build();

        return UserResponse.from(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return UserResponse.from(getUser(id));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByName(String name) {
        return userRepository.findByNameContainingIgnoreCaseOrderByName(name).stream()
                .map(UserResponse::from)
                .toList();
    }

    @Transactional
    public UserResponse update(Long id, UpdateUserRequest request) {
        User user = getUser(id);
        String email = normalizeEmail(request.email());
        validateUniquenessForUpdate(email, request.login(), id);

        user.updateProfile(
                request.name(),
                email,
                request.login(),
                request.userType(),
                request.address().toEntity()
        );

        return UserResponse.from(userRepository.saveAndFlush(user));
    }

    @Transactional
    public void delete(Long id) {
        userRepository.delete(getUser(id));
    }

    private void validateUniqueness(String email, String login) {
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("E-mail já cadastrado");
        }
        if (userRepository.existsByLogin(login)) {
            throw new DuplicateResourceException("Login já cadastrado");
        }
    }

    @Transactional
    public void changePassword(Long id, ChangePasswordRequest request) {
        User user = getUser(id);

        if (!passwordEncoder.matches(request.currentPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Senha atual incorreta");
        }

        user.changePassword(passwordEncoder.encode(request.newPassword()));
    }

    private String normalizeEmail(String email) {
        return email.toLowerCase(Locale.ROOT);
    }

    private User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: id " + id));
    }

    private void validateUniquenessForUpdate(String email, String login, Long id) {
        if (userRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException("E-mail já cadastrado");
        }
        if (userRepository.existsByLoginAndIdNot(login, id)) {
            throw new DuplicateResourceException("Login já cadastrado");
        }
    }
}
