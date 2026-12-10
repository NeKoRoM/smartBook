package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.ElevatedCardTokens;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.material3.tokens.OutlinedCardTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJN\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJN\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010!\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0018\u0010%\u001a\u00020\u0010*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0018\u0010'\u001a\u00020\u0010*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0018\u0010)\u001a\u00020\u0010*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m150671d2 = {"Landroidx/compose/material3/CardDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/CardElevation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardElevation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "m", "Landroidx/compose/material3/CardColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CardColors;", "c", "l", "", "enabled", "Landroidx/compose/foundation/BorderStroke;", CampaignEx.JSON_KEY_AD_K, "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "Landroidx/compose/ui/graphics/Shape;", "j", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "h", "elevatedShape", "i", "outlinedShape", "Landroidx/compose/material3/ColorScheme;", "e", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CardColors;", "defaultCardColors", "f", "defaultElevatedCardColors", "g", "defaultOutlinedCardColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CardDefaults {

    /* JADX INFO: renamed from: a */
    public static final CardDefaults f16459a = new CardDefaults();

    private CardDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final CardColors m10993a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1876034303, i3, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:476)");
        }
        CardColors cardColorsM10997e = m10997e(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardColorsM10997e;
    }

    /* JADX INFO: renamed from: b */
    public final CardElevation m10994b(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = FilledCardTokens.f23214a.m14198b();
        }
        if ((i4 & 2) != 0) {
            f4 = FilledCardTokens.f23214a.m14206j();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = FilledCardTokens.f23214a.m14204h();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = FilledCardTokens.f23214a.m14205i();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = FilledCardTokens.f23214a.m14203g();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = FilledCardTokens.f23214a.m14201e();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-574898487, i3, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:405)");
        }
        CardElevation cardElevation = new CardElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardElevation;
    }

    /* JADX INFO: renamed from: c */
    public final CardColors m10995c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1610137975, i3, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:522)");
        }
        CardColors cardColorsM10998f = m10998f(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardColorsM10998f;
    }

    /* JADX INFO: renamed from: d */
    public final CardElevation m10996d(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = ElevatedCardTokens.f23010a.m14155b();
        }
        if ((i4 & 2) != 0) {
            f4 = ElevatedCardTokens.f23010a.m14163j();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = ElevatedCardTokens.f23010a.m14161h();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = ElevatedCardTokens.f23010a.m14162i();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = ElevatedCardTokens.f23010a.m14160g();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = ElevatedCardTokens.f23010a.m14158e();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1154241939, i3, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:434)");
        }
        CardElevation cardElevation = new CardElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardElevation;
    }

    /* JADX INFO: renamed from: e */
    public final CardColors m10997e(ColorScheme colorScheme) {
        CardColors defaultCardColorsCached = colorScheme.getDefaultCardColorsCached();
        if (defaultCardColorsCached != null) {
            return defaultCardColorsCached;
        }
        FilledCardTokens filledCardTokens = FilledCardTokens.f23214a;
        CardColors cardColors = new CardColors(ColorSchemeKt.m11249e(colorScheme, filledCardTokens.m14197a()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledCardTokens.m14197a())), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledCardTokens.m14200d()), filledCardTokens.m14202f(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filledCardTokens.m14197a())), Color.m17826l(ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, filledCardTokens.m14197a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11129A0(cardColors);
        return cardColors;
    }

    /* JADX INFO: renamed from: f */
    public final CardColors m10998f(ColorScheme colorScheme) {
        CardColors defaultElevatedCardColorsCached = colorScheme.getDefaultElevatedCardColorsCached();
        if (defaultElevatedCardColorsCached != null) {
            return defaultElevatedCardColorsCached;
        }
        ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.f23010a;
        CardColors cardColors = new CardColors(ColorSchemeKt.m11249e(colorScheme, elevatedCardTokens.m14154a()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, elevatedCardTokens.m14154a())), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, elevatedCardTokens.m14157d()), elevatedCardTokens.m14159f(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, elevatedCardTokens.m14157d())), Color.m17826l(ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, elevatedCardTokens.m14154a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11141G0(cardColors);
        return cardColors;
    }

    /* JADX INFO: renamed from: g */
    public final CardColors m10999g(ColorScheme colorScheme) {
        CardColors defaultOutlinedCardColorsCached = colorScheme.getDefaultOutlinedCardColorsCached();
        if (defaultOutlinedCardColorsCached != null) {
            return defaultOutlinedCardColorsCached;
        }
        OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.f23759a;
        CardColors cardColors = new CardColors(ColorSchemeKt.m11249e(colorScheme, outlinedCardTokens.m14407a()), ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, outlinedCardTokens.m14407a())), ColorSchemeKt.m11249e(colorScheme, outlinedCardTokens.m14407a()), Color.m17826l(ColorSchemeKt.m11246b(colorScheme, ColorSchemeKt.m11249e(colorScheme, outlinedCardTokens.m14407a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11179Z0(cardColors);
        return cardColors;
    }

    /* JADX INFO: renamed from: h */
    public final Shape m11000h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-133496185, i3, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:380)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(ElevatedCardTokens.f23010a.m14156c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: i */
    public final Shape m11001i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1095404023, i3, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:384)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(OutlinedCardTokens.f23759a.m14409c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: j */
    public final Shape m11002j(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1266660211, i3, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:376)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(FilledCardTokens.f23214a.m14199c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: k */
    public final BorderStroke m11003k(boolean z2, Composer composer, int i3, int i4) {
        long jM17853g;
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-392936593, i3, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:617)");
        }
        if (z2) {
            composer.mo14936q(-134409770);
            jM17853g = ColorSchemeKt.m11251g(OutlinedCardTokens.f23759a.m14413g(), composer, 6);
            composer.mo14933n();
        } else {
            composer.mo14936q(-134330379);
            jM17853g = ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11251g(OutlinedCardTokens.f23759a.m14411e(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11251g(ElevatedCardTokens.f23010a.m14154a(), composer, 6));
            composer.mo14933n();
        }
        boolean zMo14941v = composer.mo14941v(jM17853g);
        Object objMo14909L = composer.mo14909L();
        if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = BorderStrokeKt.m3936a(OutlinedCardTokens.f23759a.m14414h(), jM17853g);
            composer.mo14902E(objMo14909L);
        }
        BorderStroke borderStroke = (BorderStroke) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStroke;
    }

    /* JADX INFO: renamed from: l */
    public final CardColors m11004l(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1204388929, i3, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:571)");
        }
        CardColors cardColorsM10999g = m10999g(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardColorsM10999g;
    }

    /* JADX INFO: renamed from: m */
    public final CardElevation m11005m(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = OutlinedCardTokens.f23759a.m14408b();
        }
        float f9 = (i4 & 2) != 0 ? f3 : f4;
        float f10 = (i4 & 4) != 0 ? f3 : f5;
        float f11 = (i4 & 8) != 0 ? f3 : f6;
        if ((i4 & 16) != 0) {
            f7 = OutlinedCardTokens.f23759a.m14412f();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = OutlinedCardTokens.f23759a.m14410d();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-97678773, i3, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:463)");
        }
        CardElevation cardElevation = new CardElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cardElevation;
    }
}
