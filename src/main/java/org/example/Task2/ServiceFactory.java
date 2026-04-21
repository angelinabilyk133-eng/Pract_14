package org.example.Task2;

public class ServiceFactory {
    @SuppressWarnings("unchecked")
    public static <T> T create(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            return (T) clazz.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Помилка створення об'єкта класу: " + className, e);
        }
    }
}
