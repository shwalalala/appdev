package com.appdev.altf4.jaquezg5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.appdev.altf4.jaquezg5.entity.DepartmentEntity;
import com.appdev.altf4.jaquezg5.service.DepartmentService;
import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService dserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Department Controller!";
    }

    // Create
    @PostMapping("/postDepartmentRecord")
    public DepartmentEntity postDepartmentRecord(@RequestBody DepartmentEntity department) {
        return dserv.postDepartmentRecord(department);
    }

    // Read
    @GetMapping("/getAllDepartments")
    public List<DepartmentEntity> getAllDepartments() {
        return dserv.getAllDepartments();
    }
}
