package com.user.user_service.feign;

import io.micrometer.observation.annotation.Observed;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.user.user_service.VO.Department;

@FeignClient(name = "DEPT", url = "http://127.0.0.1:8181/departments/")
public interface DeptClient {

    @GetMapping("/{id}")
    public Department findDepartmentById(@PathVariable Long id);
}
