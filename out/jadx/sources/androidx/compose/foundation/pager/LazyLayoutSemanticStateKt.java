package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.p005ui.semantics.CollectionInfo;
import androidx.compose.p005ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "a", "(Landroidx/compose/foundation/pager/PagerState;Z)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LazyLayoutSemanticStateKt {
    /* JADX INFO: renamed from: a */
    public static final LazyLayoutSemanticState m6638a(final PagerState pagerState, final boolean z2) {
        return new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.pager.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            /* JADX INFO: renamed from: a */
            public Object mo5730a(int i3, Continuation continuation) {
                Object objM6728Z = PagerState.m6728Z(pagerState, i3, 0.0f, continuation, 2, null);
                return objM6728Z == IntrinsicsKt.m151432f() ? objM6728Z : Unit.f175455a;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            /* JADX INFO: renamed from: b */
            public float mo5731b() {
                return PagerScrollPositionKt.m6717a(pagerState);
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            /* JADX INFO: renamed from: c */
            public float mo5732c() {
                return PagerStateKt.m6790h(pagerState.m6747B(), pagerState.mo6622E());
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            /* JADX INFO: renamed from: d */
            public CollectionInfo mo5733d() {
                return z2 ? new CollectionInfo(pagerState.mo6622E(), 1) : new CollectionInfo(1, pagerState.mo6622E());
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            /* JADX INFO: renamed from: e */
            public int mo5734e() {
                return pagerState.m6747B().getOrientation() == Orientation.Vertical ? IntSize.m23636f(pagerState.m6747B().mo6672a()) : IntSize.m23637g(pagerState.m6747B().mo6672a());
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public int getContentPadding() {
                return pagerState.m6747B().mo6674c() + pagerState.m6747B().getAfterContentPadding();
            }
        };
    }
}
