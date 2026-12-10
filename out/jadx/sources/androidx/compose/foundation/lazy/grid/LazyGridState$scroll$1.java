package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.grid.LazyGridState", m151441f = "LazyGridState.kt", m151442l = {370, 371}, m151443m = "scroll")
final class LazyGridState$scroll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f8495l;

    /* JADX INFO: renamed from: m */
    Object f8496m;

    /* JADX INFO: renamed from: n */
    Object f8497n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f8498o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LazyGridState f8499p;

    /* JADX INFO: renamed from: q */
    int f8500q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyGridState$scroll$1(LazyGridState lazyGridState, Continuation continuation) {
        super(continuation);
        this.f8499p = lazyGridState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8498o = obj;
        this.f8500q |= Integer.MIN_VALUE;
        return this.f8499p.mo4235e(null, null, this);
    }
}
