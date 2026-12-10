package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.ElevatedButtonTokens;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.material3.tokens.FilledTonalButtonTokens;
import androidx.compose.material3.tokens.OutlinedButtonTokens;
import androidx.compose.material3.tokens.TextButtonTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J:\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006J:\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\rJD\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJD\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001bJD\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010!\u001a\u00020 2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010#R\u001a\u0010%\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0017\u0010-\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b,\u0010)R\u001a\u0010.\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0017\u00100\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b/\u0010)R\u001a\u00102\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b1\u0010#R\u0017\u00105\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u0010)R\u001d\u00109\u001a\u00020\u00138\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b7\u00108R\u001d\u0010<\u001a\u00020\u00138\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b:\u0010#\u001a\u0004\b;\u00108R\u001d\u0010?\u001a\u00020\u00138\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b>\u00108R\u001d\u0010B\u001a\u00020\u00138\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b@\u0010#\u001a\u0004\bA\u00108R\u0011\u0010F\u001a\u00020C8G¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0011\u0010G\u001a\u00020C8G¢\u0006\u0006\u001a\u0004\b@\u0010ER\u0011\u0010I\u001a\u00020C8G¢\u0006\u0006\u001a\u0004\bH\u0010ER\u0011\u0010K\u001a\u00020C8G¢\u0006\u0006\u001a\u0004\bJ\u0010ER\u0011\u0010M\u001a\u00020C8G¢\u0006\u0006\u001a\u0004\bL\u0010ER\u0018\u0010P\u001a\u00020\u0004*\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010OR\u0018\u0010Q\u001a\u00020\u0004*\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010OR\u0018\u0010R\u001a\u00020\u0004*\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010OR\u0018\u0010S\u001a\u00020\u0004*\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010OR\u0018\u0010T\u001a\u00020\u0004*\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010O\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m150671d2 = {"Landroidx/compose/material3/ButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/ButtonColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ButtonColors;", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "x", "y", "z", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Landroidx/compose/material3/ButtonElevation;", "c", "(FFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonElevation;", "e", "g", "", "enabled", "Landroidx/compose/foundation/BorderStroke;", "w", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "F", "ButtonHorizontalPadding", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "h", "()Landroidx/compose/foundation/layout/PaddingValues;", "ContentPadding", "ButtonWithIconHorizontalStartPadding", "getButtonWithIconContentPadding", "ButtonWithIconContentPadding", "TextButtonHorizontalPadding", "u", "TextButtonContentPadding", "i", "TextButtonWithIconHorizontalEndPadding", "j", "getTextButtonWithIconContentPadding", "TextButtonWithIconContentPadding", CampaignEx.JSON_KEY_AD_K, "r", "()F", "MinWidth", "l", CampaignEx.JSON_KEY_AD_Q, "MinHeight", "m", "getIconSize-D9Ej5fM", "IconSize", C13832nb.f102296q, TtmlNode.TAG_P, "IconSpacing", "Landroidx/compose/ui/graphics/Shape;", "t", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "elevatedShape", "o", "filledTonalShape", "s", "outlinedShape", "v", "textShape", "Landroidx/compose/material3/ColorScheme;", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ButtonColors;", "defaultButtonColors", "defaultElevatedButtonColors", "defaultFilledTonalButtonColors", "defaultOutlinedButtonColors", "defaultTextButtonColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final ButtonDefaults f16358a = new ButtonDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ButtonHorizontalPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final PaddingValues ContentPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float ButtonWithIconHorizontalStartPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final PaddingValues ButtonWithIconContentPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final PaddingValues TextButtonContentPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float TextButtonWithIconHorizontalEndPadding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final PaddingValues TextButtonWithIconContentPadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: o */
    public static final int f16372o = 0;

    static {
        float fM23553h = C1840Dp.m23553h(24);
        ButtonHorizontalPadding = fM23553h;
        float f3 = 8;
        float fM23553h2 = C1840Dp.m23553h(f3);
        ButtonVerticalPadding = fM23553h2;
        PaddingValues paddingValuesM5386d = PaddingKt.m5386d(fM23553h, fM23553h2, fM23553h, fM23553h2);
        ContentPadding = paddingValuesM5386d;
        float f4 = 16;
        float fM23553h3 = C1840Dp.m23553h(f4);
        ButtonWithIconHorizontalStartPadding = fM23553h3;
        ButtonWithIconContentPadding = PaddingKt.m5386d(fM23553h3, fM23553h2, fM23553h, fM23553h2);
        float fM23553h4 = C1840Dp.m23553h(12);
        TextButtonHorizontalPadding = fM23553h4;
        TextButtonContentPadding = PaddingKt.m5386d(fM23553h4, paddingValuesM5386d.getTop(), fM23553h4, paddingValuesM5386d.getBottom());
        float fM23553h5 = C1840Dp.m23553h(f4);
        TextButtonWithIconHorizontalEndPadding = fM23553h5;
        TextButtonWithIconContentPadding = PaddingKt.m5386d(fM23553h4, paddingValuesM5386d.getTop(), fM23553h5, paddingValuesM5386d.getBottom());
        MinWidth = C1840Dp.m23553h(58);
        MinHeight = C1840Dp.m23553h(40);
        IconSize = FilledButtonTokens.f23192a.m14194i();
        IconSpacing = C1840Dp.m23553h(f3);
    }

    private ButtonDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ButtonColors m10942a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1449248637, i3, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:564)");
        }
        ButtonColors buttonColorsM10950i = m10950i(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10950i;
    }

    /* JADX INFO: renamed from: b */
    public final ButtonColors m10943b(long j3, long j4, long j5, long j6, Composer composer, int i3, int i4) {
        long jM17842f = (i4 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i4 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-339300779, i3, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:582)");
        }
        ButtonColors buttonColorsM10941c = m10950i(MaterialTheme.f18408a.m12007a(composer, 6)).m10941c(jM17842f, jM17842f2, jM17842f3, jM17842f4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10941c;
    }

    /* JADX INFO: renamed from: c */
    public final ButtonElevation m10944c(float f3, float f4, float f5, float f6, float f7, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = FilledButtonTokens.f23192a.m14187b();
        }
        if ((i4 & 2) != 0) {
            f4 = FilledButtonTokens.f23192a.m14196k();
        }
        float f8 = f4;
        if ((i4 & 4) != 0) {
            f5 = FilledButtonTokens.f23192a.m14192g();
        }
        float f9 = f5;
        if ((i4 & 8) != 0) {
            f6 = FilledButtonTokens.f23192a.m14193h();
        }
        float f10 = f6;
        if ((i4 & 16) != 0) {
            f7 = FilledButtonTokens.f23192a.m14190e();
        }
        float f11 = f7;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1827791191, i3, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:802)");
        }
        ButtonElevation buttonElevation = new ButtonElevation(f3, f8, f9, f10, f11, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonElevation;
    }

    /* JADX INFO: renamed from: d */
    public final ButtonColors m10945d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2025043443, i3, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonColors (Button.kt:609)");
        }
        ButtonColors buttonColorsM10951j = m10951j(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10951j;
    }

    /* JADX INFO: renamed from: e */
    public final ButtonElevation m10946e(float f3, float f4, float f5, float f6, float f7, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = ElevatedButtonTokens.f22984a.m14143b();
        }
        if ((i4 & 2) != 0) {
            f4 = ElevatedButtonTokens.f22984a.m14153l();
        }
        float f8 = f4;
        if ((i4 & 4) != 0) {
            f5 = ElevatedButtonTokens.f22984a.m14150i();
        }
        float f9 = f5;
        if ((i4 & 8) != 0) {
            f6 = ElevatedButtonTokens.f22984a.m14151j();
        }
        float f10 = f6;
        if ((i4 & 16) != 0) {
            f7 = ElevatedButtonTokens.f22984a.m14146e();
        }
        float f11 = f7;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1065482445, i3, -1, "androidx.compose.material3.ButtonDefaults.elevatedButtonElevation (Button.kt:829)");
        }
        ButtonElevation buttonElevation = new ButtonElevation(f3, f8, f9, f10, f11, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonElevation;
    }

    /* JADX INFO: renamed from: f */
    public final ButtonColors m10947f(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(824987837, i3, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonColors (Button.kt:655)");
        }
        ButtonColors buttonColorsM10952k = m10952k(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10952k;
    }

    /* JADX INFO: renamed from: g */
    public final ButtonElevation m10948g(float f3, float f4, float f5, float f6, float f7, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = FilledTonalButtonTokens.f23320a.m14256b();
        }
        if ((i4 & 2) != 0) {
            f4 = FilledTonalButtonTokens.f23320a.m14263i();
        }
        float f8 = f4;
        if ((i4 & 4) != 0) {
            f5 = FilledTonalButtonTokens.f23320a.m14260f();
        }
        float f9 = f5;
        if ((i4 & 8) != 0) {
            f6 = FilledTonalButtonTokens.f23320a.m14261g();
        }
        float f10 = f6;
        if ((i4 & 16) != 0) {
            f7 = C1840Dp.m23553h(0);
        }
        float f11 = f7;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(5982871, i3, -1, "androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation (Button.kt:859)");
        }
        ButtonElevation buttonElevation = new ButtonElevation(f3, f8, f9, f10, f11, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonElevation;
    }

    /* JADX INFO: renamed from: h */
    public final PaddingValues m10949h() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: i */
    public final ButtonColors m10950i(ColorScheme colorScheme) {
        ButtonColors defaultButtonColorsCached = colorScheme.getDefaultButtonColorsCached();
        if (defaultButtonColorsCached != null) {
            return defaultButtonColorsCached;
        }
        FilledButtonTokens filledButtonTokens = FilledButtonTokens.f23192a;
        ButtonColors buttonColors = new ButtonColors(ColorSchemeKt.m11249e(colorScheme, filledButtonTokens.m14186a()), ColorSchemeKt.m11249e(colorScheme, filledButtonTokens.m14195j()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledButtonTokens.m14189d()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledButtonTokens.m14191f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11244z0(buttonColors);
        return buttonColors;
    }

    /* JADX INFO: renamed from: j */
    public final ButtonColors m10951j(ColorScheme colorScheme) {
        ButtonColors defaultElevatedButtonColorsCached = colorScheme.getDefaultElevatedButtonColorsCached();
        if (defaultElevatedButtonColorsCached != null) {
            return defaultElevatedButtonColorsCached;
        }
        ElevatedButtonTokens elevatedButtonTokens = ElevatedButtonTokens.f22984a;
        ButtonColors buttonColors = new ButtonColors(ColorSchemeKt.m11249e(colorScheme, elevatedButtonTokens.m14142a()), ColorSchemeKt.m11249e(colorScheme, elevatedButtonTokens.m14152k()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, elevatedButtonTokens.m14145d()), elevatedButtonTokens.m14147f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, elevatedButtonTokens.m14148g()), elevatedButtonTokens.m14149h(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11139F0(buttonColors);
        return buttonColors;
    }

    /* JADX INFO: renamed from: k */
    public final ButtonColors m10952k(ColorScheme colorScheme) {
        ButtonColors defaultFilledTonalButtonColorsCached = colorScheme.getDefaultFilledTonalButtonColorsCached();
        if (defaultFilledTonalButtonColorsCached != null) {
            return defaultFilledTonalButtonColorsCached;
        }
        FilledTonalButtonTokens filledTonalButtonTokens = FilledTonalButtonTokens.f23320a;
        ButtonColors buttonColors = new ButtonColors(ColorSchemeKt.m11249e(colorScheme, filledTonalButtonTokens.m14255a()), ColorSchemeKt.m11249e(colorScheme, filledTonalButtonTokens.m14262h()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalButtonTokens.m14258d()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filledTonalButtonTokens.m14259e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11153M0(buttonColors);
        return buttonColors;
    }

    /* JADX INFO: renamed from: l */
    public final ButtonColors m10953l(ColorScheme colorScheme) {
        ButtonColors defaultOutlinedButtonColorsCached = colorScheme.getDefaultOutlinedButtonColorsCached();
        if (defaultOutlinedButtonColorsCached != null) {
            return defaultOutlinedButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.f23738a;
        ButtonColors buttonColors = new ButtonColors(jM17841e, ColorSchemeKt.m11249e(colorScheme, outlinedButtonTokens.m14404c()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedButtonTokens.m14403b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11177Y0(buttonColors);
        return buttonColors;
    }

    /* JADX INFO: renamed from: m */
    public final ButtonColors m10954m(ColorScheme colorScheme) {
        ButtonColors defaultTextButtonColorsCached = colorScheme.getDefaultTextButtonColorsCached();
        if (defaultTextButtonColorsCached != null) {
            return defaultTextButtonColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        TextButtonTokens textButtonTokens = TextButtonTokens.f24296a;
        ButtonColors buttonColors = new ButtonColors(jM17841e, ColorSchemeKt.m11249e(colorScheme, textButtonTokens.m14678c()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, textButtonTokens.m14677b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11209j1(buttonColors);
        return buttonColors;
    }

    /* JADX INFO: renamed from: n */
    public final Shape m10955n(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2143958791, i3, -1, "androidx.compose.material3.ButtonDefaults.<get-elevatedShape> (Button.kt:546)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(ElevatedButtonTokens.f22984a.m14144c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: o */
    public final Shape m10956o(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-886584987, i3, -1, "androidx.compose.material3.ButtonDefaults.<get-filledTonalShape> (Button.kt:550)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(FilledTonalButtonTokens.f23320a.m14257c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: p */
    public final float m10957p() {
        return IconSpacing;
    }

    /* JADX INFO: renamed from: q */
    public final float m10958q() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: r */
    public final float m10959r() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: s */
    public final Shape m10960s(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2045213065, i3, -1, "androidx.compose.material3.ButtonDefaults.<get-outlinedShape> (Button.kt:554)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(OutlinedButtonTokens.f23738a.m14402a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: t */
    public final Shape m10961t(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1234923021, i3, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:542)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(FilledButtonTokens.f23192a.m14188c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: u */
    public final PaddingValues m10962u() {
        return TextButtonContentPadding;
    }

    /* JADX INFO: renamed from: v */
    public final Shape m10963v(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-349121587, i3, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:558)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(TextButtonTokens.f24296a.m14676a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: w */
    public final BorderStroke m10964w(boolean z2, Composer composer, int i3, int i4) {
        long jM17826l;
        if ((i4 & 1) != 0) {
            z2 = true;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-626854767, i3, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonBorder (Button.kt:889)");
        }
        OutlinedButtonTokens outlinedButtonTokens = OutlinedButtonTokens.f23738a;
        float fM14406e = outlinedButtonTokens.m14406e();
        if (z2) {
            composer.mo14936q(-855870548);
            jM17826l = ColorSchemeKt.m11251g(outlinedButtonTokens.m14405d(), composer, 6);
            composer.mo14933n();
        } else {
            composer.mo14936q(-855783004);
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(outlinedButtonTokens.m14405d(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            composer.mo14933n();
        }
        BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(fM14406e, jM17826l);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStrokeM3936a;
    }

    /* JADX INFO: renamed from: x */
    public final ButtonColors m10965x(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1344886725, i3, -1, "androidx.compose.material3.ButtonDefaults.outlinedButtonColors (Button.kt:701)");
        }
        ButtonColors buttonColorsM10953l = m10953l(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10953l;
    }

    /* JADX INFO: renamed from: y */
    public final ButtonColors m10966y(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1880341584, i3, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:744)");
        }
        ButtonColors buttonColorsM10954m = m10954m(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10954m;
    }

    /* JADX INFO: renamed from: z */
    public final ButtonColors m10967z(long j3, long j4, long j5, long j6, Composer composer, int i3, int i4) {
        long jM17842f = (i4 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i4 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1402274782, i3, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:762)");
        }
        ButtonColors buttonColorsM10941c = m10954m(MaterialTheme.f18408a.m12007a(composer, 6)).m10941c(jM17842f, jM17842f2, jM17842f3, jM17842f4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return buttonColorsM10941c;
    }
}
