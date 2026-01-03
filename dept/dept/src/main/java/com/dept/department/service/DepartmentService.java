package com.dept.department.service;

import com.dept.department.entity.Department;
import com.dept.department.repository.DepartmentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DepartmentService {
    @Autowired
     private DepartmentRepository departmentRepository;


    public List<Department> allDepartments() {
        log.info("inside DepartmentController allDepartments");
        return departmentRepository.findAll();
    }
    public Department saveDepartment(Department department) {
        log.info("inside DepartmentService saveDepartment");
        return departmentRepository.save(department);
    }


    public Department findDepartmentById(Long id) {
        log.info("inside DepartService findDepartmentById");
        return departmentRepository.findById(id).get();
    }
}
