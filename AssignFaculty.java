package com.student.Spms.controllers;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.student.Spms.models.*;
import com.student.Spms.repositories.AssignSkillsRepository;
import com.student.Spms.repositories.StudentMarksRepository;
import com.student.Spms.repositories.StudentRepository;
import com.student.Spms.services.*;
import com.student.Spms.repositories.DepartmentRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.util.List;
import java.util.Map;
//@Controller
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SkillsController {

    @Autowired
    private SkillsService skillsService;
    @Autowired
    private ParentService parentService;

    @PostMapping("/login")
//    public String login(@RequestBody Skill skill) {
    public ResponseEntity<?> login(@RequestBody Skill skill) {

        Skill s = skillsService.login(
                skill.getUsername(),
                skill.getPassword(),
                skill.getRole()
        );

        if (s != null) {
            return ResponseEntity.ok("Login Successful");
        } else {
            return ResponseEntity.status(401).body("Invalid Username or Password");
        }
    }

    @Autowired
    private AdminService adminService;

    // Add Department
    @PostMapping("/addDepartment")
    public String addDepartment(@RequestBody Department dept) {

        adminService.addDepartment(dept);

        return "Department Added Successfully";
    }

    @Autowired
    private DepartmentRepository departmentRepository;

    // GET ALL DEPARTMENTS
    @GetMapping("/departments")
    public List<Department> getDepartments(){
        return departmentRepository.findAll();
    }

    @PutMapping("/updateDepartment/{id}")
    public String updateDepartment(@PathVariable Long id, @RequestBody Department dept){

        Department d = departmentRepository.findById(Math.toIntExact(id)).orElse(null);

        if(d != null){

            d.setDeptName(dept.getDeptName());
            d.setDuration(dept.getDuration());

            departmentRepository.save(d);

            return "Department Updated";
        }

        return "Department Not Found";
    }
    @DeleteMapping("/deleteDepartment/{id}")
    public String deleteDepartment(@PathVariable Long id){

        departmentRepository.deleteById(Math.toIntExact(id));

        return "Department Deleted";
    }

    @Autowired
    private StudentService studentService;
@PostMapping("/addStudent")
public String addStudent(@RequestBody AddStudents student){
    studentService.addStudent(student);
    return "Student Registered Successfully with Year " + student.getYear();
}
    @PutMapping("/updateStudent/{rollNo}")
    public String updateStudent(@PathVariable String rollNo, @RequestBody AddStudents studentData) {
        boolean isUpdated = studentService.updateStudent(rollNo, studentData);
        if (isUpdated) {
            return "Student with Roll No: " + rollNo + " updated successfully!";
        } else {
            return "Student not found with Roll No: " + rollNo;
        }
    }

    // 2. DELETE STUDENT LOGIC
// DeleteMapping use panni student-ah remove panrom
    @DeleteMapping("/deleteStudent/{rollNo}")
    public String deleteStudent(@PathVariable String rollNo) {
        boolean isDeleted = studentService.deleteStudent(rollNo);
        if (isDeleted) {
            return "Student with Roll No: " + rollNo + " deleted successfully!";
        } else {
            return "Student not found!";
        }
    }

    @Autowired
    private AssignSkillsService assignSkillsService;

    @Autowired
    private AssignSkillsRepository repo;

    @PostMapping("/assignSkill")
    public String assignSkills(@RequestBody List<AssignSkills> skills){

        repo.saveAll(skills);

        return "Skills Assigned Successfully";

    }
    @GetMapping("/skills")
    public List<AssignSkills> getAllSkills(){

        return assignSkillsService.getAllSkills();
    }

    // UPDATE SKILL
    @PutMapping("/updateSkill/{id}")
    public AssignSkills updateSkill(@PathVariable Long id,
                                    @RequestBody AssignSkills skill){

        return assignSkillsService.updateSkill(id, skill);
    }

    // DELETE SKILL
    @DeleteMapping("/deleteSkill/{id}")
    public String deleteSkill(@PathVariable Long id){

        assignSkillsService.deleteSkill(id);

        return "Skill Deleted Successfully";
    }

    @Autowired
    private AssignFacultyService assignFacultyService;

    @PostMapping("/assignFaculty")
    public String assignFaculty(@RequestBody AssignFaculty faculty) {
        System.out.println("Received Year: " + faculty.getYear());
        return assignFacultyService.saveFaculty(faculty);
    }
    @Autowired
    private DepartmentSummaryService departmentSummaryService;

    @GetMapping("/departmentsummary/{dept}/{year}")
    public DepartmentSummary getSummary(@PathVariable String dept, @PathVariable int year) {
        return departmentSummaryService.getSummary(dept, year);
    }
    @Autowired
    private FacultyService facultyService;

    @GetMapping("/facultyDetails/{dept}/{year}")
    public List<AssignFaculty> getFaculty(@PathVariable String dept, @PathVariable int year) {
        return facultyService.getFacultyByDepartment(dept, year);
    }



    @Autowired
    private FacultyDepartmentService departmentService;

    @GetMapping("/courses")
    public List<Department> getAllCourse(){

        return departmentService.getDepartments();

    }
    @Autowired
    private FacultyStudentService facultyStudentService;

    @GetMapping("/students/{course}")
    public List<AddStudents> getStudents(@PathVariable String course){

        return facultyStudentService.getStudentsByCourse(course);

    }

    @Autowired
    private FacultySelectStudentService facultySelectStudentService;

    @GetMapping("/student/{id}")
    public AddStudents getStudent(@PathVariable Long id){

        return facultySelectStudentService.getStudentDetails(id);

    }
    @Autowired
    private FacultySkillsService facultySkillsService;

    @GetMapping("/faculty/skills/{dept}")
    public List<AssignSkills> getSkills(@PathVariable String dept){
        return facultySkillsService.getSkills(dept);
    }

    @Autowired
    private StudentMarksService studentMarksService;

    @PostMapping("/save")
    public StudentMarks save(@RequestBody StudentMarks data) {
        System.out.println("Received Data: " + data.getStudentName() + " - " + data.getMark());
        return studentMarksService.saveMark(data);
    }

    // --- NEW: BATCH SAVE ENDPOINT (Combined Email Logic) ---
    @PostMapping("/save-batch")
    public ResponseEntity<String> saveBatch(@RequestBody List<StudentMarks> marksList) {
        try {
            // Service layer-la namma ezhudhuna batch logic-ah call pandrom
            studentMarksService.saveMarksBatch(marksList);
            return ResponseEntity.ok("All marks saved & combined email sent successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @PutMapping("/edit/{id}")
    public StudentMarks edit(@PathVariable Long id, @RequestParam int mark) {
        return studentMarksService.updateMark(id, mark);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        studentMarksService.deleteMark(id);
    }

    @GetMapping("/all")
    public List<StudentMarks> getAll() {
        return studentMarksService.getAllMarks();
    }


    @Autowired
    private ResultService resultService;

    @GetMapping("/faculty/allResults")
    public List<StudentResult> getAllResults(){

        return resultService.getAllResults();
    }

    @Autowired
    private StudentService studentServices;
    @GetMapping("/search-students")
    public ResponseEntity<List<AddStudents>> searchStudents(
            @RequestParam String dept,
            @RequestParam int year) {

        List<AddStudents> students = studentServices.getStudentsByDeptAndYear(dept, year);
        return ResponseEntity.ok(students);
    }
    @Autowired StudentRepository studentRepository;
    @PostMapping("/student/login")
    public ResponseEntity<?> studentLogin(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");

        // StudentRepository-la custom query or findByUsername logic use pannalaam
        AddStudents student = studentRepository.findByUsername(username);

        if (student != null && student.getPassword().equals(password)) {
            return ResponseEntity.ok(student); // Success: Dashboard-ku redirect pannalaam
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");

}}

    @Autowired
    private StudentMarksService marksService; // Autowired added

    // QR Code scan panna indha mapping dhaan work aagum
    @GetMapping("/student-profile.html")
    public String showStudentProfile() {
        return "student-profile"; // Idhu student-profile.html-ah thiruppi anuppum
    }

    @GetMapping("/student/performance/{rollNo}")
    public ResponseEntity<List<StudentMarks>> getPerformance(@PathVariable String rollNo) {
        // Simple String rollNo vachu fetch pannum
        List<StudentMarks> marks = marksService.getMarksByRollNo(rollNo);
        return ResponseEntity.ok(marks);
    }

    @Autowired
    private JdbcTemplate jdbcTemplate; // Database connection-kaga

    @GetMapping("/student/pdf/{roll}") // URL ippo: /api/student/pdf/{roll}
    @ResponseBody
    public void generatePerformancePDF(@PathVariable String roll, HttpServletResponse response) throws IOException {
        try {
            // 1. Fetch Student Info from DB
            String studentSql = "SELECT name, department FROM students WHERE roll_no = ?";
            Map<String, Object> student = jdbcTemplate.queryForMap(studentSql, roll);

            // 2. Fetch Marks/Performance from DB
            String marksSql = "SELECT skill_name, mark FROM student_marks WHERE roll_no = ?";
            List<Map<String, Object>> marksList = jdbcTemplate.queryForList(marksSql, roll);

            // --- NEW: Fetch Attendance Percentage ---
            String attSql = "SELECT percentage FROM students_attendance WHERE roll_no = ?";
            String attendancePercent = "0";
            try {
                Map<String, Object> attData = jdbcTemplate.queryForMap(attSql, roll);
                attendancePercent = attData.get("percentage").toString();
            } catch (Exception e) {
                attendancePercent = "N/A"; // Data illana N/A nu kaatum
            }

            // 3. Setup PDF Response
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "inline; filename=Report_" + roll + ".pdf");

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, response.getOutputStream());

            document.open();

            // Fonts
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Font subTitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            // Header
            Paragraph title = new Paragraph("STUDENT PERFORMANCE MONITORING SYSTEM", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("\n"));

            // Student Details
            document.add(new Paragraph("Name: " + student.get("name"), subTitleFont));
            document.add(new Paragraph("Roll Number: " + roll, normalFont));
            document.add(new Paragraph("Department: " + student.get("department"), normalFont));
            document.add(new Paragraph("Report Date: " + java.time.LocalDate.now(), normalFont));

            // Attendance Percentage Line - Inga add aagum
            document.add(new Paragraph("Attendance Percentage: " + attendancePercent + "%", subTitleFont));

            document.add(new Paragraph("\n------------------------------------------------------------------------------------------\n\n"));

            // Performance Table
            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100);

            table.addCell(new Phrase("Skill Name", subTitleFont));
            table.addCell(new Phrase("Score", subTitleFont));
            table.addCell(new Phrase("Status", subTitleFont));

            for (Map<String, Object> row : marksList) {
                table.addCell(row.get("skill_name").toString());
                table.addCell(row.get("mark").toString());
                int mark = Integer.parseInt(row.get("mark").toString());
                table.addCell(mark >= 10 ? "Proficient" : "Need Focus");
            }

            document.add(table);
            document.add(new Paragraph("\n\nOverall Feedback:", subTitleFont));
            document.add(new Paragraph("This is an automated performance report generated by SPMS.", normalFont));

            document.close();

        } catch (Exception e) {
            e.printStackTrace(); // Log check panna easy-ah irukum
            response.sendError(500, "Database error! Data sariya fetch aagala.");
        }
    }

    @Autowired
    private StudentMarksRepository studentRepo;

    @Value("${gemini.api.key}")
    private String apiKey;

    @GetMapping("/chat")
    public String getAiAdvice(@RequestParam String rollNo, @RequestParam String question) {
        try {
            List<StudentMarks> marksList = studentRepo.findByRollNo(rollNo);
            if (marksList == null || marksList.isEmpty()) return "Marks record edhum illai nanba!";

            StringBuilder weakSkills = new StringBuilder();
            for (StudentMarks m : marksList) {
                if (m.getMark() < 50) {
                    weakSkills.append(m.getSkillName()).append(", ");
                }
            }

            // Custom Instruction for Learning Platforms
            String platformInstruction = " Also suggest 2 specific free learning platforms (like Coursera, Udemy, YouTube, or GeeksforGeeks) " +
                    "with their official website links to improve these weak skills.";

            String languageInstruction = "Provide the advice in professional English.";
            if (question.toLowerCase().contains("tanglish") || question.toLowerCase().contains("tanelish")) {
                languageInstruction = "Provide the advice in simple Tanglish (Tamil + English).";
            }

            // Updated Prompt
            String promptText = "Student Marks Data: " + marksList.toString() +
                    ". Weak skills: " + weakSkills +
                    ". Suggest 2 free learning platforms with links. " +
                    "CRITICAL: Use Markdown format for links like [Platform Name](URL). " +
                    languageInstruction + " Max 4 lines.";

            String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent?key=" + apiKey;

            // JSON Array structure fix
            GeminiRequest.Part part = new GeminiRequest.Part(promptText);
            GeminiRequest.Content content = new GeminiRequest.Content(List.of(part));
            GeminiRequest request = new GeminiRequest(List.of(content));

            // Force Headers to JSON (Fixed the XML error from your logs)
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<GeminiRequest> entity = new HttpEntity<>(request, headers);

            RestTemplate restTemplate = new RestTemplate();
            GeminiResponse response = restTemplate.postForObject(apiUrl, entity, GeminiResponse.class);

            if (response != null && response.candidates() != null && !response.candidates().isEmpty()) {
                return response.candidates().get(0).content().parts().get(0).text();
            }

            return "Gemini reply tharala nanba!";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/faculty/update-attendance")
    public ResponseEntity<?> updateAttendance(@RequestBody Attendance data) {
        Attendance savedData = attendanceService.updateStudentAttendance(data);
        return ResponseEntity.ok(savedData);
    }

    @GetMapping("/student/attendance/{rollNo}")
    public ResponseEntity<Attendance> getAttendance(@PathVariable String rollNo) {
        Attendance a = attendanceService.getAttendanceByRollNo(rollNo);
        return (a != null) ? ResponseEntity.ok(a) : ResponseEntity.notFound().build();
    }

    @Autowired
    private ParentService parentservice;

    @GetMapping("/parent/dashboard/{rollNo}")
    public ResponseEntity<Map<String, Object>> getDashboard(@PathVariable String rollNo) {
        // Service layer dhaan ellaa velaiyum (DB fetch, Email send) pakkum
        Map<String, Object> data = parentService.getParentDashboardData(rollNo);

        if (data == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(data);
    }

    // Parent Verification Logic
    @PostMapping("/parent/verify-student")
    public ResponseEntity<?> verifyParentAccess(@RequestBody Map<String, String> loginData) {
        String rollNo = loginData.get("rollNo");
        String password = loginData.get("password");

        // ParentService-la namma ezhudhuna verify logic-ah call panrom
        boolean isValid = parentService.verifyStudent(rollNo, password);

        if (isValid) {
            return ResponseEntity.ok(Map.of("status", "success", "message", "Verified Successfully"));
        } else {
            // Data match aagalana 401 Unauthorized anuppuvom
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Roll No or Password");
        }
    }}
















