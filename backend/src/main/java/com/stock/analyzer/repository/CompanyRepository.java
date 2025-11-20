package com.stock.analyzer.repository;

import com.stock.analyzer.config.DatabaseConfig;
import com.stock.analyzer.entity.Company;
import com.stock.analyzer.entity.CompanyData;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanyRepository {

    public List<Company> findAll() {
        List<Company> companies = new ArrayList<>();
        String sql = "SELECT id, company_name FROM companies";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                companies.add(new Company(rs.getInt("id"), rs.getString("company_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return companies;
    }

    public Company findById(int id) {
        String sql = "SELECT id, company_name FROM companies WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Company(rs.getInt("id"), rs.getString("company_name"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<CompanyData> findCompanyData(String companyTableName) {
        List<CompanyData> companyDataList = new ArrayList<>();
        String sql = "SELECT id, date, series, open, high, low, prev_close, ltp, close, vwap, " +
                "fifty_two_week_high, fifty_two_week_low, volume, value, no_of_trades FROM " + companyTableName;

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                CompanyData data = new CompanyData(
                        rs.getInt("id"),
                        rs.getDate("date"),
                        rs.getString("series"),
                        rs.getDouble("open"),
                        rs.getDouble("high"),
                        rs.getDouble("low"),
                        rs.getDouble("prev_close"),
                        rs.getDouble("ltp"),
                        rs.getDouble("close"),
                        rs.getDouble("vwap"),
                        rs.getDouble("fifty_two_week_high"),
                        rs.getDouble("fifty_two_week_low"),
                        rs.getLong("volume"),
                        rs.getDouble("value"),
                        rs.getInt("no_of_trades")
                );
                companyDataList.add(data);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return companyDataList;
    }
}
