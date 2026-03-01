class A { }
class B extends A { }

public class InstanceofMethod {
    public static void main(String[] args) {

        A obj = new B();

        if (obj instanceof B) {
            System.out.println("Object is of B");
        }
    }
}

