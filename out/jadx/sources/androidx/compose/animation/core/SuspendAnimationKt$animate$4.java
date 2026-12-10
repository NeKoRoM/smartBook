package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SuspendAnimationKt", m151441f = "SuspendAnimation.kt", m151442l = {239, 278}, m151443m = "animate")
final class SuspendAnimationKt$animate$4<T, V extends AnimationVector> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5167l;

    /* JADX INFO: renamed from: m */
    Object f5168m;

    /* JADX INFO: renamed from: n */
    Object f5169n;

    /* JADX INFO: renamed from: o */
    Object f5170o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f5171p;

    /* JADX INFO: renamed from: q */
    int f5172q;

    SuspendAnimationKt$animate$4(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5171p = obj;
        this.f5172q |= Integer.MIN_VALUE;
        return SuspendAnimationKt.m3548c(null, null, 0L, null, this);
    }
}
