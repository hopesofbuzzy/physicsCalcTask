package ru.urfu.student.project.app;


import ru.urfu.student.project.exception.NonExistentInputException;
import ru.urfu.student.project.model.*;

import java.io.IOException;
import java.sql.Array;
import java.util.ArrayList;

public class Main {
    public static final String BODIES_JSON = "bodies.json";
    public static ArrayList<Body> bodies = new ArrayList<>();

    public static void main() {
        readBodies();
        System.out.println("* Help: введите 6 для меню помощи.");
        boolean running = true;
        do {
            try {
                MenuActionType choice = MenuActionType.values()[Reader.readInt()-1];

                switch (choice) {
                    case MenuActionType.CREATE_BODY -> actionCreateBody();
                    case MenuActionType.CALCULATE_BODIES -> actionCalculateBodies();
                    case MenuActionType.PROGRAM_INFO -> actionProgramInfo();
                    case MenuActionType.DEVELOPER_INFO -> actionDeveloperInfo();
                    case MenuActionType.EXIT -> {
                        running = false;
                    }
                    case MenuActionType.HELP -> actionHelp();
                    default -> throw new NonExistentInputException("! Введите число от 1 до 6!");
                }
            } catch (NonExistentInputException | ArrayIndexOutOfBoundsException e) {
                System.out.println("! Некорретный выбор!");
            }
        } while (running);
    }

    private static void actionHelp() {
        System.out.println("*** Help / Меню помощи");
        System.out.println("* 1=Создать тело");
        System.out.println("* 2=Рассчитать тело");
        System.out.println("* 3=Информация о программе");
        System.out.println("* 4=Информация о разработчике");
        System.out.println("* 5=Выход");
    }

    private static void actionDeveloperInfo() {
        System.out.println("*** Разработчик: Нурбаев Данияр РИ-250911");
    }

    private static void actionProgramInfo() {
        System.out.println("*** Программа написана на JDK 26 (Java)");
    }

    private static void actionCreateBody() {
        System.out.println("*** Меню создания тела.");
        System.out.print("* Введите силу, скорость и массу.");
        while (true) {
            System.out.print("* Введите силу, скорость и массу.");
            double[] nums = Reader.readMultipleDoubles(3);
            double force = nums[0];
            double velocity = nums[1];
            double mass = nums[2];

            if (mass <= 0) {
                System.out.print("? Масса тела должна быть положительной!");
                continue;
            }
            Body body = new Body(force, velocity, mass);
            System.out.printf("* Создано тело = %s\n", body);
            bodies.add(body);
            saveBodies();
            break;
        }
    }

    private static void actionCalculateBodies() {
        while (true) {
            try {
                System.out.println("*** Меню вычисления тела по формуле.");
                ArrayList<Body> chosenBodies = chooseBody();
                for (Body body : chosenBodies) {
                    System.out.println(createFormula(body));
                }
                break;
            } catch (NonExistentInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Выбирает тела из сохранённых через createBody().
     */
    private static ArrayList<Body> chooseBody() throws NonExistentInputException {
        System.out.println("* Доступные тела.");
        int index = 0;
        for (Body body : bodies) {
            System.out.printf("* %d = %s \n", index, body);
            index++;
        }
        System.out.println("* Выберите тела для расчёта (через пробел).");
        int[] chosenIdx = Reader.readMultipleInts();
        ArrayList<Body> chosenBodies = new ArrayList<>();
        for (int idx : chosenIdx) {
            if (idx < 0 || idx >= bodies.size()) {
                throw new NonExistentInputException("! Выбрано несуществующее тело");
            }
            chosenBodies.add(bodies.get(idx));
        }
        return chosenBodies;
    }

    /**
     * Создаёт формулу, вычисленную для тела
     * @param body тело для вычисления по формуле
     * @return формула
     */
    private static Formula createFormula(Body body) throws NonExistentInputException {
        System.out.printf("* Выберите формулу для расчёта тела %s\n", body);
        System.out.println("* 1. Ускорение");
        System.out.println("* 2. Кинетическая энергия");
        int formulaChoice = Reader.readInt();
        switch (FormulaType.values()[formulaChoice-1]) {
            case FormulaType.ACC -> {
                return new AccelerationFormula(body);
            }
            case FormulaType.KIN -> {
                return new KinematicEnergyFormula(body);
            }
            default -> {
                throw new NonExistentInputException("! Несуществующий типа формулы!");
            }
        }
    }

    private static void saveBodies() {
        try {
            Serializer.bodiesToJSON(bodies, BODIES_JSON);
        }
        catch (IOException e) {
            System.out.println("! Ошибка сохранения тел в файл!");
        }
    }

    private static void readBodies() {
        try {
            bodies = Serializer.JSONToBodies(BODIES_JSON);
        }
        catch (IOException e) {
            System.out.println("! Ошибка чтения файла сохранения тел!");
        }
    }
}
