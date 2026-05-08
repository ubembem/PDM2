package com.pdm2.prova2treino1.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Info {

    @SerializedName("count")
    @Expose
    private Integer count;
    @SerializedName("totalPages")
    @Expose
    private Integer totalPages;
    @SerializedName("previousPage")
    @Expose
    private Object previousPage;
    @SerializedName("nextPage")
    @Expose
    private String nextPage;

    /**
     * No args constructor for use in serialization
     *
     */
    public Info() {
    }

    public Info(Integer count, Integer totalPages, Object previousPage, String nextPage) {
        super();
        this.count = count;
        this.totalPages = totalPages;
        this.previousPage = previousPage;
        this.nextPage = nextPage;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Object getPreviousPage() {
        return previousPage;
    }

    public void setPreviousPage(Object previousPage) {
        this.previousPage = previousPage;
    }

    public String getNextPage() {
        return nextPage;
    }

    public void setNextPage(String nextPage) {
        this.nextPage = nextPage;
    }

}
