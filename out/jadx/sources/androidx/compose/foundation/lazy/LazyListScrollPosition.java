package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u0010R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u0010R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0017\u0010&\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006'"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListScrollPosition;", "", "", "initialIndex", "initialScrollOffset", "<init>", "(II)V", "index", "scrollOffset", "", "g", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "measureResult", "h", "(Landroidx/compose/foundation/lazy/LazyListMeasureResult;)V", "i", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "itemProvider", "j", "(Landroidx/compose/foundation/lazy/LazyListItemProvider;I)I", "<set-?>", "a", "Landroidx/compose/runtime/MutableIntState;", "()I", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "f", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "nearestRangeState", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListScrollPosition {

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

    public LazyListScrollPosition(int i3, int i4) {
        this.index = SnapshotIntStateKt.m15798a(i3);
        this.scrollOffset = SnapshotIntStateKt.m15798a(i4);
        this.nearestRangeState = new LazyLayoutNearestRangeState(i3, 30, 100);
    }

    /* JADX INFO: renamed from: f */
    private final void m5835f(int i3) {
        this.scrollOffset.mo15326a(i3);
    }

    /* JADX INFO: renamed from: g */
    private final void m5836g(int index, int scrollOffset) {
        if (index >= 0.0f) {
            m5841e(index);
            this.nearestRangeState.m6281l(index);
            m5835f(scrollOffset);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + index + ')').toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5837a() {
        return this.index.getIntValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LazyLayoutNearestRangeState getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* JADX INFO: renamed from: c */
    public final int m5839c() {
        return this.scrollOffset.getIntValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m5840d(int index, int scrollOffset) {
        m5836g(index, scrollOffset);
        this.lastKnownFirstItemKey = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m5841e(int i3) {
        this.index.mo15326a(i3);
    }

    /* JADX INFO: renamed from: h */
    public final void m5842h(LazyListMeasureResult measureResult) {
        LazyListMeasuredItem firstVisibleItem = measureResult.getFirstVisibleItem();
        this.lastKnownFirstItemKey = firstVisibleItem != null ? firstVisibleItem.getCom.ironsource.v8.h.W java.lang.String() : null;
        if (this.hadFirstNotEmptyLayout || measureResult.getTotalItemsCount() > 0) {
            this.hadFirstNotEmptyLayout = true;
            int firstVisibleItemScrollOffset = measureResult.getFirstVisibleItemScrollOffset();
            if (firstVisibleItemScrollOffset >= 0.0f) {
                LazyListMeasuredItem firstVisibleItem2 = measureResult.getFirstVisibleItem();
                m5836g(firstVisibleItem2 != null ? firstVisibleItem2.getIndex() : 0, firstVisibleItemScrollOffset);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + firstVisibleItemScrollOffset + ')').toString());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5843i(int scrollOffset) {
        if (scrollOffset >= 0.0f) {
            m5835f(scrollOffset);
            return;
        }
        throw new IllegalStateException(("scrollOffset should be non-negative (" + scrollOffset + ')').toString());
    }

    /* JADX INFO: renamed from: j */
    public final int m5844j(LazyListItemProvider itemProvider, int index) {
        int iM6261a = LazyLayoutItemProviderKt.m6261a(itemProvider, this.lastKnownFirstItemKey, index);
        if (index != iM6261a) {
            m5841e(iM6261a);
            this.nearestRangeState.m6281l(index);
        }
        return iM6261a;
    }
}
