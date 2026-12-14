package com.company.healthcare.controller;

import com.company.healthcare.dto.CreateHospitalRequest;
import com.company.healthcare.entity.Department;
import com.company.healthcare.entity.Doctor;
import com.company.healthcare.entity.Hospital;
import com.company.healthcare.repository.DepartmentRepository;
import com.company.healthcare.service.HealthCareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@RestController
public class HealthCareController {
    @Autowired
    private HealthCareService healthCareService;

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostMapping("/hospitals")
    public ResponseEntity<Hospital> create(@RequestBody CreateHospitalRequest request){
        Set<Long> id= new HashSet<>(request.departmentIds());
        List<Department> departments= departmentRepository.findAllById(id);
        Hospital hospitalByName = new Hospital();
        hospitalByName.setName(request.name());
        Hospital hospital= healthCareService.createHospitalAndAssignDepartment(hospitalByName,departments);
        return ResponseEntity.status(HttpStatus.CREATED).body(hospital);
    }

    @GetMapping("/hospitals/{hospitalId}/departments")
    public List<Department> departments(@PathVariable Long hospitalId){
        return healthCareService.getDepartmentByHospitalId(hospitalId);
    }

    @GetMapping("hospital/{departmentId}/doctors")
    public List<Doctor> doctors(@PathVariable Long departmentId){
        return healthCareService.getDoctorByDepartmentID(departmentId);
    }

    @GetMapping("/department/{departmentId}/doctors")
    public List<Doctor> experienced(@PathVariable Long departmentId, @RequestParam Integer yearOfExperience){
        return  healthCareService.getDoctorsByExperienceAndDepartment(yearOfExperience,departmentId);
    }
}
