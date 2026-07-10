import java.util.*;

class copyOnWriteArrayList{
    static void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        Thread reader = new Thread(new Runnable() {
            public void run() {
                System.out.println(list.getLast());
            }
        });
        for(int i=0;i<list.size();i++) {
            reader.start();
        }
    }
}