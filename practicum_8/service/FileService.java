package practicum_8.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import practicum_8.model.Pendulum;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    // Имя файла, куда будем сохранять данные
    private static final String FILE_NAME = "saved_pendulums.json";
    // Объект Jackson для сериализации/десериализации
    private final ObjectMapper mapper = new ObjectMapper();

    // Метод для сохранения списка маятников в файл
    public void savePendulums(List<Pendulum> pendulums) {
        try {
            // writeValue автоматически превратит список в JSON и запишет в файл
            mapper.writeValue(new File(FILE_NAME), pendulums);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении данных: " + e.getMessage());
        }
    }

    // Метод для загрузки списка маятников из файла при запуске
    public List<Pendulum> loadPendulums() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>(); // Если файла нет, возвращаем пустой список
        }
        try {
            // readValue читает JSON и превращает его обратно в List<Pendulum>
            return mapper.readValue(file, new TypeReference<List<Pendulum>>() {});
        } catch (IOException e) {
            System.err.println("Ошибка при чтении данных: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}