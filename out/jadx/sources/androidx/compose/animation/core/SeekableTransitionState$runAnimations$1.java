package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState", m151441f = "Transition.kt", m151442l = {370, 373}, m151443m = "runAnimations")
final class SeekableTransitionState$runAnimations$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5110l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f5111m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SeekableTransitionState f5112n;

    /* JADX INFO: renamed from: o */
    int f5113o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$runAnimations$1(SeekableTransitionState seekableTransitionState, Continuation continuation) {
        super(continuation);
        this.f5112n = seekableTransitionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5111m = obj;
        this.f5113o |= Integer.MIN_VALUE;
        return this.f5112n.m3452M(this);
    }
}
