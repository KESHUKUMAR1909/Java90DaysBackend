package org.example;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {

        Student st = new Student();
        Course course = new FullStack();
        st.setCourse(course);
        st.start();
    }
}
