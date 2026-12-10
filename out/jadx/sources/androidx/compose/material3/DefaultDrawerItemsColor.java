package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001d\u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001d\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001d\u0010\n\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m150671d2 = {"Landroidx/compose/material3/DefaultDrawerItemsColor;", "Landroidx/compose/material3/NavigationDrawerItemColors;", "Landroidx/compose/ui/graphics/Color;", "selectedIconColor", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedContainerColor", "unselectedContainerColor", "selectedBadgeColor", "unselectedBadgeColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "selected", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getSelectedIconColor-0d7_KjU", "()J", "getUnselectedIconColor-0d7_KjU", "getSelectedTextColor-0d7_KjU", "getUnselectedTextColor-0d7_KjU", "e", "getSelectedContainerColor-0d7_KjU", "f", "getUnselectedContainerColor-0d7_KjU", "g", "getSelectedBadgeColor-0d7_KjU", "h", "getUnselectedBadgeColor-0d7_KjU", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultDrawerItemsColor implements NavigationDrawerItemColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long selectedIconColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long unselectedIconColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long selectedTextColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long unselectedTextColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long selectedContainerColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long unselectedContainerColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long selectedBadgeColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long unselectedBadgeColor;

    private DefaultDrawerItemsColor(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.selectedIconColor = j3;
        this.unselectedIconColor = j4;
        this.selectedTextColor = j5;
        this.unselectedTextColor = j6;
        this.selectedContainerColor = j7;
        this.unselectedContainerColor = j8;
        this.selectedBadgeColor = j9;
        this.unselectedBadgeColor = j10;
    }

    public /* synthetic */ DefaultDrawerItemsColor(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, j4, j5, j6, j7, j8, j9, j10);
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    /* JADX INFO: renamed from: a */
    public State mo11611a(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-433512770);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-433512770, i3, -1, "androidx.compose.material3.DefaultDrawerItemsColor.containerColor (NavigationDrawer.kt:1093)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.selectedContainerColor : this.unselectedContainerColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    /* JADX INFO: renamed from: b */
    public State mo11612b(boolean z2, Composer composer, int i3) {
        composer.mo14936q(-561675044);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-561675044, i3, -1, "androidx.compose.material3.DefaultDrawerItemsColor.badgeColor (NavigationDrawer.kt:1100)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.selectedBadgeColor : this.unselectedBadgeColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    /* JADX INFO: renamed from: c */
    public State mo11613c(boolean z2, Composer composer, int i3) {
        composer.mo14936q(1275109558);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1275109558, i3, -1, "androidx.compose.material3.DefaultDrawerItemsColor.textColor (NavigationDrawer.kt:1088)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.selectedTextColor : this.unselectedTextColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    /* JADX INFO: renamed from: d */
    public State mo11614d(boolean z2, Composer composer, int i3) {
        composer.mo14936q(1141354218);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1141354218, i3, -1, "androidx.compose.material3.DefaultDrawerItemsColor.iconColor (NavigationDrawer.kt:1083)");
        }
        State stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(z2 ? this.selectedIconColor : this.unselectedIconColor), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateM15832o;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultDrawerItemsColor)) {
            return false;
        }
        DefaultDrawerItemsColor defaultDrawerItemsColor = (DefaultDrawerItemsColor) other;
        if (Color.m17828n(this.selectedIconColor, defaultDrawerItemsColor.selectedIconColor) && Color.m17828n(this.unselectedIconColor, defaultDrawerItemsColor.unselectedIconColor) && Color.m17828n(this.selectedTextColor, defaultDrawerItemsColor.selectedTextColor) && Color.m17828n(this.unselectedTextColor, defaultDrawerItemsColor.unselectedTextColor) && Color.m17828n(this.selectedContainerColor, defaultDrawerItemsColor.selectedContainerColor) && Color.m17828n(this.unselectedContainerColor, defaultDrawerItemsColor.unselectedContainerColor) && Color.m17828n(this.selectedBadgeColor, defaultDrawerItemsColor.selectedBadgeColor)) {
            return Color.m17828n(this.unselectedBadgeColor, defaultDrawerItemsColor.unselectedBadgeColor);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((Color.m17834t(this.selectedIconColor) * 31) + Color.m17834t(this.unselectedIconColor)) * 31) + Color.m17834t(this.selectedTextColor)) * 31) + Color.m17834t(this.unselectedTextColor)) * 31) + Color.m17834t(this.selectedContainerColor)) * 31) + Color.m17834t(this.unselectedContainerColor)) * 31) + Color.m17834t(this.selectedBadgeColor)) * 31) + Color.m17834t(this.unselectedBadgeColor);
    }
}
