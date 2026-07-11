//package com.student.Spms.services;
//
//import com.student.Spms.repositories.ParentRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//import java.util.*;
//
//@Service
//public class ParentService {
//
//    @Autowired
//    private ParentRepository parentRepo;
//
//    @Autowired
//    private JavaMailSender mailSender;
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate; // Idhu dhaan missing!
//
//    // ... unga mattha autowired fields (mailSender, etc.)
//
//    public boolean verifyStudent(String rollNo, String password) {
//        try {
//            String sql = "SELECT COUNT(*) FROM students WHERE roll_no = ? AND password = ?";
//            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, rollNo, password);
//            return count != null && count > 0;
//        } catch (Exception e) {
//            System.err.println("Verification Error: " + e.getMessage());
//            return false;
//        }
//    }
//
//    public Map<String, Object> getParentDashboardData(String rollNo) {
//        Map<String, Object> result = new LinkedHashMap<>();
//
//        // 1. Database-la irundhu Marks, Attendance and Student Email-ah fetch pannurom
//        List<Map<String, Object>> marks = parentRepo.getStudentMarks(rollNo);
//        Map<String, Object> attData = parentRepo.getStudentAttendance(rollNo);
//
//        // Repository-la namma ezhudhuna method moolama student email-ah edukkurom
//        String studentEmail = parentRepo.getStudentEmail(rollNo);
//
//        double attendance = 0.0;
//        if (attData != null && attData.containsKey("percentage")) {
//            attendance = Double.parseDouble(attData.get("percentage").toString());
//        }
//
//        List<String> lowSkills = new ArrayList<>();
//        for (Map<String, Object> m : marks) {
//            Object markObj = m.get("mark");
//            if (markObj != null) {
//                int score = ((Number) markObj).intValue();
//                if (score < 10) {
//                    lowSkills.add(m.get("skill_name").toString());
//                }
//            }
//        }
//
//        boolean isAlert = (attendance < 75 || !lowSkills.isEmpty());
//
//        if (isAlert) {
//            String subject = "SPMS - Academic Performance Alert | Roll No: " + rollNo;
//            String body = "Dear Student,\n\n" +
//                    "Your performance monitoring system has detected that you need focus in: " +
//                    (lowSkills.isEmpty() ? "General Attendance" : String.join(", ", lowSkills)) +
//                    "\nCurrent Attendance: " + attendance + "%" +
//                    "\n\nPlease consult your faculty for improvement.";
//
//            // --- MULTIPLE EMAIL SENDING LOGIC ---
//
//            // A. Student-ku (Database-la irundhu fetch pannadhu)
//            if (studentEmail != null && !studentEmail.isEmpty()) {
//                sendEmail(studentEmail, subject, body);
//            }
//
//            // B. Backend-la neenga kudukura official mail (Admin/Faculty copy)
//            String backendOfficialEmail = "your-official-email@gmail.com";
//            sendEmail(backendOfficialEmail, "FACULTY COPY: " + subject, "Alert sent to student ("+ studentEmail +")\n\n" + body);
//        }
//
//        result.put("rollNo", rollNo);
//        result.put("marks", marks);
//        result.put("attendance", attendance);
//        result.put("lowSkills", lowSkills);
//        result.put("isAlertTriggered", isAlert);
//
//        return result;
//    }
//
//    private void sendEmail(String toEmail, String subject, String body) {
//        try {
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setTo(toEmail);
//            message.setSubject(subject);
//            message.setText(body);
//            mailSender.send(message);
//            System.out.println(">>> [EMAIL SUCCESS] Sent to: " + toEmail);
//        } catch (Exception e) {
//            System.err.println(">>> [EMAIL ERROR] Failed for " + toEmail + ": " + e.getMessage());
//        }
//    }
//}

package com.student.Spms.services;

import com.student.Spms.repositories.ParentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ParentService {

    @Autowired
    private ParentRepository parentRepo;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean verifyStudent(String rollNo, String password) {
        try {
            String sql = "SELECT COUNT(*) FROM students WHERE roll_no = ? AND password = ?";
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, rollNo, password);
            return count != null && count > 0;
        } catch (Exception e) {
            System.err.println("Verification Error: " + e.getMessage());
            return false;
        }
    }

    public Map<String, Object> getParentDashboardData(String rollNo) {
        Map<String, Object> result = new LinkedHashMap<>();

        // Just fetching data from Repository
        List<Map<String, Object>> marks = parentRepo.getStudentMarks(rollNo);
        Map<String, Object> attData = parentRepo.getStudentAttendance(rollNo);

        double attendance = 0.0;
        if (attData != null && attData.containsKey("percentage")) {
            attendance = Double.parseDouble(attData.get("percentage").toString());
        }

        boolean isLowMark = false;
        for (Map<String, Object> m : marks) {
            if (m.get("mark") != null && ((Number) m.get("mark")).intValue() < 10) {
                isLowMark = true;
                break;
            }
        }

        // Alert flag set panrom (Dashboard-la red banner kaatta mattum)
        boolean isAlert = (attendance < 75 || isLowMark);

        result.put("rollNo", rollNo);
        result.put("marks", marks);
        result.put("attendance", attendance);
        result.put("isAlertTriggered", isAlert);

        return result;
    }
}