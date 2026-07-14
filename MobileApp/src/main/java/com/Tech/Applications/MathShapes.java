package com.Tech.Applications;

public class MathShapes {

public int areaOfSquare(int area){

    return area * area;

}

public int perimeterOfSquare(int area){

    return 4 * area * area;
}

public class MathShapes2{

    public int areaOfRectangle(int l, int b){

        return l * b;

    }

    public int perimeterOfRectangle(int l, int b){

        return 2 *(l + b);
    }
}

public class MathExpression{

    public int areaOfTriangle(int b, int h){

        return 1 / 2 * (b * h);
    }

    public int perimeterOfTriangle(int a, int b, int c){

        return a + b + c;
    }

    public boolean cirOfCircle(int radius){

     boolean result = 2 * 3.14 * radius * radius == 62800.0 ? true : false;

     return result;

    }

    public boolean areaOfCircle(int rad){

      double exp = 3.14 * rad * rad;

      if (exp == 31400.0)

        return true;

     else 

        return false;
    }
}



public interface UserProducts{

    String productsName = "Men's Tshirt";

    int cost = 300;

    String productsType = "Male";

     String productsBrand(String brandName);

    public  String productSize(String size);
  
    }

     public class Dior implements UserProducts{

     String location;

     String collections;

     @Override

    public String productsBrand(String brandName){

        return brandName;
    }

    @Override

    public String productSize(String size){

        return size;
    }
     

    
}

 
} 
