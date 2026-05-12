package az.test.shape;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    @Test
    void normal() {

        Triangle triangle = new Triangle(3,4,5);

        assertEquals(0, triangle.getArea());
    }

    @Test
    void sehv() {

        assertThrows(InvalidTriangleException.class, () -> {

            Triangle triangle = new Triangle(1,2,10);

            if((triangle.getA() + triangle.getB()) <= triangle.getC()){
                throw new InvalidTriangleException("Sehv daxil etdiniz");
            }

        });
    }
}