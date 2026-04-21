package org.example.Task1;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class ClassInfoPrinter {

    public static void print(Class<?> clazz) {
        System.out.println("=== Інформація про клас: " + clazz.getSimpleName() + " ===");

        // 1. getName()
        System.out.println("Ім'я класу (getName): " + clazz.getName());

        // 2. getSuperclass()
        Class<?> superclass = clazz.getSuperclass();
        System.out.println("Суперклас (getSuperclass): " + (superclass != null ? superclass.getName() : "null"));

        // 3. getInterfaces()
        Class<?>[] interfaces = clazz.getInterfaces();
        System.out.println("Інтерфейси (getInterfaces): " + Arrays.toString(interfaces));

        // 4. getDeclaredFields()
        Field[] fields = clazz.getDeclaredFields();
        System.out.println("Поля (getDeclaredFields):");
        for (Field field : fields) {
            System.out.println(" - " + field.getType().getSimpleName() + " " + field.getName());
        }

        // 5. getDeclaredMethods()
        Method[] methods = clazz.getDeclaredMethods();
        System.out.println("Методи (getDeclaredMethods):");
        for (Method method : methods) {
            System.out.println(" - " + method.getReturnType().getSimpleName() + " " + method.getName() + "()");
        }
        System.out.println("========================================\n");
    }
}