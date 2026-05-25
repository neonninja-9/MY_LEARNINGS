
public class PolymorphismDemo {
    private static class Animal {
        public void sound() {
            System.out.println("Animal makes a sound");
        }
    }

    private static class Dog extends Animal {
        @Override //it's optional but highly recommended
        public void sound() {
            System.out.println("Dog barks");
        }
    }

    private static class Cat extends Animal {
        @Override
        public void sound() {
            System.out.println("Cat meows");
        }
    }

    public static void playSound(Animal animal) {// an parent class reference can handle it's children
        animal.sound();
    }

    public static void main(String[] args) {

        playSound(new Dog());
        playSound(new Cat());
    }
}
