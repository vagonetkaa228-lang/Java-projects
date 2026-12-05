package pavlov24.training;

/**
 * Преобразует логиты выходного слоя в распределение вероятностей классов.
 * Перед экспонентой вычитает максимальный логит; это не меняет softmax,
 * но делает вычисление устойчивее к переполнению.
 */
public final class Softmax {
    /** Запрещает создавать экземпляры класса со статическими вычислениями. */
    private Softmax() { }

    /**
     * Нормирует логиты так, чтобы каждая вероятность была неотрицательной,
     * а сумма вероятностей была равна единице с погрешностью double.
     *
     * @param logits оценки классов до нормировки
     * @return новый массив softmax-вероятностей в том же порядке, что и логиты
     */
    public static double[] probabilities(double[] logits) {
        double[] probabilities = new double[logits.length];
        // TODO: вычислите max(logits), exp(logit - max), сумму и нормируйте.
        // Пока возвращается равномерное распределение.
        if (logits.length == 0) {
            throw new IllegalArgumentException("Массив логитов не должен быть пустым");
        }

        double max = logits[0];
        for (int i = 1; i < logits.length; i++) {
            max = Math.max(max, logits[i]);
        }

        double sum = 0.0;
        for (int i = 0; i < logits.length; i++) {
            probabilities[i] = Math.exp(logits[i] - max);
            sum += probabilities[i];
        }
        for (int i = 0; i < probabilities.length; i++) {
            probabilities[i] /= sum;
        }
        return probabilities;
    }
}
