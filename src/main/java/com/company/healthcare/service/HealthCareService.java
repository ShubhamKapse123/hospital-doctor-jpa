package com.company.healthcare.service;

import com.company.healthcare.entity.Department;
import com.company.healthcare.entity.Doctor;
import com.company.healthcare.entity.Hospital;
import org.springframework.stereotype.Service;

import java.util.List;


public interface HealthCareService {
  Hospital createHospitalAndAssignDepartment(Hospital hospital, List<Department> departmentList);
  List<Department> getDepartmentByHospitalId(Long hospitalId);
  List<Doctor> getDoctorByDepartmentID(Long departmentID);
  List<Doctor> getDoctorsByExperienceAndDepartment(Integer experience,Long department);
}
