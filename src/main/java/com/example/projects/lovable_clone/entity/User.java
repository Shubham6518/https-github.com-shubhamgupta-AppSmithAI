package com.example.projects.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults( level = AccessLevel.PRIVATE)
public class User {

    long id;

    String email, passwordHash, name, avatarUrl;

    Instant createdAt, updatedAt, deletedAt;


}
