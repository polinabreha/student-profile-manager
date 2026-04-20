package com.pluralsight;

public class Student {
    private String name;
    private int studentId;
    private double gpa;
    private boolean isEnrolled;

    public int getCourseCount() {
        return courseCount;
    }

    private int courseCount;


    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isEnrolled() {
        return isEnrolled;
    }

    public Student(String name, int studentId){
        this.name = name;
        this.studentId = studentId;
        this.gpa = 0.0;
        this.isEnrolled = false;
        this.courseCount = 0;
    }

    public void enroll(){
        this.isEnrolled = true;
    }
    public void withdraw(){
        this.isEnrolled = false;
    }

    public void updateGpa(double newGpa){
        this.gpa = newGpa;
    }

    public void addCourse(){
        this.courseCount++;
    }
    public void dropCourse(){
        if (courseCount > 0) {
            courseCount--;
        }
    }

    public String getProfile(){
        return "\t Student information:  " +
                "\n1. " + this.name +
                "\n2. Id: " + this.studentId +
                "\n3. GPA: " + this.gpa +
                "\n4. Enrolled: " + this.isEnrolled +
                "\n5. Courses: " + this.courseCount ;
    }










}
