package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.IllegalVariableRuntimeException;

public record Body(double force, double velocity, double mass) {
    public Body(double force, double velocity, double mass) {
        if (mass <= 0) {
            throw new IllegalVariableRuntimeException("! Масса тела должна быть полодительной!");
        }
        this.force = force;
        this.velocity = velocity;
        this.mass = mass;
    }
}
