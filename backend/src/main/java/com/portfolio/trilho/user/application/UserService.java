package com.portfolio.trilho.user.application;

import com.portfolio.trilho.user.domain.User;
import com.portfolio.trilho.user.application.dto.UserDTO;
import com.portfolio.trilho.user.api.dto.UserCreate;
import com.portfolio.trilho.user.domain.exception.EmailAlreadyInUseException;
import com.portfolio.trilho.user.infrastructure.persistence.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private UserDTO toDTO(User domainObject) {
        return new UserDTO(
                domainObject.getName(),
                domainObject.getEmail(),
                domainObject.getCreatedAt(),
                domainObject.getCreatedBy(),
                domainObject.getUpdatedAt(),
                domainObject.getUpdatedBy()
        );
    }

    public UserDTO createUser(UserCreate userCreate) {
        if(userRepository.findByEmail(userCreate.email()).isPresent()){
            throw new EmailAlreadyInUseException("This email is already associated with an existing account.");
        }
        User newDomainUser = new User();
        newDomainUser.setCreatedBy(userCreate.email());
        newDomainUser.setCreatedAt(Instant.now());
        newDomainUser.setUpdatedBy(userCreate.email());
        newDomainUser.setUpdatedAt(Instant.now());
        newDomainUser.setName(userCreate.name());
        newDomainUser.setEmail(userCreate.email());
        newDomainUser.setPassword(
                passwordEncoder.encode(userCreate.password())
        );
        userRepository.save(newDomainUser);

        return toDTO(newDomainUser);
    }
}
