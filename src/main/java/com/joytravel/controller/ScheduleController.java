package com.joytravel.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.joytravel.entity.Schedule;
import com.joytravel.service.ScheduleService;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public Schedule addSchedule(@RequestBody Schedule schedule) {
        return service.addSchedule(schedule);
    }

    @GetMapping
    public List<Schedule> getAllSchedules() {
        return service.getAllSchedules();
    }

    @GetMapping("/{id}")
    public Schedule getScheduleById(@PathVariable Long id) {
        return service.getScheduleById(id);
    }

    @PutMapping("/{id}")
    public Schedule updateSchedule(@PathVariable Long id,
                                   @RequestBody Schedule schedule) {
        return service.updateSchedule(id, schedule);
    }

    @DeleteMapping("/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        service.deleteSchedule(id);
        return "Schedule deleted successfully";
    }
}