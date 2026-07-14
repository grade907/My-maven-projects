package com.Tech.TestingMobileApp;

import com.Tech.Applications.*;

import com.Tech.Applications.MathShapes.MathShapes2;

import com.Tech.Applications.MathShapes.*;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MathShapesTest {

 MathShapes obj = new MathShapes();

    @Test

    public void executeTest1(){

     assertEquals(25, obj.areaOfSquare(5), "Test failed due to wrong expected output.");
        
    }

    @Test
    public void executeTest2(){

     assertEquals(64, obj.perimeterOfSquare(4), "Test failed due to wrong expected Result.");
    }

    // Running inner class test.

     MathShapes.MathShapes2 obj2 = obj.new MathShapes2();

     @Test
    public void execInnerTest1(){


      assertEquals(50, obj2.areaOfRectangle(10, 5), () -> "Wrong expected result check your unit.");
    }

    @Test
    public void execInnerTest2(){

    assertEquals(60, obj2.perimeterOfRectangle(20, 10), () -> "Error: test failed due to wrong expected result.");


    }

    // Running math expression test.

    MathShapes.MathExpression obj3 = obj.new MathExpression();

    @Test
    public void runTest5(){

    assertNotEquals(100, obj3.perimeterOfTriangle(10, 10, 10), () -> "Error: test failed as expected result match with actual unit result.");
    }

    @Test

    public void runTest6(){

    assertTrue(obj3.cirOfCircle(100), () -> "Error: Test failed. Due to not returing true."); 

    }

    @Test
    public void runTest7(){

        assertFalse(obj3.areaOfCircle(20));
    }

  //  Creating userProducts object

    MathShapes.UserProducts obj4 = obj.new Dior();

    @Test

    public void execTest8(){

      assertNull(obj4.productsBrand(null));
    }

    @Test

    public void exectTest9(){

      assertNull(obj4.productSize(null));
    }

    @Test

    public void clone_RunTest(){

      assertNotNull(obj4.productsBrand("Dior"));
    }

    @Test
    public void clone_RunTest2(){

      assertNotNull(obj4.productSize("Size 30"));
    }

}
