package com.appdev.altf4.jaquezg5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.appdev.altf4.jaquezg5.entity.DepartmentEntity;
import com.appdev.altf4.jaquezg5.repository.DepartmentRepository;
import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository drepo;

    public DepartmentService() {
        super();
    }

    // Create
    public DepartmentEntity postDepartmentRecord(DepartmentEntity department) {
        return drepo.save(department);
    }

    // Read
    public List<DepartmentEntity> getAllDepartments() {
        return drepo.findAll();
    }
}
