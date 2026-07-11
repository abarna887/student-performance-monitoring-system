package com.student.Spms.services;

import com.student.Spms.models.Attendance;
import com.student.Spms.repositories.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public Attendance updateStudentAttendance(Attendance data) {
        // 1. Percentage Calculation Logic
        if (data.getTotalClasses() > 0) {
            double calcPercentage = ((double) data.getAttendedClasses() / data.getTotalClasses()) * 100;
            // Rounding to 2 decimal places
            data.setPercentage(Math.round(calcPercentage * 100.0) / 100.0);
        } else {
            data.setPercentage(0.0);
        }

        // 2. Roll Number vachi check panrom
        Optional<Attendance> existingRecord = attendanceRepository.findByRollNo(data.getRollNo());

        if (existingRecord.isPresent()) {
            // 💡 REPLACE LOGIC STARTS HERE:
            // Database-la irukura existing row-ah edukkurorm
            Attendance update = existingRecord.get();

            // Mukkiyamaana step: Existing ID-va retain panrom.
            // Appo thaan Hibernate "Already exists" error tharaama replace pannum
            update.setTotalClasses(data.getTotalClasses());
            update.setAttendedClasses(data.getAttendedClasses());
            update.setPercentage(data.getPercentage());
            update.setYear(data.getYear());
            update.setDepartment(data.getDepartment());

            // Ippo save panna, marks mattum dhaan replace aagum
            return attendanceRepository.save(update);
        } else {
            // Record illana pudhu row create aagum
            return attendanceRepository.save(data);
        }
    }

    public Attendance getAttendanceByRollNo(String rollNo) {
        return attendanceRepository.findByRollNo(rollNo).orElse(null);
    }
}