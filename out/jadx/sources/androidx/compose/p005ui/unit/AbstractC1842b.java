package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.p005ui.unit.fontscaling.FontScaleConverterFactory;

/* JADX INFO: renamed from: androidx.compose.ui.unit.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1842b {
    /* JADX INFO: renamed from: a */
    public static float m23710a(FontScaling fontScaling, long j3) {
        FontScaleConverter fontScaleConverterM23718b;
        if (!TextUnitType.m23677g(TextUnit.m23656g(j3), TextUnitType.INSTANCE.m23682b())) {
            InlineClassHelperKt.m23593b("Only Sp can convert to Px");
        }
        FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.f30675a;
        if (fontScaleConverterFactory.m23719f(fontScaling.getFontScale()) && (fontScaleConverterM23718b = fontScaleConverterFactory.m23718b(fontScaling.getFontScale())) != null) {
            return C1840Dp.m23553h(fontScaleConverterM23718b.mo23649b(TextUnit.m23657h(j3)));
        }
        return C1840Dp.m23553h(TextUnit.m23657h(j3) * fontScaling.getFontScale());
    }

    /* JADX INFO: renamed from: b */
    public static long m23711b(FontScaling fontScaling, float f3) {
        FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.f30675a;
        if (!fontScaleConverterFactory.m23719f(fontScaling.getFontScale())) {
            return TextUnitKt.m23666e(f3 / fontScaling.getFontScale());
        }
        FontScaleConverter fontScaleConverterM23718b = fontScaleConverterFactory.m23718b(fontScaling.getFontScale());
        return TextUnitKt.m23666e(fontScaleConverterM23718b != null ? fontScaleConverterM23718b.mo23648a(f3) : f3 / fontScaling.getFontScale());
    }
}
