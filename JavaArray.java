import java.util.HashMap;
import java.util.Arrays;
import java.util.ArrayList;

class Week6 {
    public static void main(String[] args) {
        // ArrayList<String> sizeChart = new ArrayList<>(Arrays.asList("small",
        // "medium"));

        // sizeChart.add("large");
        // sizeChart.add("x-large");
        // System.out.println(sizeChart.get(0));
        // System.out.println(sizeChart.get(3));
        // sizeChart.set(3, "x-small");
        // for (String size : sizeChart) {
        // System.out.println(size);

        Person tim = new Person("Timothy", "Ling");
        Person dom = new Person("Donald", "Duck");
        Person daisy = new Person("Daisy", "Duck");
        HashMap<String, Person> personData = new HashMap<>();
        personData.put("Ling", Tim);
    }
}

class Person {
    String firstName;
    String lastName;

    Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;

    }
}

// Similar to a normal Array like String[] names = { "small", "medium" }
// ArrayList<String> a = new ArrayList<>(Arrays.asList("small", "medium"));