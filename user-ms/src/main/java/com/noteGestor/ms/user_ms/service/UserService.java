package com.noteGestor.ms.user_ms.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.noteGestor.ms.user_ms.client.AuthClientMS;
import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import com.noteGestor.ms.user_ms.dto.DtoUser;
import com.noteGestor.ms.user_ms.entity.UserEntity;
import com.noteGestor.ms.user_ms.exception.customException.ExceptionNotUserFound;
import com.noteGestor.ms.user_ms.exception.customException.ExceptionUserUsernameAlreadyExist;
import com.noteGestor.ms.user_ms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AuthClientMS authClientMS;
    private final ObjectMapper mapper;

    public UserService(UserRepository userRepository,AuthClientMS authClientMS,ObjectMapper mapper){
        this.userRepository = userRepository;
        this.authClientMS = authClientMS;
        this.mapper = mapper;
    }

    public Set<Long> getNotes(String username){
        UserEntity user = userRepository.findByUsername(username).orElseThrow(ExceptionNotUserFound::new);
        return user.getNotesId();
    }

    public UserEntity createUser(String username){
        userRepository.findByUsername(username)
                .ifPresent(u -> {
                    throw new ExceptionUserUsernameAlreadyExist();
                });

        return userRepository.save(UserEntity.builder()
                        .username(username)
                .notesId(new HashSet<>())
                .createdAt(LocalDateTime.now()).build());
    }
}
