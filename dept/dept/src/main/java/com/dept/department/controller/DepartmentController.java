package com.dept.department.controller;

import com.dept.department.entity.Department;
import com.dept.department.service.DepartmentService;
import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/departments")
@Slf4j
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/")
    @Observed(
            name = "user.name",
            contextualName = "Dept-->service",
            lowCardinalityKeyValues = {"userType", "userType2"}
    )
    public List<Department> allDepartments() {
        log.info("DepartmentController.getAllDepartments()");
        return departmentService.allDepartments();
    }

    @PostMapping("/")
    public Department saveDepartment(@RequestBody Department department) {
        log.info("inside DepartmentController saveDepartment");
        return departmentService.saveDepartment(department);
    }

    @GetMapping("/{id}")
    @Observed(
            name = "user.name",
            contextualName = "User-->service",
            lowCardinalityKeyValues = {"userType", "userType2"}
    )
    public Department findDepartmentById(@PathVariable Long id) {
        log.info("inside DepartmentController findDepartmentBYId");
        return departmentService.findDepartmentById(id);
    }
}
