package com.noteGestor.ms.user_ms.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.noteGestor.ms.user_ms.client.AuthClientMS;
import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import com.noteGestor.ms.user_ms.dto.DtoUser;
import com.noteGestor.ms.user_ms.entity.UserEntity;
import com.noteGestor.ms.user_ms.exception.customException.ExceptionNotUserFound;
import com.noteGestor.ms.user_ms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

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

    public DtoUser getUserById(Long idUser){
        //llamar a l otro ms para obtener los demas datos del usuario.
        DtoResponseApi response = authClientMS.getUser(idUser);
        return mapper.convertValue(response.getData(), DtoUser.class);

        //cargar sus notas llamando al otro ms de notas

        //UserEntity user = userRepository.findById(idUser).orElseThrow(ExceptionNotUserFound::new);

    }
}
