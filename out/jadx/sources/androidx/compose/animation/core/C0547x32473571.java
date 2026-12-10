package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState", m151441f = "Transition.kt", m151442l = {542, 2186}, m151443m = "waitForCompositionAfterTargetStateChange")
final class C0547x32473571 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5138l;

    /* JADX INFO: renamed from: m */
    Object f5139m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f5140n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SeekableTransitionState f5141o;

    /* JADX INFO: renamed from: p */
    int f5142p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0547x32473571(SeekableTransitionState seekableTransitionState, Continuation continuation) {
        super(continuation);
        this.f5141o = seekableTransitionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5140n = obj;
        this.f5142p |= Integer.MIN_VALUE;
        return this.f5141o.m3456U(this);
    }
}
