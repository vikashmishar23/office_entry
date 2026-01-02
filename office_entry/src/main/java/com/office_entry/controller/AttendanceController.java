package com.office_entry.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.office_entry.entity.Attendance;
import com.office_entry.entity.Employee;
import com.office_entry.repository.AttendanceRepository;
import com.office_entry.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
	private final AttendanceRepository attendanceRepo;
    private final EmployeeRepository employeeRepo;

    public AttendanceController(AttendanceRepository attendanceRepo,
                                EmployeeRepository employeeRepo) {
        this.attendanceRepo = attendanceRepo;
        this.employeeRepo = employeeRepo;
    }

   
    @PostMapping("/checkin")
    public ResponseEntity<Attendance> checkIn(@RequestParam String employeeId) {
        Employee emp = employeeRepo.findByEmployeeId(employeeId).orElse(null);
        if (emp == null) return ResponseEntity.badRequest().build();

        Attendance a = new Attendance();
        a.setEmployee(emp);
        a.setCheckIn(LocalDateTime.now());
        Attendance saved = attendanceRepo.save(a);
        return ResponseEntity.ok(saved);
    }

    // 2️⃣ Employee Check-Out
    @PostMapping("/checkout")
    public ResponseEntity<Attendance> checkOut(@RequestParam Long id) {
        Attendance a = attendanceRepo.findById(id).orElse(null);
        if (a == null) return ResponseEntity.notFound().build();
        a.setCheckOut(LocalDateTime.now());
        Attendance saved = attendanceRepo.save(a);
        return ResponseEntity.ok(saved);
    }

}
