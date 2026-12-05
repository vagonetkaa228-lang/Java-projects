package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.util.Map;

/** Поворачивает изображение вокруг центра обратным преобразованием координат. */
public final class RotationTransform extends AbstractImageTransform {
    public RotationTransform() {
        super("rotation", "Поворот",
                "Обратное преобразование координат вокруг центра; билинейная интерполяция заполняет промежуточные позиции.",
                slider("angle", "Угол поворота", -180, 180, 1, 0));
    }

    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        // TODO: прочитайте угол из parameters, для каждого выходного пикселя вычислите
        // исходные координаты обратной матрицей поворота и возьмите цвет с интерполяцией.
        double angle = Math.toRadians(parameters.getOrDefault("angle", 0.0));
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double centerX = (source.width() - 1) / 2.0;
        double centerY = (source.height() - 1) / 2.0;
        ImageData result = ImageData.createRgb(source.width(), source.height());

        // Для каждого выходного пикселя применяем обратное вращение,
        // чтобы найти место чтения в исходном изображении.
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                double offsetX = x - centerX;
                double offsetY = y - centerY;
                double sourceX = centerX + cos * offsetX + sin * offsetY;
                double sourceY = centerY - sin * offsetX + cos * offsetY;
                result.setArgb(x, y, ImageMatrices.bilinear(source, sourceX, sourceY));
            }
        }
        return result;
    }
}
