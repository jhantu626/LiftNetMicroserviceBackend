package io.app.service;

import io.app.dto.ApiResponse;
import io.app.model.Company;

public interface CompanyService {
    public ApiResponse createCompany(Company company);
    public Company getCompanyById(Long id);
}
