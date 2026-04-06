package com.crud.crudoperation.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.crud.crudoperation.model.Department;
import com.crud.crudoperation.services.DepartmentService;

@RestController
public class MainController {
    //Department department = new Department("IT", "Junagadh,Gujarat", "IT362120");

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/")
    public String build() {
        return "Application is running";
    }

    @PostMapping("/department")
    public Department save(@RequestBody Department department) {
        return departmentService.save(department);
    }

    @GetMapping("/department/{id}")
    public Optional<Department> getById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }
    
    @PutMapping("/department/update/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department department) {
        return departmentService.updateById(id, department);
    }

    @DeleteMapping("/department/{id}")
    public String delete(@PathVariable Long id) {
        departmentService.deleteProductById(id);
        return "Delete successfully";
    }
}
