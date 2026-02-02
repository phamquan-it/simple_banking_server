package dtos;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class LoginDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "Username is required")
    @Size(min = 2, max = 50, message = "Username must be 2-50 characters")
    private String username;

    @NotNull(message = "Password is required")
    @Size(min = 4, max = 100, message = "Password must be 4-100 characters")
    private String password;

    public LoginDto() {
    }

    public LoginDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginDto{" +
                "username='" + username + '\'' +
                ", password='[PROTECTED]'" +
                '}';
    }
}
