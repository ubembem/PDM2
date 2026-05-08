package com.pdm2.trabalho3.model;

import java.util.List;
import javax.annotation.processing.Generated;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Generated("jsonschema2pojo")
public class Estudantes {

    @SerializedName("students")
    @Expose
    private List<Student> students;

    /**
     * No args constructor for use in serialization
     *
     */
    public Estudantes() {
    }

    public Estudantes(List<Student> students) {
        super();
        this.students = students;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
