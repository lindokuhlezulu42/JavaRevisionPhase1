
package javarevisionphase1;

public class JavaRevisionPhase1 
{

    public static void main(String[] args) 
    {
    String name = "Lindokuhle";
    int mark1=40, mark2=90, mark3=50;
   
    int sum = mark1 + mark2 + mark3;
    double average = sum/3.0;
     
    System.out.println("My name is "+ name);
    System.out.println("The average is "+ average);

    if(average>50)
    {
        System.out.println("pass");
    }
       
   else
    {
        System.out.println("failed");
    }
    }
    
}
