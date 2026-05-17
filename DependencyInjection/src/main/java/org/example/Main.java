package org.example;

public class Main {
    public static void main(String[] args) {
        student s=new student();
        Course course=new DSAcourse();
         s.setCourse(course);
        s.start();

        //Course course=new JavaDev();
        //student st=new student(course);
        //st.start() ;

       // student s = new student();
       // s.course=new JavaDev(); //directly Assigning values to variable of Student class
       // s.start();

    }
}
