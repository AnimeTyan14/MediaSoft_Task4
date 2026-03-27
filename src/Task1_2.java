import java.util.function.Predicate;

public class Task1_2 {
    public static void main(String[] args) {
        Predicate<String> isNotNull = str -> str != null;

        Predicate<String> isNotEmpty = str -> !str.isEmpty();

        Predicate<String> isValid = isNotNull.and(isNotEmpty);

        String[] testStrings = {"Hello", "", null, "Java", "   "};

        System.out.println("Проверка строк на null и непустоту:");
        for (String str : testStrings) {
            System.out.println("Строка: " + (str == null ? "null" : "\"" + str + "\"") +
                    " -> " + isValid.test(str));
        }
    }
}