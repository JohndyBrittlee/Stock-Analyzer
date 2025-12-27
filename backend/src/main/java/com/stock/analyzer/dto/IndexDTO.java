package com.stock.analyzer.dto;

public class IndexDTO {
    private int id;
    private String index;

    public IndexDTO() {
    }

    public IndexDTO(int id, String index) {
        this.id = id;
        this.index = index;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }
}
