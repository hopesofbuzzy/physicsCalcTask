package ru.urfu.student.project.app;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.urfu.student.project.model.Body;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Сериализация тел в JSON и обратно для сохранения созданных тел.
 */
public class Serializer {
    public static void bodiesToJSON(ArrayList<Body> bodies, String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(
                new File(filename),
                bodies
        );
        System.out.printf("[Файл] \"%s\" сохранён\n", filename);

    }

    public static ArrayList<Body> JSONToBodies(String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ArrayList<Body> bodies = mapper.readValue(
                new File(filename),
                new TypeReference<ArrayList<Body>>() {}
        );
        System.out.printf("[Файл] \"%s\" прочитан\n", filename);
        return bodies;
    }
}
