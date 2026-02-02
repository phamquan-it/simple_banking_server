package solution.dto;

import java.io.Serializable;

public class UsersDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer userId;
    private String username;
    private String fullName;
    private String email;
    private Boolean enabled;

    public UsersDTO(Integer userId, String username, String fullName, String email, Boolean enabled) {
        this.userId = userId;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.enabled = enabled;
    }

    // Getters & Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }
}
