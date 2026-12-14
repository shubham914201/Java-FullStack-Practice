package com.rc.main;

import java.util.Scanner;

import com.rc.dao.LaptopDao;
import com.rc.dto.Laptop;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        LaptopDao.createSession();

        int choice;

        do {

            System.out.println("\n1.Insert");
            System.out.println("2.Fetch");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("0.Exit");

            choice = sc.nextInt();

            switch(choice) {

            case 1:

                System.out.println("Enter Id");
                int id = sc.nextInt();

                System.out.println("Enter Brand");
                String brand = sc.next();

                System.out.println("Enter Price");
                double price = sc.nextDouble();

                LaptopDao.insertData(new Laptop(id,brand,price));

                break;

            case 2:

                LaptopDao.fetchAllData();

                break;

            case 3:

                System.out.println("Enter Id");
                id = sc.nextInt();

                System.out.println("Enter New Price");
                price = sc.nextDouble();

                LaptopDao.updateData(id, price);

                break;

            case 4:

                System.out.println("Enter Id");
                id = sc.nextInt();

                LaptopDao.deleteData(id);

                break;

            case 0:

                System.out.println("Thank You");

                break;

            default:

                System.out.println("Invalid Choice");
            }

        }while(choice!=0);

        LaptopDao.closeSession();
    }
}