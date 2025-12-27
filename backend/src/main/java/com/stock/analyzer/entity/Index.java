package com.stock.analyzer.entity;

public class Index {
    private int id;
    private String index;

    public Index() {
    }

    public Index(int id, String index) {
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
