package com.beUnique.Attendance.atps.web.attendance;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class AttendanceController {

    /* ENDPOINTS */
	public static final String ENDPOINT_ATTENDANCE_PAGE = "/attendance";

    /* VIEWPOINTS */
	private static final String VIEWPOINT_ATTENDANCE_PAGE = "attendance/attendance";

    @GetMapping(ENDPOINT_ATTENDANCE_PAGE)
    public String openAttendancePage() {
        log.info("Opening attendance page");
        return VIEWPOINT_ATTENDANCE_PAGE ;
    }

}
