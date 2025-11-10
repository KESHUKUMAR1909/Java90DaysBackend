package org.example;

public class Student {


    private Course course;
    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void start() {
        int id = course.enroll();
        if (id >= 1) {
            System.out.println("journey started...");
        } else {
            System.out.println("Payment failed...");
        }
    }
}
