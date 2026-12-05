package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.awt.Color;
import java.util.Map;

/** Независимо регулирует интенсивность красного, зелёного и синего каналов. */
public final class ChannelMixTransform extends AbstractImageTransform {
    public ChannelMixTransform() {
        super("channels", "Цветовые каналы",
                "Ползунки задают интенсивность каждого RGB-канала. В положении 100% изображение сохраняет исходные цвета.",
                slider("r", "Красный канал (%)", 0, 100, 1, 100),
                slider("g", "Зелёный канал (%)", 0, 100, 1, 100),
                slider("b", "Синий канал (%)", 0, 100, 1, 100));
    }

    /** Применяет формулы R'=rR, G'=gG, B'=bB к каждому пикселю изображения. */
    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        // TODO: обработайте каждый пиксель. Значения r, g и b заданы в процентах (0–100).
        // Умножьте соответствующий канал на его коэффициент, ограничьте диапазоном 0–255,
        // запишите пиксели в новое ImageData и верните результат.
        // Переводим проценты ползунков в коэффициенты умножения для каждого канала.
        double redScale = parameters.getOrDefault("r", 100.0) / 100.0;
        double greenScale = parameters.getOrDefault("g", 100.0) / 100.0;
        double blueScale = parameters.getOrDefault("b", 100.0) / 100.0;
        ImageData result = ImageData.createRgb(source.width(), source.height());

        // Обрабатываем каналы независимо, не изменяя исходное изображение.
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                Color pixel = new Color(source.argbAt(x, y));
                int red = ImageMatrices.clamp((int) Math.round(pixel.getRed() * redScale));
                int green = ImageMatrices.clamp((int) Math.round(pixel.getGreen() * greenScale));
                int blue = ImageMatrices.clamp((int) Math.round(pixel.getBlue() * blueScale));
                result.setArgb(x, y, new Color(red, green, blue).getRGB());
            }
        }
        return result;
    }
}
