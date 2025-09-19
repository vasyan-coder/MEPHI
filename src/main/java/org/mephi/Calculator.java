package org.mephi;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Калькулятор. Операции: +  -  *  /");
        System.out.println("Команды: c — сброс результата, q — выход.");

        double result = readDouble(scanner, "Введите первое число: ");
        System.out.println("Результат: " + result);

        while (true) {
            System.out.print("Операция (+ - * /, c, q): ");
            char operation = scanner.next().charAt(0);

            if (operation == 'q' || operation == 'Q') {
                System.out.println("Выход.");
                break;
            }
            if (operation == 'c' || operation == 'C') {
                result = readDouble(scanner, "Введите новое первое число: ");
                System.out.println("Результат: " + result);
                continue;
            }
            if (operation != '+' && operation != '-' && operation != '*' && operation != '/') {
                System.out.println("Ошибка: неподдерживаемая операция.");
                continue;
            }

            double operand2 = readDouble(scanner, "Введите второе число: ");

            switch (operation) {
                case '+':
                    result = result + operand2;
                    break;
                case '-':
                    result = result - operand2;
                    break;
                case '*':
                    result = result * operand2;
                    break;
                case '/':
                    if (operand2 == 0.0) {
                        System.out.println("Ошибка: деление на ноль. Результат не изменён.");
                    } else {
                        result = result / operand2;
                    }
                    break;
                default:
                    System.out.println("Ошибка: неподдерживаемая операция.");
            }

            System.out.println("Результат: " + result);
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Некорректное число, попробуйте ещё раз: ");
        }
        return scanner.nextDouble();
    }
}
