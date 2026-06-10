package com.SpringSecurity.SpringSecurity.Userservice;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

@Document(collection = "Admin")
@Component
@Data
public class UserEntity {
    @Id
    String username;
    String password;
    private Role role;
}
