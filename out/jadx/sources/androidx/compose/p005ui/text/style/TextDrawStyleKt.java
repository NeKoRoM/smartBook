package androidx.compose.p005ui.text.style;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.text.SpanStyleKt;
import androidx.compose.p005ui.util.MathHelpersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle;", "start", "stop", "", "fraction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/style/TextForegroundStyle;Landroidx/compose/ui/text/style/TextForegroundStyle;F)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", "alpha", "c", "(JF)J", "Lkotlin/Function0;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FLkotlin/jvm/functions/Function0;)F", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class TextDrawStyleKt {
    /* JADX INFO: renamed from: b */
    public static final TextForegroundStyle m23457b(TextForegroundStyle textForegroundStyle, TextForegroundStyle textForegroundStyle2, float f3) {
        boolean z2 = textForegroundStyle instanceof BrushStyle;
        if (z2 || (textForegroundStyle2 instanceof BrushStyle)) {
            return (z2 && (textForegroundStyle2 instanceof BrushStyle)) ? TextForegroundStyle.INSTANCE.m23462a((Brush) SpanStyleKt.m22299d(((BrushStyle) textForegroundStyle).mo23307e(), ((BrushStyle) textForegroundStyle2).mo23307e(), f3), MathHelpersKt.m23731b(textForegroundStyle.getAlpha(), textForegroundStyle2.getAlpha(), f3)) : (TextForegroundStyle) SpanStyleKt.m22299d(textForegroundStyle, textForegroundStyle2, f3);
        }
        return TextForegroundStyle.INSTANCE.m23463b(ColorKt.m17854h(textForegroundStyle.getValue(), textForegroundStyle2.getValue(), f3));
    }

    /* JADX INFO: renamed from: c */
    public static final long m23458c(long j3, float f3) {
        return (Float.isNaN(f3) || f3 >= 1.0f) ? j3 : Color.m17826l(j3, Color.m17829o(j3) * f3, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final float m23459d(float f3, Function0 function0) {
        return Float.isNaN(f3) ? ((Number) function0.invoke()).floatValue() : f3;
    }
}
