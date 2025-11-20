package com.stock.analyzer.service;

import com.stock.analyzer.dto.CompanyDTO;
import com.stock.analyzer.entity.Company;
import com.stock.analyzer.entity.CompanyData;
import com.stock.analyzer.repository.CompanyRepository;

import java.util.List;
import java.util.stream.Collectors;

public class CompanyService {
    private final CompanyRepository repository = new CompanyRepository();

    public List<CompanyDTO> getAllCompanies() {
        return repository.findAll().stream()
                .map(c -> new CompanyDTO(c.getId(), c.getCompanyName()))
                .collect(Collectors.toList());
    }

    public CompanyDTO getCompanyById(int id) {
        Company c = repository.findById(id);
        return c != null ? new CompanyDTO(c.getId(), c.getCompanyName()) : null;
    }

    public List<CompanyData> getCompanyData(String company){
        return repository.findCompanyData(company);
    }
}
