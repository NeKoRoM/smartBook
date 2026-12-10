package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.runtime.ProduceStateScopeImpl", m151441f = "ProduceState.kt", m151442l = {224}, m151443m = "awaitDispose")
final class ProduceStateScopeImpl$awaitDispose$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f24864l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f24865m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ProduceStateScopeImpl f24866n;

    /* JADX INFO: renamed from: o */
    int f24867o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProduceStateScopeImpl$awaitDispose$1(ProduceStateScopeImpl produceStateScopeImpl, Continuation continuation) {
        super(continuation);
        this.f24866n = produceStateScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f24865m = obj;
        this.f24867o |= Integer.MIN_VALUE;
        return this.f24866n.m15381k(null, this);
    }
}
