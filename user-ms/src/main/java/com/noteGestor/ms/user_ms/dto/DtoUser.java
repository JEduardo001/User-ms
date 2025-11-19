package com.noteGestor.ms.user_ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DtoUser {
    private Long id;
    private String username;
    private String password;
    private String email;
    private LocalDateTime createdAt;
    private Set<DtoRole> roles;
    private Set<Long> notesId;

}
