package com.diegobarrioh.akdemia.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString(exclude = {"password", "matchingPassword"})
public class UserDTO {

    /**
     * The first name.
     */
    @NotBlank
    @Size(max = 100)
    private String firstName;

    /**
     * The last name.
     */
    @NotBlank
    @Size(max = 100)
    private String lastName;

    /**
     *  The username
     */
    @Size(max = 100)
    private String username;

    /**
     * The password.
     */
    @NotBlank
    @Size(min = 8, max = 100)
    private String password;

    /**
     * The matching password.
     */
    @NotBlank
    @Size(min = 8, max = 100)
    private String matchingPassword;

    /**
     * The email.
     */
    @NotBlank
    @Email
    @Size(max = 200)
    private String email;

    /**
     * The role.
     */
    private Integer role;
}