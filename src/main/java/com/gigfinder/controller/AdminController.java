package com.gigfinder.controller;

import com.gigfinder.dto.PlatformStatsDTO;
import com.gigfinder.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    
    private final AdminService adminService;
    
    @GetMapping("/stats/overview")
    public ResponseEntity<?> getPlatformOverview() {
        try {
            PlatformStatsDTO stats = adminService.getPlatformOverview();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching platform stats: " + e.getMessage());
        }
    }
    
    @GetMapping("/stats/daily/{date}")
    public ResponseEntity<?> getDailyStats(@PathVariable String date) {
        try {
            LocalDate targetDate = LocalDate.parse(date);
            Map<String, Object> stats = adminService.getDailyStats(targetDate);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching daily stats: " + e.getMessage());
        }
    }
    
    @GetMapping("/users/workers/pending")
    public ResponseEntity<?> getPendingWorkers() {
        try {
            return ResponseEntity.ok(adminService.getPendingWorkers());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching pending workers: " + e.getMessage());
        }
    }
    
    @PutMapping("/users/workers/{workerId}/approve")
    public ResponseEntity<?> approveWorker(@PathVariable Long workerId) {
        try {
            return ResponseEntity.ok(adminService.approveWorker(workerId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error approving worker: " + e.getMessage());
        }
    }
    
    @PutMapping("/users/workers/{workerId}/reject")
    public ResponseEntity<?> rejectWorker(@PathVariable Long workerId, @RequestParam String reason) {
        try {
            return ResponseEntity.ok(adminService.rejectWorker(workerId, reason));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error rejecting worker: " + e.getMessage());
        }
    }
    
    @GetMapping("/reports/pending")
    public ResponseEntity<?> getPendingReports() {
        try {
            return ResponseEntity.ok(adminService.getPendingReports());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching pending reports: " + e.getMessage());
        }
    }
    
    @PutMapping("/reports/{reportId}/resolve")
    public ResponseEntity<?> resolveReport(@PathVariable Long reportId, @RequestParam String action) {
        try {
            return ResponseEntity.ok(adminService.resolveReport(reportId, action));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error resolving report: " + e.getMessage());
        }
    }
    
    @GetMapping("/payments/refunds/pending")
    public ResponseEntity<?> getPendingRefunds() {
        try {
            return ResponseEntity.ok(adminService.getPendingRefunds());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching pending refunds: " + e.getMessage());
        }
    }
    
    @PutMapping("/payments/refunds/{refundId}/approve")
    public ResponseEntity<?> approveRefund(@PathVariable Long refundId) {
        try {
            return ResponseEntity.ok(adminService.approveRefund(refundId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error approving refund: " + e.getMessage());
        }
    }
    
    @PutMapping("/payments/refunds/{refundId}/reject")
    public ResponseEntity<?> rejectRefund(@PathVariable Long refundId, @RequestParam String reason) {
        try {
            return ResponseEntity.ok(adminService.rejectRefund(refundId, reason));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error rejecting refund: " + e.getMessage());
        }
    }
}
