package com.ayush.JavaCodes.OOPS;

public class classes {
        public void main(String[] args) {
            //Store 5 roll nos
            int[] arr = new int[5];

            //Store 5  names
            String[] names = new String[5];

            //Store data of 5 students : {roll n0 , names , marks}
            int[] r = new int[5];
            String[] n = new String[5];
            int[] f = new int[5];
            //The above defines one property of any student but not the entire student alone.
            // We use class to create our own data type.
            Student[] students = new Student[5];

            Student Ayush; // Declaring the reference to an object. Object is not yet created.
            Student Shrey = new Student();
            Shrey.rollno = 37;
            Shrey.name = "Shrey";
            Shrey.marks = 90.00f;

            System.out.println(Shrey);

        }

        class Student {
            int rollno;
            String name;
            float marks;
        }
}


