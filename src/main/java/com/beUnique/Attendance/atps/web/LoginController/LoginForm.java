package com.beUnique.Attendance.atps.web.LoginController;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginForm {
	
	 public interface ValidationActionInput {}
	
	@NotBlank(message = "Username is required!")
	private String userName;
	
	@NotBlank(message = "Password is required!")
	private String password;

}
