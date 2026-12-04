package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.NonExistentInputException;
import ru.urfu.student.project.model.*;

import java.util.ArrayList;

/**
 * Дополнительные методы, связанные с основным приложением.
 */
public class Utils {
    /**
     * Выбирает тела из сохранённых через createBody().
     */
    public static ArrayList<Body> chooseBody(ArrayList<Body> bodies) throws NonExistentInputException {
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
    public static Formula createFormula(Body body) throws NonExistentInputException {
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

}
