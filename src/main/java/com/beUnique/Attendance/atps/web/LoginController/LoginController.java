package com.beUnique.Attendance.atps.web.LoginController;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.groups.Default;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class LoginController {
	
	static final String PASSWORD = "tempPassword";
	static final String USERNAME = "username";
	
	/* ENDPOINTS */
	public static final String ENDPOINT_LOGIN_PAGE = "/login";
	public static final String ENDPOINT_LOGIN_PAGE_EXEC = "/login/exec";
	public static final String ENDPOINT_TIME_IN_PAGE = "/timeIn";
	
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
	
	@PostMapping(ENDPOINT_LOGIN_PAGE_EXEC)
	public String execLogin(@ModelAttribute @Validated({ LoginForm.ValidationActionInput.class, Default.class }) LoginForm form,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return VIEWPOINT_LOGIN_PAGE;
		}
		
		String password = form.getPassword();
		String userName = form.getUserName().trim();
		
		if(!StringUtils.equals((userName), USERNAME)) {
			return VIEWPOINT_LOGIN_PAGE;
		}
		
		if(!StringUtils.equals((password), PASSWORD)) {
			return VIEWPOINT_LOGIN_PAGE;
		}
		
		return "redirect:" + ENDPOINT_TIME_IN_PAGE;
		
	}

}
