package com.example.ulissesdasilvabembem.model;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Aluno {

    @SerializedName("number")
    @Expose
    private Integer number;
    @SerializedName("person")
    @Expose
    private String person;
    @SerializedName("count")
    @Expose
    private Integer count;
    @SerializedName("responses")
    @Expose
    private List<List<String>> responses;
    @SerializedName("solution")
    @Expose
    private List<String> solution;

    /**
     * No args constructor for use in serialization
     *
     */
    public Aluno() {
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public List<List<String>> getResponses() {
        return responses;
    }

    public void setResponses(List<List<String>> responses) {
        this.responses = responses;
    }

    public List<String> getSolution() {
        return solution;
    }

    public void setSolution(List<String> solution) {
        this.solution = solution;
    }

}