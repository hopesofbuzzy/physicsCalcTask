package ru.urfu.student.project.model;

public abstract class ComparableFormula implements Comparable<ComparableFormula>, Formula {
    public abstract double calculate();
    public abstract void validate();

    @Override
    public int compareTo(ComparableFormula o) {
        return Double.compare(calculate(), o.calculate());
    }
}
