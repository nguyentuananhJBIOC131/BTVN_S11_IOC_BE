interface IDrawableShape {
    void drawShape();
}

abstract class BaseShape {
    protected String shapeName;

    public BaseShape(String shapeName) {
        this.shapeName = shapeName;
    }

    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    public void displayInfo() {
        System.out.println("Tên hình: " + this.shapeName);
    }
}

class RectangleShape extends BaseShape implements IDrawableShape {
    private double rectWidth;
    private double rectHeight;

    public RectangleShape(String shapeName, double rectWidth, double rectHeight) {
        super(shapeName);
        this.rectWidth = rectWidth;
        this.rectHeight = rectHeight;
    }

    @Override
    public double calculateArea() {
        return rectWidth * rectHeight;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (rectWidth + rectHeight);
    }

    @Override
    public void drawShape() {
        System.out.println("Đã vẽ Hình chữ nhật với kích thước: " + rectWidth + " x " + rectHeight);
    }
}

class CircleShape extends BaseShape implements IDrawableShape {
    private double circleRadius;

    public CircleShape(String shapeName, double circleRadius) {
        super(shapeName);
        this.circleRadius = circleRadius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * circleRadius * circleRadius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * circleRadius;
    }

    @Override
    public void drawShape() {
        System.out.println("Đã vẽ Hình tròn với bán kính: " + circleRadius);
    }
}

public class MainGeometry {
    public static void main(String[] args) {
        BaseShape[] myShapes = new BaseShape[2];

        myShapes[0] = new RectangleShape("Hình Chữ Nhật A", 5.0, 3.0);
        myShapes[1] = new CircleShape("Hình Tròn B", 4.0);

        for (BaseShape s : myShapes) {
            s.displayInfo();
            System.out.println("Diện tích: " + s.calculateArea());
            System.out.println("Chu vi: " + s.calculatePerimeter());

            if (s instanceof IDrawableShape) {
                ((IDrawableShape) s).drawShape();
            }
        }
    }
}