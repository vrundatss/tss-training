public class Test {
    public static void main(String[] args) {
        A obj = new B();
        B b = obj;
        System.out.println("done");
    }
}

class A {}
class B extends A {}


