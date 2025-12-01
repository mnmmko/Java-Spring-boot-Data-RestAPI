package com.example.spring.data.model.dto.UserDto;

import com.example.spring.data.model.entity.User.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {

    public String username;
    public String password;

    public static LoginDto toDto(User entity) {
        return LoginDto.builder()
                .username(entity.getUsername())
                .password(entity.getPassword())
                .build();
    }
}
