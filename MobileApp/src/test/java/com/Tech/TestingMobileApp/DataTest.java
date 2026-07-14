package com.Tech.TestingMobileApp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.Tech.Applications.*;
public class DataTest {

    @Test
  public void runTest(){

    Data obj = new Data();

    Data.Brand obj2 = obj.new Brand();

    assertEquals("This is a clothing brand", obj2.brandInfo());

  }
    
}
