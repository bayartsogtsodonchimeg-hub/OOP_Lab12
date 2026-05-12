package com.example.c_daalgawar;
class Student implements Cloneable {

    protected String name;
    protected String grade;

    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void showInfo() {
        System.out.println(name + " " + grade);
    }
}