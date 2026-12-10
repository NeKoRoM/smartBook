package coil.p513util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: coil.util.-Lifecycles$awaitStarted$1, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.util.-Lifecycles", m151441f = "Lifecycles.kt", m151442l = {44}, m151443m = "awaitStarted")
final class Lifecycles$awaitStarted$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50471l;

    /* JADX INFO: renamed from: m */
    Object f50472m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f50473n;

    /* JADX INFO: renamed from: o */
    int f50474o;

    Lifecycles$awaitStarted$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50473n = obj;
        this.f50474o |= Integer.MIN_VALUE;
        return Lifecycles.m43329a(null, this);
    }
}
