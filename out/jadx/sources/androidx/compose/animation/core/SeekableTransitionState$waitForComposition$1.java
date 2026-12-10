package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState", m151441f = "Transition.kt", m151442l = {566, 2186}, m151443m = "waitForComposition")
final class SeekableTransitionState$waitForComposition$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5133l;

    /* JADX INFO: renamed from: m */
    Object f5134m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f5135n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SeekableTransitionState f5136o;

    /* JADX INFO: renamed from: p */
    int f5137p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$waitForComposition$1(SeekableTransitionState seekableTransitionState, Continuation continuation) {
        super(continuation);
        this.f5136o = seekableTransitionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5135n = obj;
        this.f5137p |= Integer.MIN_VALUE;
        return this.f5136o.m3455T(this);
    }
}
