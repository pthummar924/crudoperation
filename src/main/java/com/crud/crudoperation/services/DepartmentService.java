package com.crud.crudoperation.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.crudoperation.model.Department;
import com.crud.crudoperation.repository.DepartmentRepository;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository dRepository;

    public Department save(Department entity) {
        return dRepository.save(entity);
    }

    public Optional<Department> getDepartmentById(Long id) {
        return dRepository.findById(id);
    }

    public Department updateById(Long id, Department department) {
        Department de = dRepository.findById(id).get();
        de.setDepartmentName(department.getDepartmentName());
        de.setDepartmentAddress(department.getDepartmentAddress());
        de.setDepartmentCode(department.getDepartmentCode());
        return dRepository.save(de);
    }

    public void deleteProductById(Long id) {
        dRepository.deleteById(id);
    }
}
