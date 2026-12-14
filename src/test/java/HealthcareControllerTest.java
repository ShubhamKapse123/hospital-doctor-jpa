
import com.company.healthcare.controller.*;
import com.company.healthcare.entity.*;
import com.company.healthcare.repository.DepartmentRepository;
import com.company.healthcare.service.HealthCareService;
import org.junit.*;
import org.junit.runner.RunWith;
import org.mockito.*;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.*;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.*;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(MockitoJUnitRunner.class)
public class HealthcareControllerTest {

    @Mock
    HealthCareService service;
    @Mock
    DepartmentRepository departments;
    MockMvc mvc;

    @Before
    public void setup() {
        HealthCareController c = new HealthCareController();
        org.springframework.test.util.ReflectionTestUtils.setField(c, "healthCareService", service);
        org.springframework.test.util.ReflectionTestUtils.setField(c, "departmentRepository", departments);
        mvc = MockMvcBuilders.standaloneSetup(c).build();
    }

    @Test
    public void postHospitalReturns201() throws Exception {
        Department d = new Department();
        d.setId(1L);
        Hospital h = new Hospital();
        h.setId(9L);
        h.setName("City");
        h.setDepartments(List.of(d));
        when(service.createHospitalAndAssignDepartment(any(), anyList())).thenReturn(h);
        mvc.perform(post("/hospitals")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"City\",\"departmentIds\":[1]}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(9));
    }

    @Test
    public void departmentsEndpointWorks() throws Exception {
        when(service.getDepartmentByHospitalId(1L)).thenReturn(List.of());
        mvc.perform(get("/hospitals/1/departments"))
                .andExpect(status().isOk());
    }
}