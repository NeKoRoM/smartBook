package androidx.compose.material3;

import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/material3/ListItemDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "containerColor", "headlineColor", "leadingIconColor", "overlineColor", "supportingColor", "trailingIconColor", "disabledHeadlineColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "Landroidx/compose/material3/ListItemColors;", "a", "(JJJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ListItemColors;", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "Elevation", "Landroidx/compose/ui/graphics/Shape;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ListItemDefaults {

    /* JADX INFO: renamed from: a */
    public static final ListItemDefaults f18342a = new ListItemDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Elevation = ListTokens.f23524a.m14336b();

    private ListItemDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ListItemColors m11950a(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM17826l2;
        long jM17826l3;
        long jM11251g = (i4 & 1) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14335a(), composer, 6) : j3;
        long jM11251g2 = (i4 & 2) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14344j(), composer, 6) : j4;
        long jM11251g3 = (i4 & 4) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14346l(), composer, 6) : j5;
        long jM11251g4 = (i4 & 8) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14349o(), composer, 6) : j6;
        long jM11251g5 = (i4 & 16) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14351q(), composer, 6) : j7;
        long jM11251g6 = (i4 & 32) != 0 ? ColorSchemeKt.m11251g(ListTokens.f23524a.m14354t(), composer, 6) : j8;
        if ((i4 & 64) != 0) {
            ListTokens listTokens = ListTokens.f23524a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(listTokens.m14338d(), composer, 6), listTokens.m14339e(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j9;
        }
        if ((i4 & 128) != 0) {
            ListTokens listTokens2 = ListTokens.f23524a;
            jM17826l2 = Color.m17826l(ColorSchemeKt.m11251g(listTokens2.m14340f(), composer, 6), listTokens2.m14341g(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j10;
        }
        if ((i4 & 256) != 0) {
            ListTokens listTokens3 = ListTokens.f23524a;
            jM17826l3 = Color.m17826l(ColorSchemeKt.m11251g(listTokens3.m14342h(), composer, 6), listTokens3.m14343i(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l3 = j11;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-352515689, i3, -1, "androidx.compose.material3.ListItemDefaults.colors (ListItem.kt:582)");
        }
        ListItemColors listItemColors = new ListItemColors(jM11251g, jM11251g2, jM11251g3, jM11251g4, jM11251g5, jM11251g6, jM17826l, jM17826l2, jM17826l3, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return listItemColors;
    }

    /* JADX INFO: renamed from: b */
    public final float m11951b() {
        return Elevation;
    }

    /* JADX INFO: renamed from: c */
    public final Shape m11952c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-496871597, i3, -1, "androidx.compose.material3.ListItemDefaults.<get-shape> (ListItem.kt:535)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(ListTokens.f23524a.m14337c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }
}
