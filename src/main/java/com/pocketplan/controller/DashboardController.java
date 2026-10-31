
package com.pocketplan.controller;

import com.pocketplan.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @RequestMapping(value = "/summary", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Long>> summary() {
        Map<String, Long> summaryData = dashboardService.summary();
        return ResponseEntity.ok(summaryData);
    }
}