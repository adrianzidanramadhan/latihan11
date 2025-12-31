import java.util.ArrayList;

public class LatihanWrapper {
    public static void main(String[] args) {

        ArrayList<String> angkaString = new ArrayList<>();
        angkaString.add("10");
        angkaString.add("20");
        angkaString.add("30");

        ArrayList<Integer> angkaInteger = new ArrayList<>();

        for (String s : angkaString) {
            angkaInteger.add(Integer.valueOf(s)); // wrapper class
        }

        System.out.println("ArrayList Integer: " + angkaInteger);
    }
}
