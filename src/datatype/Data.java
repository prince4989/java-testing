package datatype;

import java.util.Scanner;

public class Data {

    public static void main(String[] args) {
        byte a = 127;
        System.out.println("Value of the byte: " + a);

        float b = 10;
        System.out.println("Value of the float: " + b);
        long c = 97909878;
        System.out.println("value of the long "+c);
        int d = 1244555;
        System.out.println("value of the d "+d);
        double f = 123457098;
        System.out.println("value of the dounle");
        
        char cc ='h';
        System.out.println("value of the char "+cc);
        String hh ="nampf of thr ";
        System.out.println("value of the strubgf "+hh);//THIS IA A non primituve data type 
        
        boolean bb =true ;
        System.out.println("value of the boolean"+bb);//
        //now i need to get the value from the runtime i mean the from user
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value :");
        String iii = s.nextLine();
        System.out.println("the value of the string "+iii);
        System.out.println("enter the value :");
        byte m = s.nextByte();
        
        System.out.println("value of the byte:"+m);
        System.out.println("enter the value :");
        float v = s.nextFloat();
        System.out.println("the vakue of thefloat"+v);
        System.out.println("enter the value :");
        int g =s.nextInt();
        System.out.println("value of the int "+g);
        
        System.out.println("enter the value :");
        
       
        String ii= s.next();
        System.out.println("value of the string "+ii);
        
        
        
        
 //the super class of the java, base class of the java is object
        
        
        
        
        
    }
}
