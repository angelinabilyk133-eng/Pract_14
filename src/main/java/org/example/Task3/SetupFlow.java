package org.example.Task3;

public class SetupFlow {

    @Step(order = 2)
    private void loadCache() {
        System.out.println("Кеш завантажено.");
    }

    @Step(order = 1)
    private void initDatabase() {
        System.out.println("Базу даних ініціалізовано.");
    }

    @Step(order = 3)
    public void startServer() {
        System.out.println("Сервер запущено.");
    }
    @Step(order = 4)
    private void failStep() {
        throw new RuntimeException("Імітація збою!");
    }

}
