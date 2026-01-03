package com.dept.department.repository;

import com.dept.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department,Long> {


    Optional<Department> findDepartmentByDepartmentId(Long departmentId);
}
