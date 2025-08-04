package com.beUnique.Attendance.atps.web.LoginController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class LoginController {
	
	/* ENDPOINTS */
	public static final String ENDPOINT_LOGIN_PAGE = "/login";
	public static final String ENDPOINT_LOGIN_PAGE_EXEC = "/login/exec";
	
	/* VIEWPOINTS */
	private static final String VIEWPOINT_LOGIN_PAGE = "login/login";
	
	/* FORMS AND MODELS */
	private static final String FORM_LOGIN = "login_form";
	
	@ModelAttribute(FORM_LOGIN)
	public LoginForm setUpLoginForm() {
		return new LoginForm();
	}
	
	
	@GetMapping(ENDPOINT_LOGIN_PAGE)
	public String openLoginPage() {
		return VIEWPOINT_LOGIN_PAGE;
	}
//	
//	@PostMapping(ENDPOINT_LOGIN_PAGE_EXEC)
//	public String execLogin() {
//		
//	}

}
