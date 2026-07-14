package com.Tech.Applications;

public class Fruits {

    public String[] arr (String array[]){

        return array;
    }

    public int[] cost (int amt[]){

        return amt;
    }

    public int data(){

      int num = 10;

      int num2 = 0;

      int result = 0; 

      try{
      
      result = num / num2;

      }catch(ArithmeticException e){

        System.out.println("Error handled.");

      }catch(Exception e){

        System.out.println("Error:" + e);
      }

       System.out.println("Hello, Java");

      return result;


    }

    public String[] colour(){

     String brand[] = new String[6];

     brand[0] = "Dior";

     brand[1] = "Gucci";

     brand[2] = "Varsace";

     brand[3] = "Fendi";

     brand[4] = "Fenty";

     brand[5] = "Nike";

     brand[6] = "Addidas";

     for(String b : brand)

        System.out.println(b);
      
        return brand;
    }

    public int[] value(){

        int total = 0;

        int num[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        for(int n : num)

        total += n;

        System.out.println(total);

        return num;
    }

    public String[] programmingLang(){

        String stack[] = new String[7];

        stack[0] = "Java";

        stack[1] = "Phyton";

        stack[2] = "JavaScript";

        stack[3] = "Rust";

        stack[4] = "Goolang";

        stack[5] = "Assembly";

        stack[6] = "Php";

        for(String s : stack)

         System.out.println(s.toUpperCase());

         return stack;


    }

    // Basic java class life cycle.

  public class JavaCycle{

    static String langName;

    int yearOfRelease;

     String machineName;

    static{

      langName = "Java";

      System.out.println("Static block is loading.");
    }

    public JavaCycle(){

      langName = "Java";

      yearOfRelease = 1995;

      machineName = "Java virtual machine";

      System.out.println("Constructor is initalizing.");
    }

    public JavaCycle(String langName, int yearOfRelease, String machineName){

      this.langName = langName;

      this.yearOfRelease =  yearOfRelease;

      this.machineName = machineName;
    }

    public static void langRanking(){

      System.out.println("Java is ranked as the second best language.");
    }

    public void roleOfJvm(){

      System.out.println("The virtual machine makes Java platform independent irrespective of the os & hardware. ");
      
    }
   
    public String toString(){

      return "JavaCycle:[LangName:" + langName + "," +  "yearOfRelease: " + yearOfRelease  + "," + "machineName: " + machineName + "]";
    }

    public String javaOppsConcepts(String opps){

      return opps;
    }

    public int progLangSpeedRanking(int speed){

      return speed;
    }

    public String javaInstallerKit(String name){

      return "Before installing Java in your machine or harddrive you need " + name + " to enable you access JRE & JVM to compile & to run code.";
    }
    
  }  

  public class MathLogics{

    public int  hemisphereCsa(int radius, int height){

      double value = 2 * 3.14 * radius * height;

      return (int) value;
       
    }

    public boolean volumeOfHemisphere(int radius, int height){

      double value2  = (int) (2 / 3) * 3.14 * radius * radius * radius;

      int v = (int) value2;

      boolean exp = v == 0 ? true : false;

      return exp;
    }
  
  public int cubiodTsa(int lenght, int breath, int height ){

    return 2 * (lenght * breath + breath * height + height * lenght);
  }

  public int volumeOfCubiod(int lenght, int breath, int height){

    return lenght * breath * height;
  }

}

public class TestingIntegers{

  public int nums(int n){

    return n;
  }

  public int nums2(int n){

    return n;
  }

  public String favoriteLang(String name){

    return name;
  }
 public void greet(){

  System.out.println("Hello junit5.");
 }
  
}
}