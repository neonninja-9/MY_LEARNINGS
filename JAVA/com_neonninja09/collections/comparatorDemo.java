import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class comparatorDemo {
    public static class myComparetor implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            // handle nulls: nulls are considered greater (placed last)
            if (o1 == o2)
                return 0;
            if (o1 == null)
                return 1;
            if (o2 == null)
                return -1;
            // compare by length safely
            int cmp = Integer.compare(o1.length(), o2.length());
            if (cmp != 0)
                return cmp;
            // tie-breaker: lexicographical order
            return o1.compareTo(o2);
        }
    }

    public static void main(String[] args) {
        List<String> place = new ArrayList<>();
        place.add("Hariyana");
        place.add("UP");
        place.add("Tamil");
        place.add("MP");
        place.add("J&K");

        place.sort(new myComparetor());
        System.out.println(place);
    }

}
