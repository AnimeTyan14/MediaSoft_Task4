public class Task2_1 {
    public static void main(String[] args) {
        System.out.println("Обработчик устаревших элементов");
        System.out.println("================================");

        // Анализируем класс OldProcessor
        DeprecatedExHandler.analyzeClass(OldProcessor.class);

        // Анализируем класс TestClass
        DeprecatedExHandler.analyzeClass(TestClass.class);

        // Анализируем класс String (без устаревших аннотаций для демонстрации)
        DeprecatedExHandler.analyzeClass(String.class);

        // Демонстрация работы с объектами
        System.out.println("\n=== Демонстрация работы ===");
        OldProcessor processor = new OldProcessor();

        // Вызываем методы (предупреждения уже выведены анализатором)
        processor.processOld();
        processor.processNew();
        processor.deprecatedMethod();
        processor.normalMethod();
    }
}