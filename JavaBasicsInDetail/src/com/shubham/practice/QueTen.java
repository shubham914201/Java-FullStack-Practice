package com.shubham.practice;
import java.lang.Math;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
public class QueTen {
    public static void main(String[] args) {
        System.out.println("1st random no "+Math.random());
        System.out.println("2nd random no "+Math.random());

        /* another method to find random number */
        int max=20,  min=10;
        double a=Math.random()*(max-min+1)+min;  // 0.234* (20-10)+10;
        System.out.println("random is: "+a);

        /* another method to find random no  */

        Random random =new Random();

        int x= random.nextInt(50);
        int y=random.nextInt(100);
        System.out.println(x+"\n"+y);

        double a1=random.nextDouble();
        double b1=random.nextDouble();
        System.out.println(a1+"\n"+b1);

        float a2=random.nextFloat();
        float b2=random.nextFloat();
        System.out.println(a2+"\n"+b2);
    
        boolean x1=random.nextBoolean();
        boolean y1=random.nextBoolean();  
        System.out.println(x1+"\n"+y1);

      int x3=ThreadLocalRandom.current().nextInt(1000,2000);
      double x4=ThreadLocalRandom.current().nextDouble();
      boolean x5=ThreadLocalRandom.current().nextBoolean();
      System.out.println(x3);
      System.out.println(x4);
      System.out.println(x5);
    }
}
