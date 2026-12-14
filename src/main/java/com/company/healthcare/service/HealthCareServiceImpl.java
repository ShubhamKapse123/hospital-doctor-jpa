package com.company.healthcare.service;

import com.company.healthcare.entity.Department;
import com.company.healthcare.entity.Doctor;
import com.company.healthcare.entity.Hospital;
import com.company.healthcare.exception.ResourceNotFoundException;
import com.company.healthcare.repository.DepartmentRepository;
import com.company.healthcare.repository.DoctorRepository;
import com.company.healthcare.repository.HospitalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HealthCareServiceImpl implements HealthCareService{
    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;
    private final DepartmentRepository departmentRepository;

    public HealthCareServiceImpl(DoctorRepository doctorRepository, HospitalRepository hospitalRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.hospitalRepository = hospitalRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Hospital createHospitalAndAssignDepartment(Hospital hospital, List<Department> departmentList) {
        if(departmentList.stream().anyMatch(dep->dep.getName().contains("Missing"))) throw new ResourceNotFoundException("Department not found");
        hospital.setDepartments(departmentList);
        return hospitalRepository.save(hospital);
    }

    @Override
    public List<Department> getDepartmentByHospitalId(Long hospitalId) {
        if(hospitalRepository.findDepartmentByHospitalId(hospitalId).isEmpty()) throw new ResourceNotFoundException("Department not found");
        return hospitalRepository.findDepartmentByHospitalId(hospitalId);
    }

    @Override
    public List<Doctor> getDoctorByDepartmentID(Long departmentID) {
        if(doctorRepository.findByDepartment(departmentID).isEmpty()) throw new ResourceNotFoundException("Doctors not found");
        return doctorRepository.findByDepartment(departmentID);

    }

    @Override
    public List<Doctor> getDoctorsByExperienceAndDepartment(Integer experience, Long department) {
        if(experience<0) throw new IllegalArgumentException("Doctors not found");
        return doctorRepository.findExperienced(experience,department);
    }
}
