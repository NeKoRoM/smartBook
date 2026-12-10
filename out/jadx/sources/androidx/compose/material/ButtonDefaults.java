package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001d\u0010\"\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010!R\u001d\u0010$\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\u001c\u0010!R\u001d\u0010&\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b%\u0010!R\u001d\u0010)\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010!R\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010!R\u001a\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b-\u0010\u0017R\u0017\u00100\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b#\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, m150671d2 = {"Landroidx/compose/material/ButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "Landroidx/compose/material/ButtonElevation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonElevation;", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "disabledBackgroundColor", "disabledContentColor", "Landroidx/compose/material/ButtonColors;", "a", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonColors;", "g", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonColors;", "F", "ButtonHorizontalPadding", "c", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/PaddingValues;", "()Landroidx/compose/foundation/layout/PaddingValues;", "ContentPadding", "e", "()F", "MinWidth", "f", "MinHeight", "getIconSize-D9Ej5fM", "IconSize", "h", "getIconSpacing-D9Ej5fM", "IconSpacing", "i", "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", "j", "TextButtonHorizontalPadding", CampaignEx.JSON_KEY_AD_K, "TextButtonContentPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final ButtonDefaults f12626a = new ButtonDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ButtonHorizontalPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final PaddingValues ContentPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float OutlinedBorderSize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final PaddingValues TextButtonContentPadding;

    static {
        float fM23553h = C1840Dp.m23553h(16);
        ButtonHorizontalPadding = fM23553h;
        float f3 = 8;
        float fM23553h2 = C1840Dp.m23553h(f3);
        ButtonVerticalPadding = fM23553h2;
        PaddingValues paddingValuesM5386d = PaddingKt.m5386d(fM23553h, fM23553h2, fM23553h, fM23553h2);
        ContentPadding = paddingValuesM5386d;
        MinWidth = C1840Dp.m23553h(64);
        MinHeight = C1840Dp.m23553h(36);
        IconSize = C1840Dp.m23553h(18);
        IconSpacing = C1840Dp.m23553h(f3);
        OutlinedBorderSize = C1840Dp.m23553h(1);
        float fM23553h3 = C1840Dp.m23553h(f3);
        TextButtonHorizontalPadding = fM23553h3;
        TextButtonContentPadding = PaddingKt.m5386d(fM23553h3, paddingValuesM5386d.getTop(), fM23553h3, paddingValuesM5386d.getBottom());
    }

    private ButtonDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ButtonColors m9328a(long j3, long j4, long j5, long j6, Composer composer, int i3, int i4) {
        long jM17853g;
        long jM9416j = (i4 & 1) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j3;
        long jM9434b = (i4 & 2) != 0 ? ColorsKt.m9434b(jM9416j, composer, i3 & 14) : j4;
        if ((i4 & 4) != 0) {
            MaterialTheme materialTheme = MaterialTheme.f13391a;
            jM17853g = ColorKt.m17853g(Color.m17826l(materialTheme.m9756a(composer, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.m9756a(composer, 6).m9420n());
        } else {
            jM17853g = j5;
        }
        long jM17826l = (i4 & 8) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j6;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1870371134, i3, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:413)");
        }
        DefaultButtonColors defaultButtonColors = new DefaultButtonColors(jM9416j, jM9434b, jM17853g, jM17826l, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultButtonColors;
    }

    /* JADX INFO: renamed from: b */
    public final ButtonElevation m9329b(float f3, float f4, float f5, float f6, float f7, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = C1840Dp.m23553h(2);
        }
        float f8 = f3;
        if ((i4 & 2) != 0) {
            f4 = C1840Dp.m23553h(8);
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = C1840Dp.m23553h(0);
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = C1840Dp.m23553h(4);
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = C1840Dp.m23553h(4);
        }
        float f12 = f7;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-737170518, i3, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:378)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14939t(f8)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14939t(f9)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14939t(f10)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.mo14939t(f11)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.mo14939t(f12)) || (i3 & 24576) == 16384);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new DefaultButtonElevation(f8, f9, f10, f11, f12, null);
            composer.mo14902E(objMo14909L);
        }
        DefaultButtonElevation defaultButtonElevation = (DefaultButtonElevation) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultButtonElevation;
    }

    /* JADX INFO: renamed from: c */
    public final PaddingValues m9330c() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: d */
    public final float m9331d() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: e */
    public final float m9332e() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: f */
    public final PaddingValues m9333f() {
        return TextButtonContentPadding;
    }

    /* JADX INFO: renamed from: g */
    public final ButtonColors m9334g(long j3, long j4, long j5, Composer composer, int i3, int i4) {
        long jM17841e = (i4 & 1) != 0 ? Color.INSTANCE.m17841e() : j3;
        long jM9416j = (i4 & 2) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j4;
        long jM17826l = (i4 & 4) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j5;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(182742216, i3, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:455)");
        }
        DefaultButtonColors defaultButtonColors = new DefaultButtonColors(jM17841e, jM9416j, jM17841e, jM17826l, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultButtonColors;
    }
}
