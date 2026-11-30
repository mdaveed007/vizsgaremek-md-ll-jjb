package com.primenready.spring.dto.request;

import com.primenready.spring.validation.StrongPassword;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChangePasswordRequest {
    private String oldPassword;

    @NotBlank(message = "Az új jelszó megadása kötelező!")
    @StrongPassword(minLength = 8)
    private String newPassword;

    @NotBlank(message = "Az új jelszó megerősítése kötelező!")
    private String confirmPassword;
}