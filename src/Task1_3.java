import java.util.function.Predicate;

public class Task1_3 {
    public static void main(String[] args) {
        Predicate<String> startsWithJOrN = str ->
                str != null && !str.isEmpty() && (str.charAt(0) == 'J' || str.charAt(0) == 'N');

        Predicate<String> endsWithA = str ->
                str != null && !str.isEmpty() && str.charAt(str.length() - 1) == 'A';

        Predicate<String> isValid = startsWithJOrN.and(endsWithA);

        String[] testStrings = {"Java", "Nova", "JAVA", "Nina", "Python", "Julia", "NebulaA", "J", "A"};

        System.out.println("Проверка строк (начинается с J или N И заканчивается на A):");
        for (String str : testStrings) {
            System.out.println("\"" + str + "\" -> " + isValid.test(str));
        }
    }
}