package com.stock.analyzer.entity;

import java.util.Date;

public class CompanyData {
    private int id;
    private Date date;
    private String series;
    private double open;
    private double high;
    private double low;
    private double prevClose;
    private double ltp;
    private double close;
    private double vwap;
    private double fiftyTwoWeekHigh;
    private double fiftyTwoWeekLow;
    private long volume;
    private double value;
    private int noOfTrades;

    public CompanyData(int id, Date date, String series, double open, double high, double low, double prevClose, double ltp, double close, double vwap, double fiftyTwoWeekHigh, double fiftyTwoWeekLow, long volume, double value, int noOfTrades) {
        this.id = id;
        this.date = date;
        this.series = series;
        this.open = open;
        this.high = high;
        this.low = low;
        this.prevClose = prevClose;
        this.ltp = ltp;
        this.close = close;
        this.vwap = vwap;
        this.fiftyTwoWeekHigh = fiftyTwoWeekHigh;
        this.fiftyTwoWeekLow = fiftyTwoWeekLow;
        this.volume = volume;
        this.value = value;
        this.noOfTrades = noOfTrades;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public double getOpen() {
        return open;
    }

    public void setOpen(double open) {
        this.open = open;
    }

    public double getHigh() {
        return high;
    }

    public void setHigh(double high) {
        this.high = high;
    }

    public double getLow() {
        return low;
    }

    public void setLow(double low) {
        this.low = low;
    }

    public double getPrevClose() {
        return prevClose;
    }

    public void setPrevClose(double prevClose) {
        this.prevClose = prevClose;
    }

    public double getLtp() {
        return ltp;
    }

    public void setLtp(double ltp) {
        this.ltp = ltp;
    }

    public double getClose() {
        return close;
    }

    public void setClose(double close) {
        this.close = close;
    }

    public double getVwap() {
        return vwap;
    }

    public void setVwap(double vwap) {
        this.vwap = vwap;
    }

    public double getFiftyTwoWeekHigh() {
        return fiftyTwoWeekHigh;
    }

    public void setFiftyTwoWeekHigh(double fiftyTwoWeekHigh) {
        this.fiftyTwoWeekHigh = fiftyTwoWeekHigh;
    }

    public double getFiftyTwoWeekLow() {
        return fiftyTwoWeekLow;
    }

    public void setFiftyTwoWeekLow(double fiftyTwoWeekLow) {
        this.fiftyTwoWeekLow = fiftyTwoWeekLow;
    }

    public long getVolume() {
        return volume;
    }

    public void setVolume(long volume) {
        this.volume = volume;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public int getNoOfTrades() {
        return noOfTrades;
    }

    public void setNoOfTrades(int noOfTrades) {
        this.noOfTrades = noOfTrades;
    }
}
