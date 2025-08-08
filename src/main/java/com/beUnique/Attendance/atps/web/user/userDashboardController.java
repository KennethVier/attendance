package com.beUnique.Attendance.atps.web.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class userDashboardController {
	
	
	public static final String ENDPOINT_USER_DASHBOARD_START = "/user";
	public static final String ENDPOINT_USER_DASHBOARD_OPEN = "/user/dashboard";
	
	public static final String VIEWPOINT_USER_DASHBOARD_OPEN = "user/user-dashboard";
	
	
	@GetMapping(ENDPOINT_USER_DASHBOARD_START)
	public String start() {
		return "redirect:" + ENDPOINT_USER_DASHBOARD_OPEN;
	}

	@GetMapping(ENDPOINT_USER_DASHBOARD_OPEN)
	public String openUserDashboard() {
		return VIEWPOINT_USER_DASHBOARD_OPEN;
	}
}
