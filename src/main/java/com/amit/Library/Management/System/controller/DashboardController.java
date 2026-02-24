package com.amit.Library.Management.System.controller;



import com.amit.Library.Management.System.dto.*;
import com.amit.Library.Management.System.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    @Autowired
    DashboardService dashboardService;

    // ADMIN DASHBOARD
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public AdminDashboardDTO getAdminDashboard() {
        return dashboardService.getAdminDashboard();
    }

    // STUDENT DASHBOARD
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/student")
    public StudentDashboardDTO getStudentDashboard(
            Authentication authentication) {

        return dashboardService
                .getStudentDashboard(authentication.getName());
    }
}