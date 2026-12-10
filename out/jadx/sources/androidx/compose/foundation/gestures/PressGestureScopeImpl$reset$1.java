package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m151441f = "TapGestureDetector.kt", m151442l = {357}, m151443m = "reset")
final class PressGestureScopeImpl$reset$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6750l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6751m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PressGestureScopeImpl f6752n;

    /* JADX INFO: renamed from: o */
    int f6753o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressGestureScopeImpl$reset$1(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
        super(continuation);
        this.f6752n = pressGestureScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6751m = obj;
        this.f6753o |= Integer.MIN_VALUE;
        return this.f6752n.m4711p(this);
    }
}
