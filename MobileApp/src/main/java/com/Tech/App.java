package com.Tech;

import com.Tech.Applications.*;

import com.Tech.Applications.MathShapes.UserProducts;

import com.Tech.Applications.Fruits.JavaCycle;

import com.Tech.Applications.Fruits.MathLogics;

import com.Tech.Applications.MathShapes.Dior;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

      Data file = new Data();

      Data.Brand file2 = file.new Brand();

      file2.brandInfo();

      // Creating object of class: MathShapes

      MathShapes shape = new MathShapes();

      MathShapes.UserProducts obj = shape.new Dior();

      String str = obj.productsBrand("Dior");

      String str2 = obj.productSize("Size 30");

      System.out.println(str);

      System.out.println(str2);

      Fruits obj2 = new Fruits();

      String item[] = obj2.arr(new String[]{
        "Apple",
        "Tomato",
        "Guava",
        "Orange",
        "Carrot"

      });

      for(String list : item)

        System.out.println(list);
    
      Fruits obj3 = new Fruits();

      int v = obj3.data();

      System.out.println(v);

      // String s[] = obj3.colour();

        // System.out.println(s);
     
        int r[] = obj3.value();

        System.out.println(r);

        String arr[] = obj3.programmingLang();

        for(String s : arr)

          System.out.println(s);

        //Java class life-cycle

        Fruits obj4 = new Fruits();

        Fruits.JavaCycle obj5 = obj4.new JavaCycle();

        Fruits.JavaCycle obj6 =  obj4.new JavaCycle();

        Fruits.JavaCycle obj7 =  obj4.new JavaCycle();
        
        Fruits.JavaCycle obj8 =  obj4.new JavaCycle();

        Fruits.JavaCycle.langRanking();

        obj8.roleOfJvm();

        System.out.println(obj5 + "\n" + obj6 + "\n" + obj7 + "\n" + obj8);

        Fruits.MathLogics nums = obj4.new MathLogics();

        int d = nums.hemisphereCsa(100, 50);

        boolean exp = nums.volumeOfHemisphere(100, 50);

        System.out.println(d + "\n" + exp);
        
     



        
    }
}
