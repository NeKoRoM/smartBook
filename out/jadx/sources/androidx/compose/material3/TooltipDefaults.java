package androidx.compose.material3;

import androidx.compose.material3.tokens.PlainTooltipTokens;
import androidx.compose.material3.tokens.RichTooltipTokens;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpKt;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00168Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00168Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010 \u001a\u00020\u0004*\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m150671d2 = {"Landroidx/compose/material3/TooltipDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/RichTooltipColors;", "g", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RichTooltipColors;", "Landroidx/compose/ui/unit/Dp;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/window/PopupPositionProvider;", "f", "(FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/DpSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getCaretSize-MYxV2XQ", "()J", "caretSize", "Landroidx/compose/ui/graphics/Shape;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;I)J", "plainTooltipContainerColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "plainTooltipContentColor", "e", "richTooltipContainerShape", "Landroidx/compose/material3/ColorScheme;", "a", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RichTooltipColors;", "defaultRichTooltipColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TooltipDefaults {

    /* JADX INFO: renamed from: a */
    public static final TooltipDefaults f21825a = new TooltipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long caretSize = DpKt.m23564b(C1840Dp.m23553h(16), C1840Dp.m23553h(8));

    private TooltipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final RichTooltipColors m13366a(ColorScheme colorScheme) {
        RichTooltipColors defaultRichTooltipColorsCached = colorScheme.getDefaultRichTooltipColorsCached();
        if (defaultRichTooltipColorsCached != null) {
            return defaultRichTooltipColorsCached;
        }
        RichTooltipTokens richTooltipTokens = RichTooltipTokens.f24033a;
        RichTooltipColors richTooltipColors = new RichTooltipColors(ColorSchemeKt.m11249e(colorScheme, richTooltipTokens.m14568c()), ColorSchemeKt.m11249e(colorScheme, richTooltipTokens.m14573h()), ColorSchemeKt.m11249e(colorScheme, richTooltipTokens.m14571f()), ColorSchemeKt.m11249e(colorScheme, richTooltipTokens.m14566a()), null);
        colorScheme.m11194e1(richTooltipColors);
        return richTooltipColors;
    }

    /* JADX INFO: renamed from: b */
    public final long m13367b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(102696215, i3, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:244)");
        }
        long jM11251g = ColorSchemeKt.m11251g(PlainTooltipTokens.f23976a.m14543a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: c */
    public final Shape m13368c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(49570325, i3, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:240)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(PlainTooltipTokens.f23976a.m14544b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: d */
    public final long m13369d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1982928937, i3, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:248)");
        }
        long jM11251g = ColorSchemeKt.m11251g(PlainTooltipTokens.f23976a.m14545c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: e */
    public final Shape m13370e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1138709783, i3, -1, "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:252)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(RichTooltipTokens.f24033a.m14570e(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: f */
    public final PopupPositionProvider m13371f(float f3, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = TooltipKt.m13382j();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1047866909, i3, -1, "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:302)");
        }
        final int iMo4391b1 = ((Density) composer.mo14900C(CompositionLocalsKt.m21159e())).mo4391b1(f3);
        boolean zMo14940u = composer.mo14940u(iMo4391b1);
        Object objMo14909L = composer.mo14909L();
        if (zMo14940u || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new PopupPositionProvider() { // from class: androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1
                @Override // androidx.compose.p005ui.window.PopupPositionProvider
                /* JADX INFO: renamed from: a */
                public long mo4326a(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
                    int i5 = anchorBounds.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() + ((anchorBounds.m23625l() - IntSize.m23637g(popupContentSize)) / 2);
                    int top = (anchorBounds.getTop() - IntSize.m23636f(popupContentSize)) - iMo4391b1;
                    if (top < 0) {
                        top = iMo4391b1 + anchorBounds.getBottom();
                    }
                    return IntOffsetKt.m23610a(i5, top);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 tooltipDefaults$rememberPlainTooltipPositionProvider$1$1 = (TooltipDefaults$rememberPlainTooltipPositionProvider$1$1) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return tooltipDefaults$rememberPlainTooltipPositionProvider$1$1;
    }

    /* JADX INFO: renamed from: g */
    public final RichTooltipColors m13372g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1622312141, i3, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:261)");
        }
        RichTooltipColors richTooltipColorsM13366a = m13366a(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return richTooltipColorsM13366a;
    }
}
