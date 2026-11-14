package com.zenbyte.leave.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zenbyte.leave.dto.AttendanceUpdateRequest;
import com.zenbyte.leave.service.AttendanceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/attendance")
public class AttendanceController {

    private final AttendanceService s;

    public AttendanceController(AttendanceService s) {
        this.s = s;
    }

    @GetMapping
    public List<Map<String, Object>> list(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return s.forDate(date);
    }

    @PutMapping
    public void update(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, @Valid @RequestBody List<AttendanceUpdateRequest> updates) {
        s.update(date, updates);
    }

    @PostMapping("/mark-all-present")
    public void all(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        s.markAllPresent(date);
    }
}