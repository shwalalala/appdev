package com.appdev.altf4.jaquezg5.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.appdev.altf4.jaquezg5.entity.DepartmentEntity;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Integer> {
    // Example custom finder
    DepartmentEntity findByDeptName(String dept_name);
}
