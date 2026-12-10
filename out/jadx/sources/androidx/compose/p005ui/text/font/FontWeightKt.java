package androidx.compose.p005ui.text.font;

import androidx.compose.p005ui.util.MathHelpersKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/text/font/FontWeight;", "start", "stop", "", "fraction", "a", "(Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontWeight;F)Landroidx/compose/ui/text/font/FontWeight;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FontWeightKt {
    /* JADX INFO: renamed from: a */
    public static final FontWeight m22891a(FontWeight fontWeight, FontWeight fontWeight2, float f3) {
        return new FontWeight(RangesKt.m151912m(MathHelpersKt.m23732c(fontWeight.m22881j(), fontWeight2.m22881j(), f3), 1, 1000));
    }
}
