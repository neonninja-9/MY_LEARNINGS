package logic_building;
public class reverse {
    public static void main(String[]args){
        StringBuilder s = new StringBuilder("gourav");
        int l = 0;
        int r = s.length() -1;
        while(l<r){
            char temp = s.charAt(l);
            s.setCharAt(l, s.charAt(r));
            s.setCharAt(r, temp);
            l++;
            r--;
        }
        System.out.println(s);
    }
}
