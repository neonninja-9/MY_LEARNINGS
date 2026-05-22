package oop;

public class objectClass {
    // every class inherit the object class in java which has some prebuild methodes
    // like
    static int x = 10;
    objectClass d2 = new objectClass();// object of consiting class

    static class demo {

    }

    public static void main(String[] args) {
        demo d1 = new demo();
        System.out.println(d1.getClass());
        objectClass d3 = new objectClass();

        System.out.println(d3.d2.x);

    }

}
