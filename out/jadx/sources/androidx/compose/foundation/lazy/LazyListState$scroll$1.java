package androidx.compose.foundation.lazy;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.LazyListState", m151441f = "LazyListState.kt", m151442l = {388, 389}, m151443m = "scroll")
final class LazyListState$scroll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f8191l;

    /* JADX INFO: renamed from: m */
    Object f8192m;

    /* JADX INFO: renamed from: n */
    Object f8193n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f8194o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LazyListState f8195p;

    /* JADX INFO: renamed from: q */
    int f8196q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyListState$scroll$1(LazyListState lazyListState, Continuation continuation) {
        super(continuation);
        this.f8195p = lazyListState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8194o = obj;
        this.f8196q |= Integer.MIN_VALUE;
        return this.f8195p.mo4235e(null, null, this);
    }
}
