package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJl\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001a\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001c\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\u001f\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001d\u0010\"\u001a\u00020\u00168\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material/ChipDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "Landroidx/compose/material/ChipColors;", "a", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ChipColors;", "leadingIconColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "Landroidx/compose/material/SelectableChipColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/SelectableChipColors;", "Landroidx/compose/ui/unit/Dp;", "F", "c", "()F", "MinHeight", "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLeadingIconSize-D9Ej5fM", "LeadingIconSize", "e", "getSelectedIconSize-D9Ej5fM", "SelectedIconSize", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalMaterialApi
@SourceDebugExtension
public final class ChipDefaults {

    /* JADX INFO: renamed from: a */
    public static final ChipDefaults f12698a = new ChipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(32);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float OutlinedBorderSize = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float LeadingIconSize = C1840Dp.m23553h(20);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float SelectedIconSize = C1840Dp.m23553h(18);

    private ChipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ChipColors m9382a(long j3, long j4, long j5, long j6, long j7, long j8, Composer composer, int i3, int i4) {
        long jM17853g;
        long jM17853g2;
        long jM17826l;
        long jM17826l2;
        if ((i4 & 1) != 0) {
            MaterialTheme materialTheme = MaterialTheme.f13391a;
            jM17853g = ColorKt.m17853g(Color.m17826l(materialTheme.m9756a(composer, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.m9756a(composer, 6).m9420n());
        } else {
            jM17853g = j3;
        }
        long jM17826l3 = (i4 & 2) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long jM17826l4 = (i4 & 4) != 0 ? Color.m17826l(jM17826l3, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j5;
        if ((i4 & 8) != 0) {
            MaterialTheme materialTheme2 = MaterialTheme.f13391a;
            jM17853g2 = ColorKt.m17853g(Color.m17826l(materialTheme2.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme2.m9756a(composer, 6).m9420n());
        } else {
            jM17853g2 = j6;
        }
        if ((i4 & 16) != 0) {
            jM17826l = Color.m17826l(jM17826l3, ContentAlpha.f12829a.m9478b(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j7;
        }
        if ((i4 & 32) != 0) {
            jM17826l2 = Color.m17826l(jM17826l4, ContentAlpha.f12829a.m9478b(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j8;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1838505436, i3, -1, "androidx.compose.material.ChipDefaults.chipColors (Chip.kt:404)");
        }
        DefaultChipColors defaultChipColors = new DefaultChipColors(jM17853g, jM17826l3, jM17826l4, jM17853g2, jM17826l, jM17826l2, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultChipColors;
    }

    /* JADX INFO: renamed from: b */
    public final SelectableChipColors m9383b(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i3, int i4) {
        long jM17853g;
        long jM17853g2;
        long jM17826l;
        long jM17826l2;
        if ((i4 & 1) != 0) {
            MaterialTheme materialTheme = MaterialTheme.f13391a;
            jM17853g = ColorKt.m17853g(Color.m17826l(materialTheme.m9756a(composer, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme.m9756a(composer, 6).m9420n());
        } else {
            jM17853g = j3;
        }
        long jM17826l3 = (i4 & 2) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long jM17826l4 = (i4 & 4) != 0 ? Color.m17826l(jM17826l3, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j5;
        if ((i4 & 8) != 0) {
            MaterialTheme materialTheme2 = MaterialTheme.f13391a;
            jM17853g2 = ColorKt.m17853g(Color.m17826l(materialTheme2.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), materialTheme2.m9756a(composer, 6).m9420n());
        } else {
            jM17853g2 = j6;
        }
        if ((i4 & 16) != 0) {
            jM17826l = Color.m17826l(jM17826l3, ContentAlpha.f12829a.m9478b(composer, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j7;
        }
        if ((i4 & 32) != 0) {
            jM17826l2 = Color.m17826l(jM17826l4, ContentAlpha.f12829a.m9478b(composer, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j8;
        }
        long jM17853g3 = (i4 & 64) != 0 ? ColorKt.m17853g(Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), jM17853g) : j9;
        long jM17853g4 = (i4 & 128) != 0 ? ColorKt.m17853g(Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM17826l3) : j10;
        long jM17853g5 = (i4 & 256) != 0 ? ColorKt.m17853g(Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jM17826l4) : j11;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(830140629, i3, -1, "androidx.compose.material.ChipDefaults.filterChipColors (Chip.kt:484)");
        }
        DefaultSelectableChipColors defaultSelectableChipColors = new DefaultSelectableChipColors(jM17853g, jM17826l3, jM17826l4, jM17853g2, jM17826l, jM17826l2, jM17853g3, jM17853g4, jM17853g5, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultSelectableChipColors;
    }

    /* JADX INFO: renamed from: c */
    public final float m9384c() {
        return MinHeight;
    }
}
