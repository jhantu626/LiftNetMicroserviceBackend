package io.app.service.impl;

import io.app.dto.ApiResponse;
import io.app.exception.ResourceNotFoundException;
import io.app.model.Company;
import io.app.repository.CompanyRepository;
import io.app.service.CompanyService;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository repository;
    private final RepositoryMethodInvocationListener repositoryMethodInvocationListener;

    public CompanyServiceImpl(CompanyRepository repository, RepositoryMethodInvocationListener repositoryMethodInvocationListener){
        this.repository=repository;
        this.repositoryMethodInvocationListener = repositoryMethodInvocationListener;
    }

    @Override
    public ApiResponse createCompany(Company company) {
        repository.save(company);
        return ApiResponse.builder()
                .message("Company Created Successfully")
                .status(true)
                .build();
    }

    @Override
    public Company getCompanyById(Long id) {
        Optional<Company> company=repository.findById(id);
        if (company.isEmpty()){
            throw new ResourceNotFoundException("Company Does Not Exist");
        }
        return company.get();
    }
}
