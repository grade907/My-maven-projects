package com.Tech.TestingMobileApp;

import com.Tech.Applications.*;

import com.Tech.Applications.Fruits.JavaCycle;

import com.Tech.Applications.Fruits.MathLogics;

import com.Tech.Applications.Fruits.TestingIntegers;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.params.ParameterizedTest;

import org.junit.jupiter.params.provider.*;

public class FruitsTest{

    @Test

    public void runArrayTest(){

        String name[] = {"John", "Paul", "Sam", "Garry", "Ethan"};

        String user[] = {"John", "Paul", "Sam", "Garry", "Ethan"};

        assertArrayEquals(user, name);
    }

     Fruits item = new Fruits();

    @Test

    public void execArrayTest2(){

        String fruitList[] = {"Apple", "Pineapple", "Guava", "Orange", "Mango", "Rapsberry"};

        assertArrayEquals(fruitList,item.arr(new String[]{"Apple", "Pineapple", "Guava", "Orange", "Mango", "Rapsberry"}));
    }

    @Test

    public void execArrayTest3(){

    int price[] = new int[8];

    price[0] = 200;

    price[1] = 100;

    price[2] = 70;

    price[3] = 89;

    price[4] = 80;

    price[5] = 76;

    price[6] = 200;

    price[7] = 170;

    assertArrayEquals(price, item.cost(new int[]{200, 100, 70, 89, 80, 76, 200, 170}));

    }


    @Test

    public void testingOutput(){

       String str = null;

        String v = null;

       try
       {

      v = str.toUpperCase();

       }catch(NullPointerException e){

        System.out.println("You cannot use a string method on null. check the bellow example:");

        String str2 = "Java";

        String v2 = str2.toUpperCase();

        System.out.println(v2);
       }
       catch(Exception e){

           System.out.println("Error: " + e);
       }

    //    fail("Test failed because exception from the unit is handled.");

       System.out.println(v);

    }

    Fruits d = new Fruits();

    @Test
    public void runColourTest(){

       assertThrows(ArrayIndexOutOfBoundsException.class, () -> d.colour());
    }

    @Test 

    public void checkUnitPerformance(){

        assertTimeout(Duration.ofMillis(20), () -> d.value());
    }

    @Test

    public void checkUnitPerformance2(){

        assertTimeout(Duration.ofSeconds(10), () -> d.programmingLang());
    }



    @Nested

    public class JavaCycleTest{
      
        Fruits list;

         Fruits.JavaCycle list2;

        @BeforeAll

        public static void execute_Test(){

            System.out.println("Database connection is initialized & exxecuting");
        }

        @BeforeEach

        public void execute(){
       
        list = new Fruits();

        list2 = list.new JavaCycle();

        System.out.println("Running.");

        }

        @Test

        public void runTest1(){

            assertEquals( "Encapsulation, abstraction, polymorphism, interface", list2. javaOppsConcepts("Encapsulation, abstraction, polymorphism, interface"), () -> "Error: Test failed both expected & actual result do not match.");

            System.out.println("Test 1");
        }

        @Test

        public void runTest2(){

          assertTimeout(Duration.ofMillis(80), () -> list2.progLangSpeedRanking(2));

            System.out.println("Test 2");
        }

        @Test

        public void runTest3(){

            assertNotEquals("Java Development kit is essential tool needed to run java on your machine.",list2.javaInstallerKit("JDK"), () -> "Error: Test failed as the expected & actual both match.");

            System.out.println("Test 3");
        }

        @AfterEach

        public void runTest4(){

            System.out.println("Closing resource.");
        }

        @AfterAll

        public static void execute_Test2(){

            System.out.println("Closing resources & avoiding data leaking.");
        } 


    }

    @Nested

    @TestInstance(TestInstance.Lifecycle.PER_CLASS)

    public class MathLogicsTest{

        public MathLogicsTest(){

            System.out.println("Constructor is internally created by test runners.");
        }

        Fruits d = new Fruits();
        
        Fruits.MathLogics d2;

        @BeforeAll

        public void execTest0(){

            System.out.println("Msg:200 Database connection is integrated and connected successfully.");
        }

        @BeforeEach

        public void runTopTest(){

         d2 = d.new MathLogics();

         System.out.println("Running this before the @test and connecting to hibernate db.");
        }

        @Test

        @DisplayName("Operation on HemisphereCsa.")
        public void runHemisphereCsaTest(){

        assertEquals(31400, d2.hemisphereCsa(100, 50), () -> "Error: Test failed not equals to each other.");

        System.out.println("Test_1");

        }

        @Test

        @DisplayName("Operation on volume of Hemisphere.")

        public void runVolumeOfHemisphereTest(){

            assertTrue(d2.volumeOfHemisphere(100, 50));
  
          System.out.println("Test_2");
        }

        @Test

        @DisplayName("Cubiod Test csa.")

        public void runCubiodTsaTest(){

         assertTimeout(Duration.ofSeconds(30), () -> d2.cubiodTsa(100, 50, 100));

         System.out.println("Test_3");
        }

        @Test

        @DisplayName("Operation on volune of a cubiod.")
        public void runVolumOfCubiodTest(){
          
            assertNotEquals(1000000, d2.volumeOfCubiod(100, 50, 100), () -> "Error: Test failed as the both params are equal.");
            
          System.out.println("Test_4");
        }

        @AfterEach

        public void runEndTest(){

            System.out.println("Msg: 200 Resource is closed.");
        }

        @AfterAll

        public void endTest(){

            System.out.println("The resources are successfully closed to avoid data leakage & security breach or access to userData.");
        }

    }

    @Nested

    public class TestingIntegers{

        Fruits fr = new Fruits();

        Fruits.TestingIntegers fr2 = fr.new TestingIntegers();

        @ParameterizedTest
        @ValueSource(ints = {12, 20, 30, 40, 80, 18})
        public void runIntTest(int n){
        
        assertTrue(fr2.nums(10) < n);

        } 

        @ParameterizedTest

        @ValueSource(ints = {1, 2, 3, 4, 5, 6} )

        public void runParamTest(int nums){

            assertFalse(fr2.nums2(1) > nums);
        }

        @ParameterizedTest

        @ValueSource(strings = {"Java", "Phyton", "Php", "Rust", "Goolang", "Kotlin", "Groovy"})

        public void runFavoriteLangTest(String progLang){

        String len = fr2.favoriteLang("Assembly");

        assertFalse(len == progLang);

        }
     
        @CsvSource({
            "1,2,3",
            "4,5,6",
            "7,8,9"
        })

        public void params(int num1, int num2, int outPut){

          assertEquals(outPut, num1 + num2);
        }

        @ParameterizedTest

        @ValueSource(strings = {"Java", "Phyton", "Rust", "Angular", "Kotlin"})

        public void testStrings(String progLang){

            Fruits list = new Fruits();

            Fruits.TestingIntegers obj = list.new TestingIntegers();

            String str = obj.favoriteLang("Javascript");

            assertFalse(str == progLang);
        }

     
    }
 
    @Nested
    public class EndTest{
           @CsvSource({
            "Red, Blue, Dark",
            "Green, Yellow, Pink",
            "Tomato, Grey, Indigo"
        })
       
        public void runStringTest(String col1, String col2, String col3){

            assertTrue(col3.length() >= col1.length() + col2.length());

            System.out.println("Csv test.");
        }

    }
}