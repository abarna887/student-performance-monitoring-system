
package com.student.Spms.repositories;

import com.student.Spms.models.AssignFaculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssignFacultyRepository extends JpaRepository<AssignFaculty, Long> {

    // Department AND Year renduமே match aaganum, appo dhaan unique result kidaikkum
    @Query("SELECT f.facultyName FROM AssignFaculty f WHERE LOWER(f.department) = LOWER(:dept) AND f.year = :year")
    String findInchargeByDepartmentAndYear(@Param("dept") String dept, @Param("year") int year);

    List<AssignFaculty> findByDepartmentIgnoreCaseAndYear(String dept, int year);
}