package com.example.tasktracker.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @GetMapping
    public Object listAppointments() {
        return null;
    }

    @GetMapping("/{id}")
    public Object getAppointmentById(@PathVariable Long id) {
        return null;
    }

    @PostMapping
    public Object createAppointment() {
        return null;
    }

    @PutMapping("/{id}")
    public Object replaceAppointment(@PathVariable Long id) {
        return null;
    }

    @PatchMapping("/{id}")
    public Object patchAppointment(@PathVariable Long id) {
        return null;
    }

    @DeleteMapping("/{id}")
    public Object deleteAppointment(@PathVariable Long id) {
        return null;
    }
}
