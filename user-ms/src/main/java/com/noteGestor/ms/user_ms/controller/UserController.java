package com.noteGestor.ms.user_ms.controller;

import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import com.noteGestor.ms.user_ms.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/getUserNotes/{username}")
    public ResponseEntity<DtoResponseApi<Object>> getUserNotes(@PathVariable String username){
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .status(HttpStatus.OK.value())
                .message("User obtained")
                .data(userService.getNotes(username)).build());

    }

    @PostMapping("/createUser/{username}")
    public ResponseEntity<DtoResponseApi<Object>> createUser(@PathVariable String username){
        return ResponseEntity.status(HttpStatus.CREATED).body(DtoResponseApi.builder()
                .status(HttpStatus.CREATED.value())
                .message("User created")
                        .data(userService.createUser(username))
                .build());
    }


    @GetMapping("/saludo")
    public ResponseEntity<String> saludo(){
        return ResponseEntity.status(HttpStatus.OK).body("Hola des del ms user");
    }
}
