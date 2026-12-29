package io.github.lucaspaulamonti.restaurantmanagement.service;

import io.github.lucaspaulamonti.restaurantmanagement.dto.ChangePasswordRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UpdateUserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserRequestDTO;
import io.github.lucaspaulamonti.restaurantmanagement.dto.UserResponseDTO;
import io.github.lucaspaulamonti.restaurantmanagement.exception.EmailAlreadyExistsException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.InvalidCurrentPasswordException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.SamePasswordException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.UserNotFoundException;
import io.github.lucaspaulamonti.restaurantmanagement.exception.UsernameAlreadyExistsException;
import io.github.lucaspaulamonti.restaurantmanagement.mapper.UserMapper;
import io.github.lucaspaulamonti.restaurantmanagement.entity.UserEntity;
import io.github.lucaspaulamonti.restaurantmanagement.repository.UserRepository;
import io.github.lucaspaulamonti.restaurantmanagement.validator.PasswordValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final PasswordEncoder encoder;
    private final PasswordValidator validator;

    public UserResponseDTO saveUser(UserRequestDTO dto){
        validator.validate(dto.getPassword(), dto.getUsername(), dto.getEmail());

        UserEntity user = mapper.forUserEntity(dto);
        user.setEmail(dto.getEmail().toLowerCase(Locale.ROOT));
        user.setPassword(encoder.encode(dto.getPassword()));
        user.getAddress().setUser(user);

        try {
            return mapper.forResponseDTO(repository.save(user));
        } catch (DataIntegrityViolationException e) {
            if (repository.existsByEmail(user.getEmail())) {
                throw new EmailAlreadyExistsException(user.getEmail());
            }
            if (repository.existsByUsername(dto.getUsername())) {
                throw new UsernameAlreadyExistsException(dto.getUsername());
            }
            throw e;
        }
    }

    public UserResponseDTO findUserById(Long id){
        return mapper.forResponseDTO(
                repository.findById(id)
                        .orElseThrow(() -> new UserNotFoundException(id))
        );
    }

    public List<UserResponseDTO> findUsers(String username, String email, String name){
        UserEntity filter = new UserEntity();
        filter.setUsername(username);
        filter.setEmail(email == null ? null : email.toLowerCase(Locale.ROOT));
        filter.setName(name);

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withMatcher("name", match -> match.contains().ignoreCase());

        return mapper.forListUserResponseDTO(
                repository.findAll(Example.of(filter, matcher))
        );
    }

    public UserResponseDTO updateUser(Long id, UpdateUserRequestDTO dto){
        UserEntity user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        mapper.updateUserEntity(dto, user);
        user.setEmail(dto.getEmail().toLowerCase(Locale.ROOT));
        user.setUpdatedAt(Instant.now());
        user.getAddress().setUser(user);

        try {
            return mapper.forResponseDTO(repository.save(user));
        } catch (DataIntegrityViolationException e) {
            if (repository.existsByEmailAndIdNot(user.getEmail(), id)) {
                throw new EmailAlreadyExistsException(user.getEmail());
            }
            if (repository.existsByUsernameAndIdNot(dto.getUsername(), id)) {
                throw new UsernameAlreadyExistsException(dto.getUsername());
            }
            throw e;
        }
    }

    @Transactional
    public void deleteUserById(Long id){
        UserEntity user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        repository.delete(user);
    }

    private void verifyCurrentPassword(String currentPassword, String encodedPassword){
        if (currentPassword == null || !encoder.matches(currentPassword, encodedPassword)) {
            throw new InvalidCurrentPasswordException();
        }
    }

    private void verifyNewPasswordIsDifferent(String newPassword, String encodedPassword){
        if (encoder.matches(newPassword, encodedPassword)) {
            throw new SamePasswordException();
        }
    }

    @Transactional
    public void changePassword(Long id, ChangePasswordRequestDTO dto){
        UserEntity user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        verifyCurrentPassword(dto.getCurrentPassword(), user.getPassword());
        validator.validate(dto.getNewPassword(), user.getUsername(), user.getEmail());
        verifyNewPasswordIsDifferent(dto.getNewPassword(), user.getPassword());

        user.setPassword(encoder.encode(dto.getNewPassword()));
    }
}
