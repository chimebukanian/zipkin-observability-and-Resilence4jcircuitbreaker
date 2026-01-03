package com.user.user_service.service;

import com.user.user_service.VO.Department;
import com.user.user_service.VO.ResponseTemplateVO;
import com.user.user_service.entity.User;
import com.user.user_service.feign.DeptClient;
import com.user.user_service.repository.UserRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DeptClient deptClient;

    public User saveUser(User user) {
        log.info("saveUser UserService");
        return userRepository.save(user);
    }

    @CircuitBreaker(name="deptServiceBreaker", fallbackMethod = "fallbackForDept")
    public ResponseTemplateVO getUserWithDepartment(Long id) {
        log.info("getUserWithDepartmnet UserService");
        ResponseTemplateVO vo = new ResponseTemplateVO();
        User user = userRepository.findById(id).get();
//        Department department = restTemplate.getForObject("http://DEPT/departments/" + user.getDepartmentId(),
//                Department.class);
        Department dept = deptClient.findDepartmentById(id);
        vo.setUser(user);
        vo.setDepartment(dept);
//        vo.setDepartment(department);
        return vo;


    }

    public ResponseTemplateVO fallbackForDept(Throwable t) {
        System.out.println("Fallback triggered for: " + t.getMessage());
        ResponseTemplateVO vo = new ResponseTemplateVO();
        User user = new  User();
        vo.setUser(user);
        vo.setDepartment(new Department());
        return vo;
    }
}
