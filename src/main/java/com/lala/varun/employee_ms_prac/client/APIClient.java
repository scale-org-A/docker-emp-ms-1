package com.lala.varun.employee_ms_prac.client;

import com.lala.varun.employee_ms_prac.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//dept-service is the name of the container
@FeignClient(url = "http://dept-service:8080/api/departments",name = "dept-service")
public interface APIClient {
    @GetMapping ("/{department-code}")
    public DepartmentDto getDepartmentByCode(@PathVariable("department-code") String departmentCode);
}
