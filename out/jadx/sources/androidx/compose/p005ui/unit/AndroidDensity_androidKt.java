package androidx.compose.p005ui.unit;

import android.content.Context;
import androidx.compose.p005ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.p005ui.unit.fontscaling.FontScaleConverterFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroid/content/Context;", "context", "Landroidx/compose/ui/unit/Density;", "a", "(Landroid/content/Context;)Landroidx/compose/ui/unit/Density;", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidDensity_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Density m23506a(Context context) {
        float f3 = context.getResources().getConfiguration().fontScale;
        float f4 = context.getResources().getDisplayMetrics().density;
        FontScaleConverter fontScaleConverterM23718b = FontScaleConverterFactory.f30675a.m23718b(f3);
        if (fontScaleConverterM23718b == null) {
            fontScaleConverterM23718b = new LinearFontScaleConverter(f3);
        }
        return new DensityWithConverter(f4, f3, fontScaleConverterM23718b);
    }
}
