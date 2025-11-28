package be.skenteridis.courses.dto;

public class LoginResponseDTO {
    private final boolean success = true;
    private final String message = "Logged in successfully!";
    private String token;
    private String name;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
