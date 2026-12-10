package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b$\u0010%RD\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R$\u0010\u000e\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R+\u0010\u001e\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R$\u0010\u001b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b0\u0010*R+\u0010\u001f\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00107R\u0017\u0010<\u001a\u0002098\u0006¢\u0006\f\n\u0004\b \u0010:\u001a\u0004\b1\u0010;¨\u0006="}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "", "", "initialIndices", "initialOffsets", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "targetIndex", "laneCount", "fillIndices", "<init>", "([I[ILkotlin/jvm/functions/Function2;)V", "indices", "a", "([I)I", "offsets", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I[I)I", "", CampaignEx.JSON_KEY_AD_K, "([I[I)V", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "measureResult", "l", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;)V", "scrollOffsets", "m", "([I)V", "index", "scrollOffset", "h", "(II)V", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "itemProvider", C13832nb.f102296q, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;[I)[I", "Lkotlin/jvm/functions/Function2;", "<set-?>", "[I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()[I", "c", "Landroidx/compose/runtime/MutableIntState;", "()I", "i", "(I)V", "g", "e", "f", "j", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "nearestRangeState", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class LazyStaggeredGridScrollPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 fillIndices;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] indices;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableIntState index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int[] scrollOffsets;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableIntState scrollOffset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean hadFirstNotEmptyLayout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Object lastKnownFirstItemKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LazyLayoutNearestRangeState nearestRangeState;

    public LazyStaggeredGridScrollPosition(int[] iArr, int[] iArr2, Function2 function2) {
        this.fillIndices = function2;
        this.indices = iArr;
        this.index = SnapshotIntStateKt.m15798a(m6548a(iArr));
        this.scrollOffsets = iArr2;
        this.scrollOffset = SnapshotIntStateKt.m15798a(m6549b(iArr, iArr2));
        Integer numB1 = ArraysKt.m150967b1(iArr);
        this.nearestRangeState = new LazyLayoutNearestRangeState(numB1 != null ? numB1.intValue() : 0, 90, 200);
    }

    /* JADX INFO: renamed from: a */
    private final int m6548a(int[] indices) {
        int i3 = Integer.MAX_VALUE;
        for (int i4 : indices) {
            if (i4 <= 0) {
                return 0;
            }
            if (i3 > i4) {
                i3 = i4;
            }
        }
        if (i3 == Integer.MAX_VALUE) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private final int m6549b(int[] indices, int[] offsets) {
        int iM6548a = m6548a(indices);
        int length = offsets.length;
        int iMin = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            if (indices[i3] == iM6548a) {
                iMin = Math.min(iMin, offsets[i3]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    /* JADX INFO: renamed from: i */
    private final void m6550i(int i3) {
        this.index.mo15326a(i3);
    }

    /* JADX INFO: renamed from: j */
    private final void m6551j(int i3) {
        this.scrollOffset.mo15326a(i3);
    }

    /* JADX INFO: renamed from: k */
    private final void m6552k(int[] indices, int[] offsets) {
        this.indices = indices;
        m6550i(m6548a(indices));
        this.scrollOffsets = offsets;
        m6551j(m6549b(indices, offsets));
    }

    /* JADX INFO: renamed from: c */
    public final int m6553c() {
        return this.index.getIntValue();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int[] getIndices() {
        return this.indices;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LazyLayoutNearestRangeState getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* JADX INFO: renamed from: f */
    public final int m6556f() {
        return this.scrollOffset.getIntValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int[] getScrollOffsets() {
        return this.scrollOffsets;
    }

    /* JADX INFO: renamed from: h */
    public final void m6558h(int index, int scrollOffset) {
        int[] iArr = (int[]) this.fillIndices.invoke(Integer.valueOf(index), Integer.valueOf(this.indices.length));
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = scrollOffset;
        }
        m6552k(iArr, iArr2);
        this.nearestRangeState.m6281l(index);
        this.lastKnownFirstItemKey = null;
    }

    /* JADX INFO: renamed from: l */
    public final void m6559l(LazyStaggeredGridMeasureResult measureResult) {
        Object obj;
        int iM6548a = m6548a(measureResult.getFirstVisibleItemIndices());
        List visibleItemsInfo = measureResult.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = visibleItemsInfo.get(i3);
            if (((LazyStaggeredGridMeasuredItem) obj).getIndex() == iM6548a) {
                break;
            } else {
                i3++;
            }
        }
        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) obj;
        this.lastKnownFirstItemKey = lazyStaggeredGridMeasuredItem != null ? lazyStaggeredGridMeasuredItem.getCom.ironsource.v8.h.W java.lang.String() : null;
        this.nearestRangeState.m6281l(iM6548a);
        if (this.hadFirstNotEmptyLayout || measureResult.getTotalItemsCount() > 0) {
            this.hadFirstNotEmptyLayout = true;
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotM16668d = companion.m16668d();
            Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
            Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
            try {
                m6552k(measureResult.getFirstVisibleItemIndices(), measureResult.getFirstVisibleItemScrollOffsets());
                Unit unit = Unit.f175455a;
            } finally {
                companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6560m(int[] scrollOffsets) {
        this.scrollOffsets = scrollOffsets;
        m6551j(m6549b(this.indices, scrollOffsets));
    }

    /* JADX INFO: renamed from: n */
    public final int[] m6561n(LazyLayoutItemProvider itemProvider, int[] indices) {
        Object obj = this.lastKnownFirstItemKey;
        Integer numX0 = ArraysKt.m151010x0(indices, 0);
        int iM6261a = LazyLayoutItemProviderKt.m6261a(itemProvider, obj, numX0 != null ? numX0.intValue() : 0);
        if (!ArraysKt.m150974f0(indices, iM6261a)) {
            this.nearestRangeState.m6281l(iM6261a);
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotM16668d = companion.m16668d();
            Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
            Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
            try {
                indices = (int[]) this.fillIndices.invoke(Integer.valueOf(iM6261a), Integer.valueOf(indices.length));
                companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                this.indices = indices;
                m6550i(m6548a(indices));
            } catch (Throwable th) {
                companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                throw th;
            }
        }
        return indices;
    }
}
