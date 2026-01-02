package com.office_entry.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.office_entry.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}
