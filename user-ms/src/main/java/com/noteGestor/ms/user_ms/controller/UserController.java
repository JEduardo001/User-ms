package com.noteGestor.ms.user_ms.controller;

import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import com.noteGestor.ms.user_ms.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/getUserById/{idUser}")
    public ResponseEntity<DtoResponseApi<Object>> getUserById(@PathVariable Long idUser){
        System.out.println("wwwwwww");
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .status(HttpStatus.OK.value())
                .message("User obtained")
                .data(userService.getUserById(idUser)).build());

    }


    @GetMapping("/saludo")
    public ResponseEntity<String> saludo(){
        System.out.println("33333");
        return ResponseEntity.status(HttpStatus.OK).body("sdadasd");

    }
}
