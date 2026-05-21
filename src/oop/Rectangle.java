package oop;

//Rectangle rectangle = new Rectangle();
//    rectangle.setWidth(10);
//    rectangle.setHeight(5);
//    System.out.println("rectangle.getWidth() = " + rectangle.getWidth());
//        System.out.println("rectangle.getHeight() = " + rectangle.getHeight());
//
//        System.out.println("rectangle.info() = " + rectangle.getArea());

public class Rectangle {
    private int width;
    private int height;

    public void setWidth(int width){
        this.width = width;
    }
    public int getWidth(){
        return width;
    }
    public void setHeight(int height){
        this.height = height;
    }
    public int getHeight(){
        return height;
    }
    public double getArea(){

        return width * height;
    }
}
