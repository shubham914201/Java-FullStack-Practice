package newPackage;
import java.util.Scanner;
public class TypeCasting{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
       /*  float num= sc.nextFloat();
        System.out.println(num); */
         
       /*  TypeCasting */
       int num = (int)67.56f;
       System.out.println(num);

       /* Automatic type promotion in expression*/
      /*  int a = 257;
       byte b=(byte)(a); */
       /* System.out.println(b); 257%256 = 1
 */
         /*  byte a =40;
          byte b =50;
          byte c =100;
          int d = (a*b)/c;   

          System.out.println(d); */

          int numb = 'a';
          System.out.println(numb);
          System.out.println("नमस्ते");
          System.out.println("你好");

           System.out.println(12+78.123);

           byte b = 42;
           char c = 'a';
           short s = 1024;
           int i =  50000;
           float f =  5.67f;
           double d = 0.1234;
           double result =(f*b)+(i/c) - (d*s);
          System.out.println((f*b)+" "+(i/c)+" "+(d*s));
          System.out.println(result);

    }
}