public class FactoryMethodDemo {
    public static void main(String[] args) {
        Shape shape1 = ShapeFactory.getShape("circle");
        System.out.println(shape1.draw());

        Shape shape2 = ShapeFactory.getShape("square");
        System.out.println(shape2.draw());
    }
}