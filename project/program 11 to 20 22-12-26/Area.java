class Area {
    public static void main(String args[]) {

        double r = Double.parseDouble(args[0]);
        double l = Double.parseDouble(args[1]);
        double b = Double.parseDouble(args[2]);

        double circle = 3.14 * r * r;
        double rectangle = l * b;

        System.out.println("Area of Circle: " + circle);
        System.out.println("Area of Rectangle: " + rectangle);
    }
}