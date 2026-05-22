interface human {
    void speak();


}
class blacks implements human {
    public void speak(){
        System.out.println("i'm an african");
    }


}
class whites implements human{
    public void speak(){
        System.out.println("i'm an american");
    }

}

public class Main {

    public static void main(String[] args) {

        human h1 = new blacks();
        human h2 = new whites();

        h1.speak();
        h2.speak();
    }
}
