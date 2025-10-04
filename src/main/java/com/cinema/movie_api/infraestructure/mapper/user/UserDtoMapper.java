package com.cinema.movie_api.infraestructure.mapper.user;

import com.cinema.movie_api.core.entities.User;
import com.cinema.movie_api.infraestructure.dtos.UserDto;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper {

    public User toDomain(UserDto userDto){
        return new User(
                userDto.id(),
                userDto.name(),
                userDto.email(),
                userDto.password(),
                userDto.role()
        );
    }

    public UserDto toDto(User user){
        return new UserDto(
                user.id(),
                user.name(),
                user.email(),
                user.password(),
                user.role()
        );
    }
}
