package com.appdev.altf4.jaquezg5.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "department")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int department_id;

    private String dept_name;
    private String email;

    @Temporal(TemporalType.TIMESTAMP)
    private Date created_at;

    @Temporal(TemporalType.TIMESTAMP)
    private Date updated_at;

    public DepartmentEntity() {
        super();
    }

    public DepartmentEntity(int department_id, String dept_name, String email, Date created_at, Date updated_at) {
        super();
        this.department_id = department_id;
        this.dept_name = dept_name;
        this.email = email;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public String getDept_name() {
        return dept_name;
    }

    public void setDept_name(String dept_name) {
        this.dept_name = dept_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }
}