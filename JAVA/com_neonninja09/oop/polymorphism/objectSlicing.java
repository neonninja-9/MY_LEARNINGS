public class objectSlicing {
    static class Parent {
        public int par1;
        public int par2;

        public Parent() {

        }
    }

    static class Child extends Parent {
        public int ch1;

        public Child() {

        }

    }

    public static void main(String[] args) {
        // Object Slicing in Java context:
        // When a subclass object is assigned to a superclass reference,
        // the reference can only access members defined in the superclass.
        Parent p1 = new Child();
        p1.par1 = 10; // Accessible
        // p1.ch1 = 20; // Compile-time error: Cannot find symbol ch1 in Parent

        // The Child object is fully intact in memory!
        // We can access ch1 by safely downcasting the reference back to Child:
        if (p1 instanceof Child) {
            Child c1 = (Child) p1;
            c1.ch1 = 20; // Now accessible and perfectly valid!
            System.out.println("Child's ch1 value: " + c1.ch1);
        }
    }
}
