package com.example.spring.data.model.dto.UserDto;

import com.example.spring.data.model.entity.User.User;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {

    private Integer id;
    @NotBlank(message = "الاسم المستخدم مطلوب")
    private String username;

    @Column(name = "first_name")
    @NotBlank(message = "الاسم الاول مطلوب")
    private String firstname;
    @NotBlank(message = "الاسم الاخير مطلوب")

    @Column(name = "last_name")
    private String lastname;

    @NotBlank(message = "كلمه المرور مطلوب")
    private String password;

    public static RegisterDto toDto(User entity) {
        return RegisterDto.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .firstname(entity.getFirstname())
                .lastname(entity.getLastname())
                .password(entity.getPassword())
                .build();
    }
}
