package uz.pdp.forLesson.for4_10;

import java.time.LocalDateTime;

public class Authorization {
    private String email;
    private String password;
    private LocalDateTime localDateTime;

    public Authorization(String email, String password) {
        this.email = email;
        this.password = password;
        this.localDateTime = LocalDateTime.now();
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }
}

