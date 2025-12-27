package com.stock.analyzer.repository;

import com.stock.analyzer.config.DatabaseConfig;
import com.stock.analyzer.entity.Index;
import com.stock.analyzer.entity.IndexData;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class IndexRepository {

    public List<Index> findAll() {
        List<Index> indices = new ArrayList<>();
        String sql = "SELECT id, indices FROM indian_indices";
        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){
            while(resultSet.next()){
                indices.add(new Index(resultSet.getInt("id"), resultSet.getString("indices")));
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return indices;
    }

    public List<IndexData> findIndexData(String indexTableName) {

        List<IndexData> indexDataList = new ArrayList<>();

        String sql =
                "SELECT id, `date`, `key`, `index`, index_symbol, " +
                        "last_val, variation, percent_change, open_val, high_val, low_val, " +
                        "previous_close, year_high, year_low, indicative_close, pe, pb, dy, " +
                        "declines, advances, unchanged, per_change_365d, per_change_30d, " +
                        "date_365d_ago, date_30d_ago, previous_day, one_week_ago, " +
                        "one_month_ago_val, one_week_ago_val, one_year_ago_val, previous_day_val, " +
                        "chart_365d_path, chart_30d_path, chart_today_path " +
                        "FROM " + indexTableName;

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                IndexData data = new IndexData(
                        rs.getInt("id"),
                        rs.getDate("date").toLocalDate(),
                        rs.getString("key"),
                        rs.getString("index"),
                        rs.getString("index_symbol"),

                        rs.getDouble("last_val"),
                        rs.getDouble("variation"),
                        rs.getDouble("percent_change"),
                        rs.getDouble("open_val"),
                        rs.getDouble("high_val"),
                        rs.getDouble("low_val"),
                        rs.getDouble("previous_close"),
                        rs.getDouble("year_high"),
                        rs.getDouble("year_low"),
                        rs.getDouble("indicative_close"),
                        rs.getDouble("pe"),
                        rs.getDouble("pb"),
                        rs.getDouble("dy"),

                        rs.getLong("declines"),
                        rs.getLong("advances"),
                        rs.getLong("unchanged"),

                        rs.getDouble("per_change_365d"),
                        rs.getDouble("per_change_30d"),

                        rs.getDate("date_365d_ago").toLocalDate(),
                        rs.getDate("date_30d_ago").toLocalDate(),
                        rs.getDate("previous_day").toLocalDate(),
                        rs.getDate("one_week_ago").toLocalDate(),

                        rs.getDouble("one_month_ago_val"),
                        rs.getDouble("one_week_ago_val"),
                        rs.getDouble("one_year_ago_val"),
                        rs.getDouble("previous_day_val"),

                        rs.getString("chart_365d_path"),
                        rs.getString("chart_30d_path"),
                        rs.getString("chart_today_path")
                );

                indexDataList.add(data);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return indexDataList;
    }
}
