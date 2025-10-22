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

    // Update 
    public DepartmentEntity updateDepartment(int did, DepartmentEntity newDepartmentDetails) {
        DepartmentEntity department = new DepartmentEntity();

        try {
            // find the department by id
            department = drepo.findById(did).get();

            // update fields
            department.setDept_name(newDepartmentDetails.getDept_name());
            department.setEmail(newDepartmentDetails.getEmail());
            department.setUpdated_at(newDepartmentDetails.getUpdated_at());

        } catch (NoSuchElementException ex) {
            throw new NoSuchElementException("Department with ID " + did + " not found!");
        } finally {
            return drepo.save(department);
        }
    }

    // Delete
    public String deleteDepartment(int id) {
        if (drepo.existsById(id)) {
            drepo.deleteById(id);
            return "Department with ID " + id + " deleted successfully!";
        }
        return "Department not found!";
    }
}
