package io.app.controller;

import io.app.dto.ApiResponse;
import io.app.model.Company;
import io.app.service.impl.CompanyServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/company")
public class CompanyController {
    private final CompanyServiceImpl service;

    public CompanyController(CompanyServiceImpl service){
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> create(@RequestBody Company company){
        return new ResponseEntity<>(service.createCompany(company), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.getCompanyById(id));
    }

}
