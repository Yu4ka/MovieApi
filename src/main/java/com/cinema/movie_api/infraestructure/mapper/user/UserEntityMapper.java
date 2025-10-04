package com.cinema.movie_api.infraestructure.mapper.user;

import com.cinema.movie_api.core.entities.User;
import com.cinema.movie_api.infraestructure.persistence.Entities.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserEntityMapper {

    public UserEntity toEntity(User user){
        return new UserEntity(
                user.id(),
                user.name(),
                user.email(),
                user.password(),
                user.role()
        );
    };

    public User toDomain(UserEntity userEntity){
        return new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.getRole()
        );
    }
}
