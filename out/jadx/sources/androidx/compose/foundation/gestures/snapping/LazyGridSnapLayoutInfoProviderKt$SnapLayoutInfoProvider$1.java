package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"androidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "", "velocity", "decayOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)F", "a", "(F)F", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfo", "", "c", "()I", "averageItemSize", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 implements SnapLayoutInfoProvider {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ LazyGridState f7109a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ SnapPosition f7110b;

    /* JADX INFO: renamed from: c */
    private final int m4904c() {
        LazyGridLayoutInfo lazyGridLayoutInfoM4905d = m4905d();
        int iM4903c = 0;
        if (lazyGridLayoutInfoM4905d.getVisibleItemsInfo().isEmpty()) {
            return 0;
        }
        int size = lazyGridLayoutInfoM4905d.getVisibleItemsInfo().size();
        Iterator it = lazyGridLayoutInfoM4905d.getVisibleItemsInfo().iterator();
        while (it.hasNext()) {
            iM4903c += LazyGridSnapLayoutInfoProviderKt.m4903c((LazyGridItemInfo) it.next(), lazyGridLayoutInfoM4905d.getOrientation());
        }
        return iM4903c / size;
    }

    /* JADX INFO: renamed from: d */
    private final LazyGridLayoutInfo m4905d() {
        return this.f7109a.m6083s();
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    /* JADX INFO: renamed from: a */
    public float mo4906a(float velocity) {
        List visibleItemsInfo = m4905d().getVisibleItemsInfo();
        SnapPosition snapPosition = this.f7110b;
        int size = visibleItemsInfo.size();
        float f3 = Float.NEGATIVE_INFINITY;
        float f4 = Float.POSITIVE_INFINITY;
        for (int i3 = 0; i3 < size; i3++) {
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) visibleItemsInfo.get(i3);
            float fM4953a = SnapPositionKt.m4953a(LazyGridSnapLayoutInfoProviderKt.m4901a(m4905d()), m4905d().mo5985c(), m4905d().getAfterContentPadding(), LazyGridSnapLayoutInfoProviderKt.m4903c(lazyGridItemInfo, m4905d().getOrientation()), LazyGridSnapLayoutInfoProviderKt.m4902b(lazyGridItemInfo, m4905d().getOrientation()), lazyGridItemInfo.getIndex(), snapPosition, m4905d().getTotalItemsCount());
            if (fM4953a <= 0.0f && fM4953a > f3) {
                f3 = fM4953a;
            }
            if (fM4953a >= 0.0f && fM4953a < f4) {
                f4 = fM4953a;
            }
        }
        return SnapFlingBehaviorKt.m4944j(LazyListSnapLayoutInfoProviderKt.m4910c(this.f7109a.m6078n(), velocity), f3, f4);
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    /* JADX INFO: renamed from: b */
    public float mo4907b(float velocity, float decayOffset) {
        return RangesKt.m151902c(Math.abs(decayOffset) - m4904c(), 0.0f) * Math.signum(decayOffset);
    }
}
