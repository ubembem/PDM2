package com.pdm2.prova1treino.model;

import androidx.annotation.NonNull;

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

    public Aluno(Integer number, String person, Integer count, List<List<String>> responses, List<String> solution) {
        super();
        this.number = number;
        this.person = person;
        this.count = count;
        this.responses = responses;
        this.solution = solution;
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

    public String getNumberString() {
        if (number != null){
            return number.toString();
        }
        return "";
    }
    public String getCountString()  {
        if(count != null){
            return count.toString();
        }
        return "";
    }

    public String getResponseString(){
        StringBuilder response = new StringBuilder();
        for(int i = 0; i < responses.size(); i++){
            for(int j = 0; j < responses.get(i).size(); j++){
                response.append(responses.get(i).get(j)).append(" ");
            }
            response.append("\n");
        }
        return response.toString();
    }

    public String getSolutionString(){
        StringBuilder solution = new StringBuilder();
        for(int i = 0; i < this.solution.size(); i++){
            solution.append(this.solution.get(i)).append(" ");
        }
        return solution.toString();
    }


    @NonNull
    @Override
    public String toString() {
        return "Aluno{" +
                "count=" + count +
                ", number=" + number +
                ", person='" + person + '\'' +
                ", responses=" + responses +
                ", solution=" + solution +
                '}';
    }
}
