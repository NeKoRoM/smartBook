package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/gestures/snapping/SnapPosition;)Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "Landroidx/compose/ui/unit/Density;", "", "velocity", "Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "c", "(Landroidx/compose/ui/unit/Density;F)I", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/LazyListLayoutInfo;)I", "singleAxisViewportSize", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListSnapLayoutInfoProviderKt {
    /* JADX INFO: renamed from: a */
    public static final SnapLayoutInfoProvider m4908a(final LazyListState lazyListState, final SnapPosition snapPosition) {
        return new SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1
            /* JADX INFO: renamed from: c */
            private final int m4912c() {
                LazyListLayoutInfo lazyListLayoutInfoM4913d = m4913d();
                int size = 0;
                if (lazyListLayoutInfoM4913d.getVisibleItemsInfo().isEmpty()) {
                    return 0;
                }
                int size2 = lazyListLayoutInfoM4913d.getVisibleItemsInfo().size();
                Iterator it = lazyListLayoutInfoM4913d.getVisibleItemsInfo().iterator();
                while (it.hasNext()) {
                    size += ((LazyListItemInfo) it.next()).getSize();
                }
                return size / size2;
            }

            /* JADX INFO: renamed from: d */
            private final LazyListLayoutInfo m4913d() {
                return lazyListState.m5879w();
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            /* JADX INFO: renamed from: a */
            public float mo4906a(float velocity) {
                List visibleItemsInfo = m4913d().getVisibleItemsInfo();
                SnapPosition snapPosition2 = snapPosition;
                int size = visibleItemsInfo.size();
                float f3 = Float.NEGATIVE_INFINITY;
                float f4 = Float.POSITIVE_INFINITY;
                for (int i3 = 0; i3 < size; i3++) {
                    LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) visibleItemsInfo.get(i3);
                    float fM4953a = SnapPositionKt.m4953a(LazyListSnapLayoutInfoProviderKt.m4911d(m4913d()), m4913d().mo5778c(), m4913d().getAfterContentPadding(), lazyListItemInfo.getSize(), lazyListItemInfo.getOffset(), lazyListItemInfo.getIndex(), snapPosition2, m4913d().getTotalItemsCount());
                    if (fM4953a <= 0.0f && fM4953a > f3) {
                        f3 = fM4953a;
                    }
                    if (fM4953a >= 0.0f && fM4953a < f4) {
                        f4 = fM4953a;
                    }
                }
                return SnapFlingBehaviorKt.m4944j(LazyListSnapLayoutInfoProviderKt.m4910c(lazyListState.m5873q(), velocity), f3, f4);
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            /* JADX INFO: renamed from: b */
            public float mo4907b(float velocity, float decayOffset) {
                return RangesKt.m151902c(Math.abs(decayOffset) - m4912c(), 0.0f) * Math.signum(decayOffset);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ SnapLayoutInfoProvider m4909b(LazyListState lazyListState, SnapPosition snapPosition, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            snapPosition = SnapPosition.Center.f7160a;
        }
        return m4908a(lazyListState, snapPosition);
    }

    /* JADX INFO: renamed from: c */
    public static final int m4910c(Density density, float f3) {
        if (Math.abs(f3) < density.mo4383D1(SnapFlingBehaviorKt.m4947m())) {
            return FinalSnappingItem.INSTANCE.m4898a();
        }
        return f3 > 0.0f ? FinalSnappingItem.INSTANCE.m4899b() : FinalSnappingItem.INSTANCE.m4900c();
    }

    /* JADX INFO: renamed from: d */
    public static final int m4911d(LazyListLayoutInfo lazyListLayoutInfo) {
        return lazyListLayoutInfo.getOrientation() == Orientation.Vertical ? IntSize.m23636f(lazyListLayoutInfo.mo5776a()) : IntSize.m23637g(lazyListLayoutInfo.mo5776a());
    }
}
