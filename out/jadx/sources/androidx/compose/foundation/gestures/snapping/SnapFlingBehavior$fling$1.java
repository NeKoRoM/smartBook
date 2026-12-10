package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m151441f = "SnapFlingBehavior.kt", m151442l = {123}, m151443m = "fling")
final class SnapFlingBehavior$fling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f7120l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f7121m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SnapFlingBehavior f7122n;

    /* JADX INFO: renamed from: o */
    int f7123o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$fling$1(SnapFlingBehavior snapFlingBehavior, Continuation continuation) {
        super(continuation);
        this.f7122n = snapFlingBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f7121m = obj;
        this.f7123o |= Integer.MIN_VALUE;
        return this.f7122n.m4929h(null, 0.0f, null, this);
    }
}
