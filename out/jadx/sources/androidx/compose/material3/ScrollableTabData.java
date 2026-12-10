package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material3/ScrollableTabData;", "", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Landroidx/compose/foundation/ScrollState;Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/material3/TabPosition;", "Landroidx/compose/ui/unit/Density;", "density", "", "edgeOffset", "", "tabPositions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/TabPosition;Landroidx/compose/ui/unit/Density;ILjava/util/List;)I", "selectedTab", "", "c", "(Landroidx/compose/ui/unit/Density;ILjava/util/List;I)V", "a", "Landroidx/compose/foundation/ScrollState;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/lang/Integer;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ScrollableTabData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ScrollState scrollState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer selectedTab;

    public ScrollableTabData(ScrollState scrollState, CoroutineScope coroutineScope) {
        this.scrollState = scrollState;
        this.coroutineScope = coroutineScope;
    }

    /* JADX INFO: renamed from: b */
    private final int m12548b(TabPosition tabPosition, Density density, int i3, List list) {
        int iMo4391b1 = density.mo4391b1(((TabPosition) CollectionsKt.m151093G0(list)).m13030c()) + i3;
        int iM4238l = iMo4391b1 - this.scrollState.m4238l();
        return RangesKt.m151912m(density.mo4391b1(tabPosition.getLeft()) - ((iM4238l / 2) - (density.mo4391b1(tabPosition.getWidth()) / 2)), 0, RangesKt.m151903d(iMo4391b1 - iM4238l, 0));
    }

    /* JADX INFO: renamed from: c */
    public final void m12549c(Density density, int edgeOffset, List tabPositions, int selectedTab) {
        int iM12548b;
        Integer num = this.selectedTab;
        if (num != null && num.intValue() == selectedTab) {
            return;
        }
        this.selectedTab = Integer.valueOf(selectedTab);
        TabPosition tabPosition = (TabPosition) CollectionsKt.m151154x0(tabPositions, selectedTab);
        if (tabPosition == null || this.scrollState.m4239m() == (iM12548b = m12548b(tabPosition, density, edgeOffset, tabPositions))) {
            return;
        }
        BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, null, null, new ScrollableTabData$onLaidOut$1$1(this, iM12548b, null), 3, null);
    }
}
