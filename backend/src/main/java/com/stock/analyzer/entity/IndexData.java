package com.stock.analyzer.entity;

import java.time.LocalDate;

public class IndexData {

    private int id;
    private LocalDate date;
    private String key;
    private String index;
    private String indexSymbol;

    private double lastVal;
    private double variation;
    private double percentChange;
    private double openVal;
    private double highVal;
    private double lowVal;
    private double previousClose;
    private double yearHigh;
    private double yearLow;
    private double indicativeClose;
    private double pe;
    private double pb;
    private double dy;

    private long declines;
    private long advances;
    private long unchanged;

    private double perChange365d;
    private double perChange30d;

    private LocalDate date365dAgo;
    private LocalDate date30dAgo;
    private LocalDate previousDay;
    private LocalDate oneWeekAgo;

    private double oneMonthAgoVal;
    private double oneWeekAgoVal;
    private double oneYearAgoVal;
    private double previousDayVal;

    private String chart365dPath;
    private String chart30dPath;
    private String chartTodayPath;

    public IndexData(int id, LocalDate date, String key, String index, String indexSymbol, double lastVal, double variation, double percentChange, double openVal, double highVal, double lowVal, double previousClose, double yearHigh, double yearLow, double indicativeClose, double pe, double pb, double dy, long declines, long advances, long unchanged, double perChange365d, double perChange30d, LocalDate date365dAgo, LocalDate date30dAgo, LocalDate previousDay, LocalDate oneWeekAgo, double oneMonthAgoVal, double oneWeekAgoVal, double oneYearAgoVal, double previousDayVal, String chart365dPath, String chart30dPath, String chartTodayPath) {
        this.id = id;
        this.date = date;
        this.key = key;
        this.index = index;
        this.indexSymbol = indexSymbol;
        this.lastVal = lastVal;
        this.variation = variation;
        this.percentChange = percentChange;
        this.openVal = openVal;
        this.highVal = highVal;
        this.lowVal = lowVal;
        this.previousClose = previousClose;
        this.yearHigh = yearHigh;
        this.yearLow = yearLow;
        this.indicativeClose = indicativeClose;
        this.pe = pe;
        this.pb = pb;
        this.dy = dy;
        this.declines = declines;
        this.advances = advances;
        this.unchanged = unchanged;
        this.perChange365d = perChange365d;
        this.perChange30d = perChange30d;
        this.date365dAgo = date365dAgo;
        this.date30dAgo = date30dAgo;
        this.previousDay = previousDay;
        this.oneWeekAgo = oneWeekAgo;
        this.oneMonthAgoVal = oneMonthAgoVal;
        this.oneWeekAgoVal = oneWeekAgoVal;
        this.oneYearAgoVal = oneYearAgoVal;
        this.previousDayVal = previousDayVal;
        this.chart365dPath = chart365dPath;
        this.chart30dPath = chart30dPath;
        this.chartTodayPath = chartTodayPath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getIndexSymbol() {
        return indexSymbol;
    }

    public void setIndexSymbol(String indexSymbol) {
        this.indexSymbol = indexSymbol;
    }

    public double getVariation() {
        return variation;
    }

    public void setVariation(double variation) {
        this.variation = variation;
    }

    public double getPercentChange() {
        return percentChange;
    }

    public void setPercentChange(double percentChange) {
        this.percentChange = percentChange;
    }

    public double getLastVal() {
        return lastVal;
    }

    public void setLastVal(double lastVal) {
        this.lastVal = lastVal;
    }

    public double getOpenVal() {
        return openVal;
    }

    public void setOpenVal(double openVal) {
        this.openVal = openVal;
    }

    public double getHighVal() {
        return highVal;
    }

    public void setHighVal(double highVal) {
        this.highVal = highVal;
    }

    public double getLowVal() {
        return lowVal;
    }

    public void setLowVal(double lowVal) {
        this.lowVal = lowVal;
    }

    public double getPreviousClose() {
        return previousClose;
    }

    public void setPreviousClose(double previousClose) {
        this.previousClose = previousClose;
    }

    public double getYearHigh() {
        return yearHigh;
    }

    public void setYearHigh(double yearHigh) {
        this.yearHigh = yearHigh;
    }

    public double getYearLow() {
        return yearLow;
    }

    public void setYearLow(double yearLow) {
        this.yearLow = yearLow;
    }

    public double getIndicativeClose() {
        return indicativeClose;
    }

    public void setIndicativeClose(double indicativeClose) {
        this.indicativeClose = indicativeClose;
    }

    public double getPe() {
        return pe;
    }

    public void setPe(double pe) {
        this.pe = pe;
    }

    public double getPb() {
        return pb;
    }

    public void setPb(double pb) {
        this.pb = pb;
    }

    public double getDy() {
        return dy;
    }

    public void setDy(double dy) {
        this.dy = dy;
    }

    public long getDeclines() {
        return declines;
    }

    public void setDeclines(long declines) {
        this.declines = declines;
    }

    public long getAdvances() {
        return advances;
    }

    public void setAdvances(long advances) {
        this.advances = advances;
    }

    public long getUnchanged() {
        return unchanged;
    }

    public void setUnchanged(long unchanged) {
        this.unchanged = unchanged;
    }

    public double getPerChange365d() {
        return perChange365d;
    }

    public void setPerChange365d(double perChange365d) {
        this.perChange365d = perChange365d;
    }

    public double getPerChange30d() {
        return perChange30d;
    }

    public void setPerChange30d(double perChange30d) {
        this.perChange30d = perChange30d;
    }

    public LocalDate getDate365dAgo() {
        return date365dAgo;
    }

    public void setDate365dAgo(LocalDate date365dAgo) {
        this.date365dAgo = date365dAgo;
    }

    public LocalDate getDate30dAgo() {
        return date30dAgo;
    }

    public void setDate30dAgo(LocalDate date30dAgo) {
        this.date30dAgo = date30dAgo;
    }

    public LocalDate getPreviousDay() {
        return previousDay;
    }

    public void setPreviousDay(LocalDate previousDay) {
        this.previousDay = previousDay;
    }

    public LocalDate getOneWeekAgo() {
        return oneWeekAgo;
    }

    public void setOneWeekAgo(LocalDate oneWeekAgo) {
        this.oneWeekAgo = oneWeekAgo;
    }

    public double getOneMonthAgoVal() {
        return oneMonthAgoVal;
    }

    public void setOneMonthAgoVal(double oneMonthAgoVal) {
        this.oneMonthAgoVal = oneMonthAgoVal;
    }

    public double getOneWeekAgoVal() {
        return oneWeekAgoVal;
    }

    public void setOneWeekAgoVal(double oneWeekAgoVal) {
        this.oneWeekAgoVal = oneWeekAgoVal;
    }

    public double getOneYearAgoVal() {
        return oneYearAgoVal;
    }

    public void setOneYearAgoVal(double oneYearAgoVal) {
        this.oneYearAgoVal = oneYearAgoVal;
    }

    public double getPreviousDayVal() {
        return previousDayVal;
    }

    public void setPreviousDayVal(double previousDayVal) {
        this.previousDayVal = previousDayVal;
    }

    public String getChart365dPath() {
        return chart365dPath;
    }

    public void setChart365dPath(String chart365dPath) {
        this.chart365dPath = chart365dPath;
    }

    public String getChart30dPath() {
        return chart30dPath;
    }

    public void setChart30dPath(String chart30dPath) {
        this.chart30dPath = chart30dPath;
    }

    public String getChartTodayPath() {
        return chartTodayPath;
    }

    public void setChartTodayPath(String chartTodayPath) {
        this.chartTodayPath = chartTodayPath;
    }
}
