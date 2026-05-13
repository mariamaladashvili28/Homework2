package org.example;

public class Task6 {
    void studentInfo(int[] age) {
        for (int i = 0; i < age.length; i++) {
            System.out.println("My age is " + age[i]);
        }
    }

    void studentInfo(String[] name) {
        for (int i = 0; i < name.length; i++) {
            System.out.println("My name is " + name[i]);
        }
    }

    public static void main(String[] args) {
        Task6 newStudent = new Task6();
        newStudent.studentInfo(new int[]{15, 20, 25, 30});
        newStudent.studentInfo(new String[]{"Anna", "Mariam", "Teo","Beqa"});

    }

}












