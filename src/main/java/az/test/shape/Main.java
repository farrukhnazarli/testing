package az.test.shape;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Shape shapes[]= new Shape[3];
        Scanner sc=new Scanner(System.in);
        while (true){
            System.out.println("1-Daire 2-Ucbucaq 3-Duzbucaqli 4- exit");
            switch (sc.nextInt()){
                case 1:
                    Circle circle=new Circle(sc.nextInt());
                    shapes[0]=circle;
                    if(circle.getRadius()>0){
                        System.out.println(circle.getArea());
                        circle.draw();
                        break;
                    }else {
                        try {
                            throw new InvalidCircleException("Sehv daxil etdiniz");
                        }catch(InvalidCircleException invalidCircleException){
                            System.out.println(invalidCircleException.getMessage());
                            break;
                        }
                    }
                    case 2:
                        Rectangle rectangle=new Rectangle(sc.nextInt(),sc.nextInt());
                        shapes[0]=rectangle;
                        if(rectangle.getEn()>0 || rectangle.getUzunluq()>0){
                            System.out.println(rectangle.getArea());
                            rectangle.draw();
                            break;
                        }else {
                            try {
                                throw new InvalidRectangleException("Sehv daxil etdiniz");
                            }catch(InvalidRectangleException invalidCircleException){
                                System.out.println(invalidCircleException.getMessage());
                                break;
                            }
                        }
                case 3:
                    Triangle triangle=new Triangle(sc.nextInt(),sc.nextInt(), sc.nextInt());
                    shapes[0]=triangle;
                    if((triangle.getA()+ triangle.getB())> triangle.getC()){
                        System.out.println(triangle.getArea());
                        triangle.draw();
                        break;
                    }else {
                        try {
                            throw new InvalidRectangleException("Sehv daxil etdiniz");
                        }catch(InvalidRectangleException invalidCircleException){
                            System.out.println(invalidCircleException.getMessage());
                            break;
                        }
                    }
                case 4:
                    return;

            }
        }
    }
}
