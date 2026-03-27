import java.lang.annotation.*;
import java.lang.reflect.*;

// Создание кастомной аннотации
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DeprecatedEx {
    String message() default "Используйте альтернативную реализацию";
}

// Пример класса с использованием аннотации
@DeprecatedEx(message = "Используйте класс NewProcessor вместо этого")
class OldProcessor {

    @DeprecatedEx(message = "Используйте метод processNew()")
    public void processOld() {
        System.out.println("Старый метод обработки");
    }

    public void processNew() {
        System.out.println("Новый метод обработки");
    }

    @DeprecatedEx(message = "Этот метод больше не поддерживается")
    public void deprecatedMethod() {
        System.out.println("Устаревший метод");
    }

    public void normalMethod() {
        System.out.println("Обычный метод");
    }
}

// Обработчик для поиска и вывода устаревших элементов
class DeprecatedExHandler {

    public static void analyzeClass(Class<?> clazz) {
        System.out.println("\n=== Анализ класса " + clazz.getSimpleName() + " ===");

        // Проверяем аннотацию у класса
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx annotation = clazz.getAnnotation(DeprecatedEx.class);
            System.out.println("! класс '" + clazz.getSimpleName() +
                    "' устарел – альтернатива: '" + annotation.message() + "'");
        }

        // Проверяем аннотацию у всех методов класса
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx annotation = method.getAnnotation(DeprecatedEx.class);
                System.out.println("! метод '" + method.getName() +
                        "' устарел – альтернатива: '" + annotation.message() + "'");
            }
        }
    }
}

// Тестовый класс
class TestClass {

    @DeprecatedEx(message = "Используйте метод newCalculate()")
    public void oldCalculate() {
        System.out.println("Старый расчет");
    }

    public void newCalculate() {
        System.out.println("Новый расчет");
    }
}

