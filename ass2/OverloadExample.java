//que_5
//Demonstrate with a Java program how method overloading works.
package ass2;

class OverloadExample {
    void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("Sum = " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Sum = " + (a + b + c));
    }

    public static void main(String[] args) {
        OverloadExample obj = new OverloadExample();
        obj.add(10, 20);
        obj.add(5.5, 6.5);
        obj.add(1, 2, 3);
    }
}
