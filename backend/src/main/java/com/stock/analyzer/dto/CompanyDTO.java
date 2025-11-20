package com.stock.analyzer.dto;

public class CompanyDTO {
    private int id;
    private String companyName;

    public CompanyDTO() {}
    public CompanyDTO(int id, String companyName) { this.id = id; this.companyName = companyName; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
}
