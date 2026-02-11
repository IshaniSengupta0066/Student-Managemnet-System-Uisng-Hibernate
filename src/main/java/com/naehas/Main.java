package com.naehas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Insert  2.Fetch  3.Update  4.Delete  5.Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    Student s = new Student();
                    sc.nextLine();
                    System.out.print("Name: ");
                    s.setName(sc.nextLine());
                    System.out.print("Age: ");
                    s.setAge(sc.nextInt());
                    dao.saveStudent(s);
                    break;

                case 2:
                    System.out.print("ID: ");
                    System.out.println(dao.getStudentById(sc.nextInt()));
                    break;

                case 3:
                    System.out.print("ID: ");
                    Student u = dao.getStudentById(sc.nextInt());
                    if (u != null) {
                        sc.nextLine();
                        System.out.print("New Name: ");
                        u.setName(sc.nextLine());
                        System.out.print("New Age: ");
                        u.setAge(sc.nextInt());
                        dao.updateStudent(u);
                    }
                    break;

                case 4:
                    System.out.print("ID: ");
                    dao.deleteStudentById(sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
