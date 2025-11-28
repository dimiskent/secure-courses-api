package be.skenteridis.courses.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterRequestDTO {
    @NotBlank(message = "Name can't be blank!")
    private String name;

    @NotBlank(message = "Email can't be blank!")
    @Email(message = "The email is invalid!")
    private String email;

    @NotBlank(message = "Password can't be blank!")
    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
