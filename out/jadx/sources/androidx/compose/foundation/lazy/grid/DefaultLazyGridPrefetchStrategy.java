package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Stable
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy;", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "", "nestedPrefetchItemCount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "", "delta", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfo", "", "c", "(Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;FLandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)V", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;I)V", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "lineToPrefetch", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "Landroidx/compose/runtime/collection/MutableVector;", "currentLinePrefetchHandles", "", "Z", "wasScrollingForward", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DefaultLazyGridPrefetchStrategy implements LazyGridPrefetchStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int nestedPrefetchItemCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int lineToPrefetch = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableVector currentLinePrefetchHandles = new MutableVector(new LazyLayoutPrefetchState.PrefetchHandle[16], 0);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean wasScrollingForward;

    public DefaultLazyGridPrefetchStrategy(int i3) {
        this.nestedPrefetchItemCount = i3;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    /* JADX INFO: renamed from: a */
    public void mo5906a(NestedPrefetchScope nestedPrefetchScope, int i3) {
        int i4 = this.nestedPrefetchItemCount;
        for (int i5 = 0; i5 < i4; i5++) {
            nestedPrefetchScope.mo6311a(i3 + i5);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    /* JADX INFO: renamed from: b */
    public /* synthetic */ PrefetchScheduler mo5907b() {
        return AbstractC0749a.m6105a(this);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    /* JADX INFO: renamed from: c */
    public void mo5908c(LazyGridPrefetchScope lazyGridPrefetchScope, float f3, LazyGridLayoutInfo lazyGridLayoutInfo) {
        int iMo5966j;
        int index;
        MutableVector mutableVector;
        int size;
        MutableVector mutableVector2;
        int size2;
        MutableVector mutableVector3;
        int size3;
        if (lazyGridLayoutInfo.mo5989g().isEmpty()) {
            return;
        }
        int i3 = 0;
        boolean z2 = f3 < 0.0f;
        if (z2) {
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.m151093G0(lazyGridLayoutInfo.mo5989g());
            iMo5966j = (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridItemInfo.mo5966j() : lazyGridItemInfo.mo5965g()) + 1;
            index = ((LazyGridItemInfo) CollectionsKt.m151093G0(lazyGridLayoutInfo.mo5989g())).getIndex() + 1;
        } else {
            LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.m151148u0(lazyGridLayoutInfo.mo5989g());
            iMo5966j = (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridItemInfo2.mo5966j() : lazyGridItemInfo2.mo5965g()) - 1;
            index = ((LazyGridItemInfo) CollectionsKt.m151148u0(lazyGridLayoutInfo.mo5989g())).getIndex() - 1;
        }
        if (index < 0 || index >= lazyGridLayoutInfo.mo5986d()) {
            return;
        }
        if (iMo5966j != this.lineToPrefetch) {
            if (this.wasScrollingForward != z2 && (size3 = (mutableVector3 = this.currentLinePrefetchHandles).getSize()) > 0) {
                Object[] content = mutableVector3.getContent();
                int i4 = 0;
                do {
                    ((LazyLayoutPrefetchState.PrefetchHandle) content[i4]).cancel();
                    i4++;
                } while (i4 < size3);
            }
            this.wasScrollingForward = z2;
            this.lineToPrefetch = iMo5966j;
            this.currentLinePrefetchHandles.m16065h();
            MutableVector mutableVector4 = this.currentLinePrefetchHandles;
            mutableVector4.m16062e(mutableVector4.getSize(), lazyGridPrefetchScope.mo6026a(iMo5966j));
        }
        if (!z2) {
            if (lazyGridLayoutInfo.mo5988f() - LazyGridSnapLayoutInfoProviderKt.m4902b((LazyGridItemInfo) CollectionsKt.m151148u0(lazyGridLayoutInfo.mo5989g()), lazyGridLayoutInfo.getOrientation()) >= f3 || (size = (mutableVector = this.currentLinePrefetchHandles).getSize()) <= 0) {
                return;
            }
            Object[] content2 = mutableVector.getContent();
            do {
                ((LazyLayoutPrefetchState.PrefetchHandle) content2[i3]).mo6116a();
                i3++;
            } while (i3 < size);
            return;
        }
        LazyGridItemInfo lazyGridItemInfo3 = (LazyGridItemInfo) CollectionsKt.m151093G0(lazyGridLayoutInfo.mo5989g());
        if (((LazyGridSnapLayoutInfoProviderKt.m4902b(lazyGridItemInfo3, lazyGridLayoutInfo.getOrientation()) + LazyGridSnapLayoutInfoProviderKt.m4903c(lazyGridItemInfo3, lazyGridLayoutInfo.getOrientation())) + lazyGridLayoutInfo.mo5987e()) - lazyGridLayoutInfo.mo5990h() >= (-f3) || (size2 = (mutableVector2 = this.currentLinePrefetchHandles).getSize()) <= 0) {
            return;
        }
        Object[] content3 = mutableVector2.getContent();
        do {
            ((LazyLayoutPrefetchState.PrefetchHandle) content3[i3]).mo6116a();
            i3++;
        } while (i3 < size2);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy
    /* JADX INFO: renamed from: d */
    public void mo5909d(LazyGridPrefetchScope lazyGridPrefetchScope, LazyGridLayoutInfo lazyGridLayoutInfo) {
        int iMo5966j;
        if (this.lineToPrefetch == -1 || lazyGridLayoutInfo.mo5989g().isEmpty()) {
            return;
        }
        if (this.wasScrollingForward) {
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.m151093G0(lazyGridLayoutInfo.mo5989g());
            iMo5966j = (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridItemInfo.mo5966j() : lazyGridItemInfo.mo5965g()) + 1;
        } else {
            LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.m151148u0(lazyGridLayoutInfo.mo5989g());
            iMo5966j = (lazyGridLayoutInfo.getOrientation() == Orientation.Vertical ? lazyGridItemInfo2.mo5966j() : lazyGridItemInfo2.mo5965g()) - 1;
        }
        if (this.lineToPrefetch != iMo5966j) {
            this.lineToPrefetch = -1;
            MutableVector mutableVector = this.currentLinePrefetchHandles;
            int size = mutableVector.getSize();
            if (size > 0) {
                Object[] content = mutableVector.getContent();
                int i3 = 0;
                do {
                    ((LazyLayoutPrefetchState.PrefetchHandle) content[i3]).cancel();
                    i3++;
                } while (i3 < size);
            }
            this.currentLinePrefetchHandles.m16065h();
        }
    }
}
