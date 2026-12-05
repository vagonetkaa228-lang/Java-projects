package pavlov24;

import pavlov24.training.ArrowRecognizer;
import pavlov24.data.ArrowDataset;
import pavlov24.ui.ArrowRecognitionFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Точка входа: загружает CSV и открывает приложение с управляемым обучением. */
public final class ArrowRecognitionApp {
    private ArrowRecognitionApp() { }

    public static void main(String[] args) throws Exception {
        Path dataDirectory = resolveDataDirectory(args);
        ArrowDataset training = ArrowDataset.loadCsv(dataDirectory.resolve("arrows-train.csv"));
        ArrowDataset testing = ArrowDataset.loadCsv(dataDirectory.resolve("arrows-test.csv"));

        ArrowRecognizer recognizer = new ArrowRecognizer(20261124L);
        System.out.printf("Параметров сети: %d; примеров: train=%d, test=%d%n",
                recognizer.parameterCount(), training.size(), testing.size());

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }
            new ArrowRecognitionFrame(recognizer, training, testing).setVisible(true);
        });
    }

    private static Path resolveDataDirectory(String[] args) throws IOException {
        if (args.length > 0) return Path.of(args[0]);

        Path[] candidates = {Path.of("data"), Path.of("src", "pavlov24", "data")};
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate.resolve("arrows-train.csv"))
                    && Files.isRegularFile(candidate.resolve("arrows-test.csv"))) {
                return candidate;
            }
        }

        throw new IOException("Не найдены arrows-train.csv и arrows-test.csv. "
                + "Укажите каталог с CSV первым аргументом запуска "
                + "или настройте рабочую папку проекта.");
    }
}
