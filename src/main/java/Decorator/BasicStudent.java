package Decorator;

import org.jetbrains.annotations.NotNull;

record BasicStudent(String getName, int getAge, Group getGroup) implements Student {

    @Override
    @NotNull
    public String toString() {
        return getName + ", " + getAge + ", " + getGroup;
    }
}
