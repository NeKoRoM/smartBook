package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.UpdatableAnimationState", m151441f = "UpdatableAnimationState.kt", m151442l = {101, 147}, m151443m = "animateToZero")
final class UpdatableAnimationState$animateToZero$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f7089l;

    /* JADX INFO: renamed from: m */
    Object f7090m;

    /* JADX INFO: renamed from: n */
    Object f7091n;

    /* JADX INFO: renamed from: o */
    float f7092o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f7093p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ UpdatableAnimationState f7094q;

    /* JADX INFO: renamed from: r */
    int f7095r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdatableAnimationState$animateToZero$1(UpdatableAnimationState updatableAnimationState, Continuation continuation) {
        super(continuation);
        this.f7094q = updatableAnimationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7093p = obj;
        this.f7095r |= Integer.MIN_VALUE;
        return this.f7094q.m4867h(null, null, this);
    }
}
