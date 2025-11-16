class AreaCalculator {

    public static int calculateArea(int side) {
        return side * side;
    }

    public static double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    public static int calculateArea(int length, int breadth) {
        return length * breadth;
    }

    public static void main(String[] args) {

        System.out.println(calculateArea(5));
        System.out.println(calculateArea(3,0));
        System.out.println(calculateArea(4, 6));
    }
}
