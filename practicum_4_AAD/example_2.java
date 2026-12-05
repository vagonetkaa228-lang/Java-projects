package practicum_4_AAD;

import java.util.Scanner;

public class example_2 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Читаем две строки
            if (!scanner.hasNext()) return;
            String s1 = scanner.next();
            String s2 = scanner.next();

            int n = s1.length();
            int m = s2.length();

            // Таблица для динамического программирования
            // dp[i][j] - длина LCS для s1[0..i-1] и s2[0..j-1]
            int[][] dp = new int[n + 1][m + 1];

            // Заполняем таблицу
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    // Если символы совпадают (i-1 и j-1, так как индексы с 0)
                    if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        // Иначе берем максимум из верхней или левой ячейки
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }

            // Длина LCS находится в правом нижнем углу
            System.out.println(dp[n][m]);

            // Восстановление самой последовательности (идем с конца в начало)
            StringBuilder result = new StringBuilder();
            int i = n;
            int j = m;

            while (i > 0 && j > 0) {
                // Если символы равны, это часть ответа
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    result.append(s1.charAt(i - 1));
                    i--;
                    j--;
                }
                // Если нет, двигаемся в ту сторону, где значение больше
                else if (dp[i - 1][j] > dp[i][j - 1]) {
                    i--;
                } else {
                    j--;
                }
            }

            // Так как мы шли с конца, строку нужно перевернуть
            System.out.println(result.reverse().toString());

            scanner.close();
        }
    }

/*
 * ОБОСНОВАНИЕ РЕШЕНИЯ:
 *
 * 1. Состояние ДП:
 *    dp[i][j] — длина наибольшей общей подпоследовательности (LCS) для префиксов строк
 *    s1[0..i-1] и s2[0..j-1].
 *
 * 2. Переход:
 *    Если символы совпадают (s1[i-1] == s2[j-1]):
 *        dp[i][j] = dp[i-1][j-1] + 1.
 *    Если не совпадают:
 *        dp[i][j] = max(dp[i-1][j], dp[i][j-1]).
 *
 * 3. Временная сложность: O(N * M), где N и M — длины строк.
 * 4. Пространственная сложность: O(N * M) для хранения двумерной таблицы.
 *
 * 5. Восстановление ответа:
 *    Идем с конца таблицы (i = N, j = M) к началу.
 *    Если символы равны — добавляем символ в ответ и идем по диагонали (i--, j--).
 *    Иначе двигаемся в сторону ячейки с большим значением (i-- или j--).
 *    В конце разворачиваем полученную строку.
 */