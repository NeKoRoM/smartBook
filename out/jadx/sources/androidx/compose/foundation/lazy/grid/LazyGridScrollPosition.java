package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001d\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u0010R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u0010R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0017\u0010&\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006'"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "", "", "initialIndex", "initialScrollOffset", "<init>", "(II)V", "index", "scrollOffset", "", "g", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "measureResult", "h", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;)V", "i", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "itemProvider", "j", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;I)I", "<set-?>", "a", "Landroidx/compose/runtime/MutableIntState;", "()I", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "f", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "nearestRangeState", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridScrollPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableIntState index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableIntState scrollOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean hadFirstNotEmptyLayout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Object lastKnownFirstItemKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LazyLayoutNearestRangeState nearestRangeState;

    public LazyGridScrollPosition(int i3, int i4) {
        this.index = SnapshotIntStateKt.m15798a(i3);
        this.scrollOffset = SnapshotIntStateKt.m15798a(i4);
        this.nearestRangeState = new LazyLayoutNearestRangeState(i3, 90, 200);
    }

    /* JADX INFO: renamed from: e */
    private final void m6031e(int i3) {
        this.index.mo15326a(i3);
    }

    /* JADX INFO: renamed from: f */
    private final void m6032f(int i3) {
        this.scrollOffset.mo15326a(i3);
    }

    /* JADX INFO: renamed from: g */
    private final void m6033g(int index, int scrollOffset) {
        if (index >= 0.0f) {
            m6031e(index);
            this.nearestRangeState.m6281l(index);
            m6032f(scrollOffset);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + index + ')').toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m6034a() {
        return this.index.getIntValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LazyLayoutNearestRangeState getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* JADX INFO: renamed from: c */
    public final int m6036c() {
        return this.scrollOffset.getIntValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m6037d(int index, int scrollOffset) {
        m6033g(index, scrollOffset);
        this.lastKnownFirstItemKey = null;
    }

    /* JADX INFO: renamed from: h */
    public final void m6038h(LazyGridMeasureResult measureResult) {
        LazyGridMeasuredItem[] items;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        LazyGridMeasuredItem[] items2;
        LazyGridMeasuredItem lazyGridMeasuredItem2;
        LazyGridMeasuredLine firstVisibleLine = measureResult.getFirstVisibleLine();
        this.lastKnownFirstItemKey = (firstVisibleLine == null || (items2 = firstVisibleLine.getItems()) == null || (lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.m150996q0(items2)) == null) ? null : lazyGridMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String();
        if (this.hadFirstNotEmptyLayout || measureResult.getTotalItemsCount() > 0) {
            this.hadFirstNotEmptyLayout = true;
            int firstVisibleLineScrollOffset = measureResult.getFirstVisibleLineScrollOffset();
            if (firstVisibleLineScrollOffset >= 0.0f) {
                LazyGridMeasuredLine firstVisibleLine2 = measureResult.getFirstVisibleLine();
                m6033g((firstVisibleLine2 == null || (items = firstVisibleLine2.getItems()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.m150996q0(items)) == null) ? 0 : lazyGridMeasuredItem.getIndex(), firstVisibleLineScrollOffset);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + firstVisibleLineScrollOffset + ')').toString());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6039i(int scrollOffset) {
        if (scrollOffset >= 0.0f) {
            m6032f(scrollOffset);
            return;
        }
        throw new IllegalStateException(("scrollOffset should be non-negative (" + scrollOffset + ')').toString());
    }

    /* JADX INFO: renamed from: j */
    public final int m6040j(LazyGridItemProvider itemProvider, int index) {
        int iM6261a = LazyLayoutItemProviderKt.m6261a(itemProvider, this.lastKnownFirstItemKey, index);
        if (index != iM6261a) {
            m6031e(iM6261a);
            this.nearestRangeState.m6281l(index);
        }
        return iM6261a;
    }
}
