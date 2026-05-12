package com.example.c_daalgawar;
public class Main {
    public static void main(String[] args)
            throws CloneNotSupportedException {

        UnderGraduateStudent s1 =
                new UnderGraduateStudent("Bat");

        UnderGraduateStudent s2 =
                (UnderGraduateStudent)s1.clone();

        s2.name = "Saraa";

        s1.showInfo();
        s2.showInfo();
    }
}