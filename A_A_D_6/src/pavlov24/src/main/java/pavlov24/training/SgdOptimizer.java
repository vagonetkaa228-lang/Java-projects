package pavlov24.training;

/**
 * Применяет обычный SGD update к параметрам модели.
 * Класс не хранит состояние: импульс и другие дополнительные состояния
 * оптимизаторов здесь не используются.
 */
public final class SgdOptimizer {
    /** Запрещает создавать экземпляры класса со статическими операциями обновления. */
    private SgdOptimizer() { }

    /**
     * Обновляет матрицу по правилу {@code parameter -= learningRate * gradient}.
     * Матрица параметров изменяется на месте.
     *
     * @param parameters матрица обучаемых параметров
     * @param gradients матрица градиентов той же формы
     * @param learningRate положительный размер шага оптимизации
     */
    public static void update(double[][] parameters, double[][] gradients, double learningRate) {
        // TODO: примените параметр -= learningRate * gradient к каждому элементу.
        for (int row = 0; row < parameters.length; row++) {
            for (int column = 0; column < parameters[row].length; column++) {
                parameters[row][column] -= learningRate * gradients[row][column];
            }
        }
    }

    /**
     * Одномерный вариант SGD update, используемый для векторов bias.
     * Вектор параметров изменяется на месте.
     *
     * @param parameters обучаемый вектор
     * @param gradients градиент того же размера
     * @param learningRate положительный размер шага оптимизации
     */
    public static void update(double[] parameters, double[] gradients, double learningRate) {
        // TODO: тот же SGD update для одномерного массива.
        for (int i = 0; i < parameters.length; i++) {
            parameters[i] -= learningRate * gradients[i];
        }
    }
}
