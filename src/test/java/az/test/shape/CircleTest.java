package az.test.shape;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CircleTest {

    @Test
    void radius1() {
        Circle circle = new Circle(2);

        double result = circle.getArea();

        assertEquals(1, result);
    }

    @Test
    void radius0() {
        Circle circle = new Circle(0);

        double result = circle.getArea();

        assertEquals(0, result);
    }

    @Test
    void radiusMinus() {

        assertThrows(InvalidCircleException.class, () -> {

            Circle circle = new Circle(-5);

            if(circle.getRadius() < 0){
                throw new InvalidCircleException("Sehv daxil etdiniz");
            }

        });
    }
}