package pr3;

public class main {
    public static void main(String[] args){
        square s1 = new square();
        s1.setSide(7);
        s1.setColor("blue");
        s1.setFilled(true);
        System.out.println("Периметр s1 = " + s1.getPerimeter());
        System.out.println("Площадь s1 = " + s1.getArea());
        System.out.println();
        rectangle r1 = new rectangle();
        r1.setWidth(7);
        r1.setLength(17);
        r1.setColor("white");
        r1.setFilled(true);
        System.out.println("Периметр r1 = " + r1.getPerimeter());
        System.out.println("Площадь r1 = " + r1.getArea());
        System.out.println();
        circle c1 = new circle();
        c1.setRadius(12);
        c1.setColor("red");
        c1.setFilled(true);
        System.out.println("Периметр c1 = " + c1.getPerimeter());
        System.out.println("Площадь c1= " + c1.getArea());
    }
}
