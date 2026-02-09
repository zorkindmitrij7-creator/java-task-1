package ru.hse.lab1;

import ru.hse.lab1.second.Person;

/**
 * @author Зоркин Дмитрий Максимович
 * @version 1.0
 * @since 2026
 */

public class Main {
    public static void main(String[] args) {
        Person one = new Person("Дмитрий", 18);
        System.out.println("Имя: " + one.getName());
        System.out.println("Возраст: " + one.getAge());
    }
}
