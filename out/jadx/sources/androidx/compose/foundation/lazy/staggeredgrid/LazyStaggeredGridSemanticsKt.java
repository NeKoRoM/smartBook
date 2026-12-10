package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.p005ui.semantics.CollectionInfo;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "reverseScrolling", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridSemanticsKt {
    /* JADX INFO: renamed from: a */
    public static final LazyLayoutSemanticState m6562a(final LazyStaggeredGridState lazyStaggeredGridState, boolean z2, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1629354903, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridSemanticState (LazyStaggeredGridSemantics.kt:33)");
        }
        boolean zMo14935p = ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14938s(z2)) || (i3 & 48) == 32) | composer.mo14935p(lazyStaggeredGridState);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1
                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                /* JADX INFO: renamed from: a */
                public Object mo5730a(int i4, Continuation continuation) {
                    Object objM6569K = LazyStaggeredGridState.m6569K(lazyStaggeredGridState, i4, 0, continuation, 2, null);
                    return objM6569K == IntrinsicsKt.m151432f() ? objM6569K : Unit.f175455a;
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                /* JADX INFO: renamed from: b */
                public float mo5731b() {
                    return LazyLayoutSemanticsKt.m6317b(lazyStaggeredGridState.m6592q(), lazyStaggeredGridState.m6593r());
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                /* JADX INFO: renamed from: c */
                public float mo5732c() {
                    return LazyLayoutSemanticsKt.m6316a(lazyStaggeredGridState.m6592q(), lazyStaggeredGridState.m6593r(), lazyStaggeredGridState.mo4233c());
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                /* JADX INFO: renamed from: d */
                public CollectionInfo mo5733d() {
                    return new CollectionInfo(-1, -1);
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                /* JADX INFO: renamed from: e */
                public int mo5734e() {
                    return lazyStaggeredGridState.m6597v().getOrientation() == Orientation.Vertical ? IntSize.m23636f(lazyStaggeredGridState.m6597v().getViewportSize()) : IntSize.m23637g(lazyStaggeredGridState.m6597v().getViewportSize());
                }

                @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                public int getContentPadding() {
                    return lazyStaggeredGridState.m6597v().getBeforeContentPadding() + lazyStaggeredGridState.m6597v().getAfterContentPadding();
                }
            };
            composer.mo14902E(objMo14909L);
        }
        C0774x9388a700 c0774x9388a700 = (C0774x9388a700) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return c0774x9388a700;
    }
}
