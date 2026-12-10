package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Stable
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/foundation/lazy/DefaultLazyListPrefetchStrategy;", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "", "nestedPrefetchItemCount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "", "delta", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "layoutInfo", "", "c", "(Landroidx/compose/foundation/lazy/LazyListPrefetchScope;FLandroidx/compose/foundation/lazy/LazyListLayoutInfo;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/LazyListPrefetchScope;Landroidx/compose/foundation/lazy/LazyListLayoutInfo;)V", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;I)V", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "currentPrefetchHandle", "", "Z", "wasScrollingForward", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultLazyListPrefetchStrategy implements LazyListPrefetchStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int nestedPrefetchItemCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int indexToPrefetch = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean wasScrollingForward;

    public DefaultLazyListPrefetchStrategy(int i3) {
        this.nestedPrefetchItemCount = i3;
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    /* JADX INFO: renamed from: a */
    public void mo5697a(NestedPrefetchScope nestedPrefetchScope, int i3) {
        int i4 = this.nestedPrefetchItemCount;
        for (int i5 = 0; i5 < i4; i5++) {
            nestedPrefetchScope.mo6311a(i3 + i5);
        }
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    /* JADX INFO: renamed from: b */
    public /* synthetic */ PrefetchScheduler mo5698b() {
        return AbstractC0742b.m5905a(this);
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    /* JADX INFO: renamed from: c */
    public void mo5699c(LazyListPrefetchScope lazyListPrefetchScope, float f3, LazyListLayoutInfo lazyListLayoutInfo) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3;
        if (lazyListLayoutInfo.mo5782g().isEmpty()) {
            return;
        }
        boolean z2 = f3 < 0.0f;
        int index = z2 ? ((LazyListItemInfo) CollectionsKt.m151093G0(lazyListLayoutInfo.mo5782g())).getIndex() + 1 : ((LazyListItemInfo) CollectionsKt.m151148u0(lazyListLayoutInfo.mo5782g())).getIndex() - 1;
        if (index < 0 || index >= lazyListLayoutInfo.mo5779d()) {
            return;
        }
        if (index != this.indexToPrefetch) {
            if (this.wasScrollingForward != z2 && (prefetchHandle3 = this.currentPrefetchHandle) != null) {
                prefetchHandle3.cancel();
            }
            this.wasScrollingForward = z2;
            this.indexToPrefetch = index;
            this.currentPrefetchHandle = lazyListPrefetchScope.mo5828a(index);
        }
        if (!z2) {
            if (lazyListLayoutInfo.mo5781f() - ((LazyListItemInfo) CollectionsKt.m151148u0(lazyListLayoutInfo.mo5782g())).mo5757a() >= f3 || (prefetchHandle = this.currentPrefetchHandle) == null) {
                return;
            }
            prefetchHandle.mo6116a();
            return;
        }
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.m151093G0(lazyListLayoutInfo.mo5782g());
        if (((lazyListItemInfo.mo5757a() + lazyListItemInfo.getSize()) + lazyListLayoutInfo.mo5780e()) - lazyListLayoutInfo.mo5783h() >= (-f3) || (prefetchHandle2 = this.currentPrefetchHandle) == null) {
            return;
        }
        prefetchHandle2.mo6116a();
    }

    @Override // androidx.compose.foundation.lazy.LazyListPrefetchStrategy
    /* JADX INFO: renamed from: d */
    public void mo5700d(LazyListPrefetchScope lazyListPrefetchScope, LazyListLayoutInfo lazyListLayoutInfo) {
        if (this.indexToPrefetch == -1 || lazyListLayoutInfo.mo5782g().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != (this.wasScrollingForward ? ((LazyListItemInfo) CollectionsKt.m151093G0(lazyListLayoutInfo.mo5782g())).getIndex() + 1 : ((LazyListItemInfo) CollectionsKt.m151148u0(lazyListLayoutInfo.mo5782g())).getIndex() - 1)) {
            this.indexToPrefetch = -1;
            LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = this.currentPrefetchHandle;
            if (prefetchHandle != null) {
                prefetchHandle.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }
}
