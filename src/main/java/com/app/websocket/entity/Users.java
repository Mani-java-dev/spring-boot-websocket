package com.app.websocket.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "users")
@Data
public class Users {

    @Setter
    @Getter
    @Id
    @GeneratedValue
    private Integer id;

    @NotNull
    @NotBlank
    @Size(min=3, max=20)
    private String name;

    @NotBlank
    @NotNull
    @Size
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$",
            message = "Password must be at least 8 characters and one special char and one digit")
    private String password;


    @Transient// don't save this on database
    @JsonIgnore// don't send response to client. only for write value (particular field)
    private String confirmPassword;


    @NotBlank
    @NotNull
    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Email
    @NotBlank
    private String gmail;

    private String ActiveStatus;

    @AssertTrue(message = "Passwords do not match") //custom query
    private boolean isPasswordMatching() {

        if(password.length()>20)
        {
            return true;
        }
        return password.equals(confirmPassword);
    }



}