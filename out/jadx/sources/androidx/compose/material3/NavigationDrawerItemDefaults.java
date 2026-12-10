package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.NavigationDrawerTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material3/NavigationDrawerItemDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "selectedContainerColor", "unselectedContainerColor", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedBadgeColor", "unselectedBadgeColor", "Landroidx/compose/material3/NavigationDrawerItemColors;", "a", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/NavigationDrawerItemColors;", "Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/PaddingValues;", "getItemPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "ItemPadding", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationDrawerItemDefaults {

    /* JADX INFO: renamed from: a */
    public static final NavigationDrawerItemDefaults f18793a = new NavigationDrawerItemDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final PaddingValues ItemPadding = PaddingKt.m5385c(C1840Dp.m23553h(12), 0.0f, 2, null);

    private NavigationDrawerItemDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final NavigationDrawerItemColors m12183a(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, Composer composer, int i3, int i4) {
        long jM11251g = (i4 & 1) != 0 ? ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14377b(), composer, 6) : j3;
        long jM17841e = (i4 & 2) != 0 ? Color.INSTANCE.m17841e() : j4;
        long jM11251g2 = (i4 & 4) != 0 ? ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14376a(), composer, 6) : j5;
        long jM11251g3 = (i4 & 8) != 0 ? ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14383h(), composer, 6) : j6;
        long jM11251g4 = (i4 & 16) != 0 ? ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14380e(), composer, 6) : j7;
        long jM11251g5 = (i4 & 32) != 0 ? ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14384i(), composer, 6) : j8;
        long j11 = (i4 & 64) != 0 ? jM11251g4 : j9;
        long j12 = (i4 & 128) != 0 ? jM11251g5 : j10;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1574983348, i3, -1, "androidx.compose.material3.NavigationDrawerItemDefaults.colors (NavigationDrawer.kt:1023)");
        }
        DefaultDrawerItemsColor defaultDrawerItemsColor = new DefaultDrawerItemsColor(jM11251g2, jM11251g3, jM11251g4, jM11251g5, jM11251g, jM17841e, j11, j12, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultDrawerItemsColor;
    }
}
