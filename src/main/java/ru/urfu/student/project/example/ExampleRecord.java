package ru.urfu.student.project.example;

import ru.urfu.student.project.app.Reader;

import java.util.Arrays;

public class ExampleRecord {
    static void main() {
        System.out.println(Arrays.toString(Reader.readGroupedDoubles(2, 2)));
    }
}
