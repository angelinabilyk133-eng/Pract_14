package org.example.Task3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StepRunner {

    public static void run(Object target) {
        Method[] methods = target.getClass().getDeclaredMethods();
        List<Method> stepMethods = new ArrayList<>();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Step.class)) {
                if (method.getReturnType() != void.class || method.getParameterCount() != 0) {
                    throw new StepExecutionException(
                            "Невалідна сигнатура методу " + method.getName() + ". Повинен бути void та без аргументів."
                    );
                }
                stepMethods.add(method);
            }
        }

        stepMethods.sort(Comparator.comparingInt(m -> m.getAnnotation(Step.class).order()));

        for (Method method : stepMethods) {
            method.trySetAccessible();
            try {
                System.out.println("Виконання кроку: " + method.getName());
                method.invoke(target);
            } catch (IllegalAccessException e) {
                throw new StepExecutionException("Немає доступу до методу " + method.getName(), e);
            } catch (InvocationTargetException e) {
                throw new StepExecutionException("Помилка під час виконання методу " + method.getName(), e.getCause());
            }
        }
    }
}
