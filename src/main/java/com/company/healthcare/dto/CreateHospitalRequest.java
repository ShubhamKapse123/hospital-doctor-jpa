package com.company.healthcare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CreateHospitalRequest(@NotBlank String name,@NotEmpty List<Long> departmentIds) {


}
