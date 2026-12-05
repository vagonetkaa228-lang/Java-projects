package pavlov24.imagelab.animation;

import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.util.List;
import java.util.Map;

/** Постепенно проявляет изображение слева направо мягкой движущейся волной. */
public final class AppearWaveEffect implements AnimationEffect {
    // Длительность использует планировщик в UI, а мягкость задаёт ширину переходной полосы.
    private static final List<SliderSpec> PARAMETERS = List.of(
            new SliderSpec("duration", "Длительность (с)", 1, 8, 0.5, 3),
            new SliderSpec("softness", "Мягкость границы", 0.01, 0.5, 0.01, 0.08));

    @Override public String id() { return "appear-wave"; }
    @Override public String title() { return "Появление волной"; }
    @Override public AnimationKind kind() { return AnimationKind.APPEAR; }
    @Override public List<SliderSpec> parameters() { return PARAMETERS; }

    @Override public ImageData render(ImageData source, double progress, Map<String, Double> parameters) {
        // TODO: постройте коэффициент видимости для каждого пикселя по progress и softness,
        // примените его к исходному цвету и верните новый кадр.
        double normalizedProgress = AnimationEffectSupport.clamp01(progress);
        double softness = Math.max(0.0001, parameters.getOrDefault("softness", 0.08));

        // На крайних значениях явно задаём полностью чёрный и полностью проявленный кадры.
        if (normalizedProgress == 0) {
            return AnimationEffectSupport.scaleByOpacity(source, (x, y) -> 0);
        }
        if (normalizedProgress == 1) {
            return AnimationEffectSupport.scaleByOpacity(source, (x, y) -> 1);
        }

        // Положение пикселя и граница волны нормированы в диапазон 0..1 по ширине.
        return AnimationEffectSupport.scaleByOpacity(source, (x, y) -> {
            double horizontalPosition = source.width() <= 1
                    ? 0
                    : (double) x / (source.width() - 1);
            return AnimationEffectSupport.smooth(
                    (normalizedProgress - horizontalPosition) / softness);
        });
    }
}
