package pavlov24.imagelab.animation;

import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.awt.Color;
import java.util.List;
import java.util.Map;

/** Создаёт циклическую пульсацию яркости исходного изображения. */
public final class PulseEffect implements AnimationEffect {
    // Период управляет скоростью цикла в UI; сила задаёт глубину изменения яркости.
    private static final List<SliderSpec> PARAMETERS = List.of(
            new SliderSpec("duration", "Период (с)", 1, 8, 0.5, 3),
            new SliderSpec("strength", "Интенсивность", 0, 1, 0.05, 0.5));

    @Override public String id() { return "pulse"; }
    @Override public String title() { return "Пульсация яркости"; }
    @Override public AnimationKind kind() { return AnimationKind.LOOP; }
    @Override public List<SliderSpec> parameters() { return PARAMETERS; }

    @Override public ImageData render(ImageData source, double progress, Map<String, Double> parameters) {
        // TODO: используйте периодическую функцию от progress и параметр strength,
        // чтобы получить коэффициент яркости, затем примените его ко всем пикселям.
        double normalizedProgress = AnimationEffectSupport.clamp01(progress);
        double strength = AnimationEffectSupport.clamp01(parameters.getOrDefault("strength", 0.5));

        // Синус даёт плавный цикл: исходная яркость меняется от 1-strength до 1+strength.
        double brightnessScale = 1 + strength * Math.sin(2 * Math.PI * normalizedProgress);
        ImageData frame = ImageData.createRgb(source.width(), source.height());

        // Каждый кадр строим заново из source, поэтому затемнение/осветление не накапливается.
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                Color pixel = new Color(source.argbAt(x, y));
                int red = scaleChannel(pixel.getRed(), brightnessScale);
                int green = scaleChannel(pixel.getGreen(), brightnessScale);
                int blue = scaleChannel(pixel.getBlue(), brightnessScale);
                frame.setArgb(x, y, new Color(red, green, blue).getRGB());
            }
        }
        return frame;
    }

    /** Ограничивает результат умножения яркости допустимым диапазоном цветового канала. */
    private static int scaleChannel(int channel, double scale) {
        return Math.max(0, Math.min(255, (int) Math.round(channel * scale)));
    }
}
