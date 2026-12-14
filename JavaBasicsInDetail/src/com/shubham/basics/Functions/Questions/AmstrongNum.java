package com.shubham.basics.Functions.Questions;
import java.util.Scanner;
public class AmstrongNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt(); int num1=num;
        int sum=0;int rem=0;
        while(num>0){
        rem=num%10;
        sum+=rem*rem*rem;
        num=num/10;
        }
        if(sum==num1){
            System.out.println(num1+" is an amstrong number");
        }
        else{
            System.out.println(num1+" is not an amstrong number ");
        }
    }
}
