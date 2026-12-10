package androidx.compose.material3;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J#\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00108\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"androidx/compose/material3/TabRowKt$ScrollableTabRowImpl$1$scope$1$1", "Landroidx/compose/material3/TabIndicatorScope;", "Landroidx/compose/material3/TabPositionsHolder;", "Landroidx/compose/ui/Modifier;", "", "selectedTabIndex", "", "matchContentSize", "a", "(Landroidx/compose/ui/Modifier;IZ)Landroidx/compose/ui/Modifier;", "", "Landroidx/compose/material3/TabPosition;", "positions", "", "c", "(Ljava/util/List;)V", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/runtime/MutableState;", "tabPositions", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TabRowKt$ScrollableTabRowImpl$1$scope$1$1 implements TabIndicatorScope, TabPositionsHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState tabPositions = SnapshotStateKt__SnapshotStateKt.m15856e(CollectionsKt.m151042n(), null, 2, null);

    TabRowKt$ScrollableTabRowImpl$1$scope$1$1() {
    }

    @Override // androidx.compose.material3.TabIndicatorScope
    /* JADX INFO: renamed from: a */
    public Modifier mo12999a(Modifier modifier, int i3, boolean z2) {
        return modifier.mo2732j0(new TabIndicatorModifier(this.tabPositions, i3, z2));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MutableState getTabPositions() {
        return this.tabPositions;
    }

    /* JADX INFO: renamed from: c */
    public void m13077c(List positions) {
        this.tabPositions.setValue(positions);
    }
}
