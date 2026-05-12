package az.test.shape;

public class Rectangle implements Shape{
    private int en;
    private int uzunluq;

    public Rectangle(int en,int uzunluq) {
        this.en = en;
        this.uzunluq=uzunluq;
    }

    public int getEn() {
        return en;
    }

    public void setEn(int en) {
        this.en = en;
    }

    public int getUzunluq() {
        return uzunluq;
    }

    public void setUzunluq(int uzunluq) {
        this.uzunluq = uzunluq;
    }

    @Override
    public double getArea() {
        return 0;
    }

    @Override
    public void draw() {

    }
}
