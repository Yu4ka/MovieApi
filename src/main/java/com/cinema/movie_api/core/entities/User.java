package com.cinema.movie_api.core.entities;

import com.cinema.movie_api.core.enums.Role;

public record User(
         Long id,
         String name,
         String email,
         String password,
         Role role
){
}
