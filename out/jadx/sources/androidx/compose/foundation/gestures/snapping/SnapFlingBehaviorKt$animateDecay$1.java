package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", m151441f = "SnapFlingBehavior.kt", m151442l = {334}, m151443m = "animateDecay")
final class SnapFlingBehaviorKt$animateDecay$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    float f7141l;

    /* JADX INFO: renamed from: m */
    Object f7142m;

    /* JADX INFO: renamed from: n */
    Object f7143n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f7144o;

    /* JADX INFO: renamed from: p */
    int f7145p;

    SnapFlingBehaviorKt$animateDecay$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7144o = obj;
        this.f7145p |= Integer.MIN_VALUE;
        return SnapFlingBehaviorKt.m4940f(null, 0.0f, null, null, null, this);
    }
}
