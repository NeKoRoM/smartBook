package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m151441f = "SnapFlingBehavior.kt", m151442l = {187}, m151443m = "tryApproach")
final class SnapFlingBehavior$tryApproach$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f7137l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SnapFlingBehavior f7138m;

    /* JADX INFO: renamed from: n */
    int f7139n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$tryApproach$1(SnapFlingBehavior snapFlingBehavior, Continuation continuation) {
        super(continuation);
        this.f7138m = snapFlingBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7137l = obj;
        this.f7139n |= Integer.MIN_VALUE;
        return this.f7138m.m4932k(null, 0.0f, 0.0f, null, this);
    }
}
