package exceptions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Example1 {
	    public static void main(String[] args) {
	        try {
	            FileReader file = new FileReader("file.txt"); // May throw FileNotFoundException
	            BufferedReader reader = new BufferedReader(file);
	            System.out.println(reader.readLine());
	            reader.close();
	        } catch (IOException e) {
	            System.out.println("File not found or unable to read the file.");
	            System.out.println(e);
	        }
	    }
	}
