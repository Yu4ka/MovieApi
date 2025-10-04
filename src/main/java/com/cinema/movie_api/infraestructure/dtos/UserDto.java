package com.cinema.movie_api.infraestructure.dtos;

import com.cinema.movie_api.core.enums.Role;

public record UserDto(Long id,
                      String name,
                      String email,
                      String password,
                      Role role) {
}
