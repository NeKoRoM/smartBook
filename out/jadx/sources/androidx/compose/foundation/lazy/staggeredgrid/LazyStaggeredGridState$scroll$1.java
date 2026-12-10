package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState", m151441f = "LazyStaggeredGridState.kt", m151442l = {235, 236}, m151443m = "scroll")
final class LazyStaggeredGridState$scroll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f9079l;

    /* JADX INFO: renamed from: m */
    Object f9080m;

    /* JADX INFO: renamed from: n */
    Object f9081n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f9082o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LazyStaggeredGridState f9083p;

    /* JADX INFO: renamed from: q */
    int f9084q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyStaggeredGridState$scroll$1(LazyStaggeredGridState lazyStaggeredGridState, Continuation continuation) {
        super(continuation);
        this.f9083p = lazyStaggeredGridState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f9082o = obj;
        this.f9084q |= Integer.MIN_VALUE;
        return this.f9083p.mo4235e(null, null, this);
    }
}
