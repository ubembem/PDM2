package com.pdm2.navdrawer10022026.util;

import android.util.Log;
import com.pdm2.navdrawer10022026.model.Student;
import java.util.List;

public class CalcularMedia {
    public static float calcularMediaGeralTurma(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0f;
        }

        float total = 0f;
        int count = 0;

        for (Student s : students) {
            List<Float> notas = s.getNotas();
            if (notas != null && !notas.isEmpty()) {
                for (Float nota : notas) {
                    total += nota;
                    count++;
                }
            }
        }
        Log.i("Media", "Total: " + total + " Count: " + count);

        if (count > 0){
            return total / count;
        }else{
            return 0f;
        }
    }
}
