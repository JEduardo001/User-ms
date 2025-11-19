package com.noteGestor.ms.user_ms.repository;

import com.noteGestor.ms.user_ms.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
}
