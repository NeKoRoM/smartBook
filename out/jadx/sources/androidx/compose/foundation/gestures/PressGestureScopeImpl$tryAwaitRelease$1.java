package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m151441f = "TapGestureDetector.kt", m151442l = {370}, m151443m = "tryAwaitRelease")
final class PressGestureScopeImpl$tryAwaitRelease$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6754l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6755m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PressGestureScopeImpl f6756n;

    /* JADX INFO: renamed from: o */
    int f6757o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressGestureScopeImpl$tryAwaitRelease$1(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
        super(continuation);
        this.f6756n = pressGestureScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6755m = obj;
        this.f6757o |= Integer.MIN_VALUE;
        return this.f6756n.mo4707c1(this);
    }
}
