package practicum_4_AAD;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class example_3 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            if (!scanner.hasNextInt()) return;
            int n = scanner.nextInt();
            int W = scanner.nextInt();

            int[] weights = new int[n];
            int[] values = new int[n];

            for (int i = 0; i < n; i++) {
                weights[i] = scanner.nextInt();
                values[i] = scanner.nextInt();
            }

            // Таблица ДП: dp[i][w] - макс. ценность первых i предметов при вместимости w
            int[][] dp = new int[n + 1][W + 1];

            // Заполняем таблицу
            for (int i = 1; i <= n; i++) {
                for (int w = 0; w <= W; w++) {
                    // Не берем i-й предмет (в массивах индексация с 0, поэтому i-1)
                    int notTake = dp[i - 1][w];

                    // Берем i-й предмет, если он помещается
                    int take = 0;
                    if (weights[i - 1] <= w) {
                        take = dp[i - 1][w - weights[i - 1]] + values[i - 1];
                    }

                    // Выбираем максимум
                    dp[i][w] = Math.max(notTake, take);
                }
            }

            // Выводим максимальную ценность
            System.out.println(dp[n][W]);

            // Восстановление индексов предметов
            List<Integer> selectedIndices = new ArrayList<>();
            int currentWeight = W;

            for (int i = n; i > 0; i--) {
                // Если значение отличается от значения без этого предмета, значит мы его взяли
                if (dp[i][currentWeight] != dp[i - 1][currentWeight]) {
                    selectedIndices.add(i - 1); // сохраняем индекс (с нуля)
                    currentWeight -= weights[i - 1]; // уменьшаем доступный вес
                }
            }

            // Так как мы шли с конца, разворачиваем список
            Collections.reverse(selectedIndices);

            // Выводим индексы через пробел (если список пуст, выведется просто пустая строка)
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < selectedIndices.size(); i++) {
                sb.append(selectedIndices.get(i));
                if (i < selectedIndices.size() - 1) {
                    sb.append(" ");
                }
            }
            System.out.println(sb.toString());

            scanner.close();
        }
    }

/*
 * ОБОСНОВАНИЕ РЕШЕНИЯ:
 *
 * 1. Состояние ДП:
 *    dp[i][w] — максимальная суммарная ценность, которую можно получить, используя
 *    только первые i предметов при ограничении по весу w.
 *
 * 2. Переход:
 *    Мы либо не берем i-й предмет: dp[i-1][w]
 *    Либо берем его (если он помещается): dp[i-1][w - weight[i-1]] + value[i-1]
 *    Итог: dp[i][w] = max(не_брать, взять).
 *
 * 3. Временная сложность: O(n * W), где n — количество предметов, W — вместимость рюкзака.
 * 4. Пространственная сложность: O(n * W) для хранения таблицы (требуется для восстановления).
 *
 * 5. Восстановление ответа:
 *    Идем с конца (i = n, w = W). Если dp[i][w] != dp[i-1][w], значит i-й предмет
 *    был взят. Записываем его индекс (i-1), вычитаем его вес из w и переходим к i-1.
 *    В конце переворачиваем список индексов.
 */