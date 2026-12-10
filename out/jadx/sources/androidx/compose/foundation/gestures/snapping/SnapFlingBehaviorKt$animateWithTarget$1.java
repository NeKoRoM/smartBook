package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", m151441f = "SnapFlingBehavior.kt", m151442l = {379}, m151443m = "animateWithTarget")
final class SnapFlingBehaviorKt$animateWithTarget$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    float f7150l;

    /* JADX INFO: renamed from: m */
    float f7151m;

    /* JADX INFO: renamed from: n */
    Object f7152n;

    /* JADX INFO: renamed from: o */
    Object f7153o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f7154p;

    /* JADX INFO: renamed from: q */
    int f7155q;

    SnapFlingBehaviorKt$animateWithTarget$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7154p = obj;
        this.f7155q |= Integer.MIN_VALUE;
        return SnapFlingBehaviorKt.m4942h(null, 0.0f, 0.0f, null, null, null, this);
    }
}
