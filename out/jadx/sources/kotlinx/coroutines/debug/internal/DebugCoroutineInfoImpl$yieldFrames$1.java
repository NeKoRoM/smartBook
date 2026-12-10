package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", m151441f = "DebugCoroutineInfoImpl.kt", m151442l = {169}, m151443m = "yieldFrames")
final class DebugCoroutineInfoImpl$yieldFrames$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181230l;

    /* JADX INFO: renamed from: m */
    Object f181231m;

    /* JADX INFO: renamed from: n */
    Object f181232n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181233o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DebugCoroutineInfo f181234p;

    /* JADX INFO: renamed from: q */
    int f181235q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DebugCoroutineInfoImpl$yieldFrames$1(DebugCoroutineInfo debugCoroutineInfo, Continuation continuation) {
        super(continuation);
        this.f181234p = debugCoroutineInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181233o = obj;
        this.f181235q |= Integer.MIN_VALUE;
        return this.f181234p.m159029k(null, null, this);
    }
}
