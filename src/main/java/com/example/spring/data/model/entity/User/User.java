package com.example.spring.data.model.entity.User;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "users")
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "الاسم المستخدم مطلوب")
    private String username;


    @Column(name = "first_name")
    @NotBlank(message = "الاسم الاول مطلوب")
    private String firstname;
    @NotBlank(message = "الاسم الاخير مطلوب")
    @Column(name = "last_name")
    private String lastname;
    private String role;

    @NotBlank(message = "كلمه المرور مطلوب")
    private String password;
}
