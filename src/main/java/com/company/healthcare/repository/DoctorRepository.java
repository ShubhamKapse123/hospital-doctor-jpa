package com.company.healthcare.repository;

import com.company.healthcare.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    @Query("select d from doctor d where d.department.id=:departmentId order by d.id")
    List<Doctor> findByDepartment(@Param("departmentId")Long departmentId);

    @Query("select d from doctor d " +
            "where d.yearOfExperience > :experience " +
            "and d.department.id = :departmentId " +
            "order by d.id")
    List<Doctor> findExperienced(@Param("experience")Integer experience, @Param("departmentId") Long departmentId);
}
