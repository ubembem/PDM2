package com.pdm2.navdrawer10022026.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import javax.annotation.processing.Generated;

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
