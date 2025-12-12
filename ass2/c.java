//que_4
//Demonstrate with a Java program how multiple inheritance works.
package ass2;

interface A {
    void displayA();
}

interface B {
    void displayB();
}

class C implements A, B {
    public void displayA() {
        System.out.println("Display from Interface A");
    }

    public void displayB() {
        System.out.println("Display from Interface B");
    }

    public static void main(String[] args) {
        C obj = new C();
        obj.displayA();
        obj.displayB();
    }
}
