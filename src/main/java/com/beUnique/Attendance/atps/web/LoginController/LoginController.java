package com.beUnique.Attendance.atps.web.LoginController;

import java.lang.ProcessBuilder.Redirect;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.groups.Default;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class LoginController {
	
	static final String PASSWORD = "password";
	static final String USERNAME = "username";
	
	/* ENDPOINTS */
	public static final String ENDPOINT_LOGIN_PAGE = "/login";
	public static final String ENDPOINT_LOGIN_PAGE_EXEC = "/login/exec";
	public static final String ENDPOINT_TIME_IN_PAGE = "/attendance";
	
	/* VIEWPOINTS */
	private static final String VIEWPOINT_LOGIN_PAGE = "login/login";
	
	/* FORMS AND MODELS */
	private static final String FORM_LOGIN = "login_form";
	
	@ModelAttribute(FORM_LOGIN)
	public LoginForm setUpLoginForm() {
		return new LoginForm();
	}
	
	
	@GetMapping(ENDPOINT_LOGIN_PAGE)
	public String openLoginPage(RedirectAttributes redirectAttributes, Model model) {

		Map<String, ?> flashAttributes = redirectAttributes.getFlashAttributes();

		if(flashAttributes != null) {
			if(redirectAttributes.getFlashAttributes().containsKey(FORM_LOGIN)) {
				model.addAttribute(FORM_LOGIN, redirectAttributes.getFlashAttributes().get(FORM_LOGIN));
			}
			if(redirectAttributes.getFlashAttributes().containsKey("org.springframework.validation.BindingResult." + FORM_LOGIN)) {
				model.addAttribute("org.springframework.validation.BindingResult." + FORM_LOGIN, 
						redirectAttributes.getFlashAttributes().get("org.springframework.validation.BindingResult." + FORM_LOGIN));
			}
			return VIEWPOINT_LOGIN_PAGE;
		}

		return VIEWPOINT_LOGIN_PAGE;
	}
	
	@PostMapping(ENDPOINT_LOGIN_PAGE_EXEC)
	public String execLogin(@ModelAttribute @Validated({ LoginForm.ValidationActionInput.class, Default.class }) LoginForm form,
			BindingResult result, RedirectAttributes redirectAttributes) {
		
		if(result.hasErrors()) {
			return handleValidationError(result, form, redirectAttributes, "redirect:" + ENDPOINT_LOGIN_PAGE);
		}
		
		String password = form.getPassword();
		String userName = form.getUserName().trim();
		
		if(!StringUtils.equals((userName), USERNAME)) {
			 result.rejectValue("userName", "error.userName", "Invalid username!");
			return handleValidationError(result, form, redirectAttributes, "redirect:" + ENDPOINT_LOGIN_PAGE);
		}
		
		if(!StringUtils.equals((password), PASSWORD)) {
			result.rejectValue("password", "error.password", "Invalid password!");
			return handleValidationError(result, form, redirectAttributes, "redirect:" + ENDPOINT_LOGIN_PAGE);
		}
		
		return "redirect:" + ENDPOINT_TIME_IN_PAGE;
		
	}


	private String handleValidationError(BindingResult result, LoginForm form, RedirectAttributes redirectAttributes, String redirectUrl) {
		redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult." + FORM_LOGIN, result);
		redirectAttributes.addFlashAttribute(FORM_LOGIN, form);
		return redirectUrl;
	}

}
