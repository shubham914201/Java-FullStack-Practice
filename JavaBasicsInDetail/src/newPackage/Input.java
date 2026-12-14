package newPackage;

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the roll number: ");
        int rollNo=sc.nextInt();
        System.out.println("Your roll no is "+rollNo);
        
        sc.nextLine();

        System.out.println("Enter your name: ");
        String name=sc.nextLine();
        System.out.println("Your name is "+ name);

        System.out.println("Enter your marks: ");
        float marks=sc.nextFloat();
        System.out.println("your marks is "+marks);

    }
}
