package com.beUnique.Attendance.atps.web.RegisterController;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterForm {
	
	@NotBlank(message = "Name is required,!")
	private String fullName;
	
	@Email
	private String email;
	
	private String userName;

	@NotBlank(message = "Password is required!")
	@Size(min = 10, message = "Password must be at least 10 characters long")
	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{10,}$",
    message = "Password must be at least 10 characters long and include an uppercase letter, a lowercase letter, a number, and a special character.")
	private String password;
	
}
