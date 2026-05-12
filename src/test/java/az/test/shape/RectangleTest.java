package az.test.shape;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    @BeforeEach
    void test(){
        System.out.println("test merhelesi basladi");
    }

    @Test
    void normal() {

        Rectangle rectangle = new Rectangle(5,4);

        double result = rectangle.getArea();

        assertEquals(20, result);
    }

    @Test
    void enUzunluq() {

        Rectangle rectangle = new Rectangle(0,0);

        double result = rectangle.getArea();

        assertEquals(0, result);
    }
}