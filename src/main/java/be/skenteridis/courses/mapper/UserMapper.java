package be.skenteridis.courses.mapper;

import be.skenteridis.courses.dto.LoginResponseDTO;
import be.skenteridis.courses.dto.RegisterRequestDTO;
import be.skenteridis.courses.model.User;

public class UserMapper {
    public User toUser(RegisterRequestDTO dto, String encodedPassword) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setPassword(encodedPassword);
        return user;
    }

    public LoginResponseDTO toDTO(String token, String username) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setName(username);
        dto.setToken(token);
        return dto;
    }
}
