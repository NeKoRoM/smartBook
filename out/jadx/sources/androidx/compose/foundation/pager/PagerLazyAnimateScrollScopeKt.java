package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "a", "(Landroidx/compose/foundation/pager/PagerState;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PagerLazyAnimateScrollScopeKt {
    /* JADX INFO: renamed from: a */
    public static final LazyLayoutAnimateScrollScope m6678a(final PagerState pagerState) {
        return new LazyLayoutAnimateScrollScope() { // from class: androidx.compose.foundation.pager.PagerLazyAnimateScrollScopeKt$PagerLazyAnimateScrollScope$1
            /* JADX INFO: renamed from: g */
            private final int m6679g() {
                return pagerState.m6750F() + pagerState.m6752H();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: a */
            public int mo5736a() {
                return pagerState.getFirstVisiblePage();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: b */
            public void mo5737b(ScrollScope scrollScope, int i3, int i4) {
                pagerState.m6766i0(i3, i4 / pagerState.m6751G(), true);
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: c */
            public int mo5738c() {
                return ((PageInfo) CollectionsKt.m151093G0(pagerState.m6747B().getVisiblePagesInfo())).getIndex();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: d */
            public float mo5739d(int targetIndex) {
                Object obj;
                List visiblePagesInfo = pagerState.m6747B().getVisiblePagesInfo();
                int size = visiblePagesInfo.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = visiblePagesInfo.get(i3);
                    if (((PageInfo) obj).getIndex() == targetIndex) {
                        break;
                    }
                    i3++;
                }
                PageInfo pageInfo = (PageInfo) obj;
                return pageInfo == null ? ((targetIndex - pagerState.m6772u()) * m6679g()) - (pagerState.m6773v() * pagerState.m6751G()) : pageInfo.getOffset();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: e */
            public Object mo5740e(Function2 function2, Continuation continuation) {
                Object objM4880c = AbstractC0651d.m4880c(pagerState, null, function2, continuation, 1, null);
                return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            /* JADX INFO: renamed from: f */
            public int mo5741f() {
                return pagerState.getFirstVisiblePageOffset();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
            public int getItemCount() {
                return pagerState.mo6622E();
            }
        };
    }
}
