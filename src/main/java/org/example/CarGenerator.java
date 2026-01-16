package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CarGenerator {
    private static final String[] BRANDS = {"Toyota", "BMW", "Audi", "Mercedes", "Lada", "Hyundai", "Kia"};
    private static final String[] MODELS = {"Camry", "X5", "A6", "C-Class", "Vesta", "Solaris", "Sportage"};
    private static final String[] COLORS = {"Красный", "Синий", "Черный", "Белый", "Серый"};
    private static final String[] BODY_TYPES = {"седан", "хетчбек", "универсал"};

    private static final Random random = new Random();

    public static List<Car> generate(int count) {
        List<Car> generatedCars = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            // Выбираем случайную марку и модель
            String brand = BRANDS[random.nextInt(BRANDS.length)];
            String model = MODELS[random.nextInt(MODELS.length)];

            // Объем двигателя от 1.0 до 4.5 литров (округлим до 1 знака)
            double engineCapacity = 1.0 + (3.5 * random.nextDouble());
            engineCapacity = Math.round(engineCapacity * 10.0) / 10.0;

            // Год выпуска от 2010 до 2025
            int year = 2010 + random.nextInt(16);

            // Случайный цвет и тип кузова
            String color = COLORS[random.nextInt(COLORS.length)];
            String bodyType = BODY_TYPES[random.nextInt(BODY_TYPES.length)];

            // Создаем объект Car (убедитесь, что в классе Car такой же порядок полей в конструкторе)
            generatedCars.add(new Car(brand, model, engineCapacity, year, color, bodyType));
        }
        return generatedCars;
    }
}