package org.example;

public class student {
     private Course course;// just Course type variable not Object
    //By setter method
    public void setCourse(Course course) {//setter method to inject Dependency of course object indirectly
        this.course = course;
    }
    //By constructor

    public student() {
    }

    public student(Course course) {
        this.course = course;
    }

    public void start(){
    int start=course.enroll();
    if(start>0){
        System.out.println("you have Enrolled Successfully to  : "+ course);
          }
      }
}
