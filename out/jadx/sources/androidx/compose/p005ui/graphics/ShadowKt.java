package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.util.MathHelpersKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/graphics/Shadow;", "start", "stop", "", "fraction", "a", "(Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/Shadow;F)Landroidx/compose/ui/graphics/Shadow;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ShadowKt {
    /* JADX INFO: renamed from: a */
    public static final Shadow m18120a(Shadow shadow, Shadow shadow2, float f3) {
        return new Shadow(ColorKt.m17854h(shadow.getColor(), shadow2.getColor(), f3), OffsetKt.m17479e(shadow.getOffset(), shadow2.getOffset(), f3), MathHelpersKt.m23731b(shadow.getBlurRadius(), shadow2.getBlurRadius(), f3), null);
    }
}
