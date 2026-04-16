package java8;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> nickname = Optional.ofNullable(null);
        String result = nickname.orElse("DefaultName");

        System.out.println("Nickname: " + result);
    }
}
