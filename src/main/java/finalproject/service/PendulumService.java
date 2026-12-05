package finalproject.service;

import finalproject.exception.BodyNotFoundException;
import finalproject.model.CelestialBody;
import finalproject.model.SolarSystemBody;

public class PendulumService {

    // Обрати внимание: мы добавили throws BodyNotFoundException
    public CelestialBody findBody(String name) throws BodyNotFoundException {
        SolarSystemBody found = SolarSystemBody.byDisplayName(name);

        if (found == null) {
            // Выбрасываем наше проверяемое исключение с понятным текстом
            throw new BodyNotFoundException("Небесное тело '" + name + "' не найдено в справочнике!");
        }

        return found.toCelestialBody();
    }
}