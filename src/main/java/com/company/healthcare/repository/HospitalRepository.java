package com.company.healthcare.repository;

import com.company.healthcare.entity.Department;
import com.company.healthcare.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface HospitalRepository extends JpaRepository<Hospital,Long> {
    @Query("select distinct d from hospital h join h.departments d where h.id=:hospitalId order by d.id")
    List<Department> findDepartmentByHospitalId(@Param("hospitalId") Long hospitalId);
}
