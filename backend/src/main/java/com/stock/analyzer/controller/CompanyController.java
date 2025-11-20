package com.stock.analyzer.controller;

import com.stock.analyzer.dto.CompanyDTO;
import com.stock.analyzer.entity.CompanyData;
import com.stock.analyzer.service.CompanyService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/companies")
@Produces(MediaType.APPLICATION_JSON)
public class CompanyController {

    private final CompanyService service = new CompanyService();

    @GET
    public List<CompanyDTO> getAllCompanies() {
        return service.getAllCompanies();
    }

    @GET
    @Path("/id/{id}")
    public CompanyDTO getCompany(@PathParam("id") int id) {
        return service.getCompanyById(id);
    }

    @GET
    @Path("/data/{company}")
    public List<CompanyData> getCompanyData(@PathParam("company") String company) {
        return service.getCompanyData(company);
    }
}
