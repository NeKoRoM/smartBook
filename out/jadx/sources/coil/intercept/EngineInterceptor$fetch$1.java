package coil.intercept;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor", m151441f = "EngineInterceptor.kt", m151442l = {169}, m151443m = "fetch")
final class EngineInterceptor$fetch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50130l;

    /* JADX INFO: renamed from: m */
    Object f50131m;

    /* JADX INFO: renamed from: n */
    Object f50132n;

    /* JADX INFO: renamed from: o */
    Object f50133o;

    /* JADX INFO: renamed from: p */
    Object f50134p;

    /* JADX INFO: renamed from: q */
    Object f50135q;

    /* JADX INFO: renamed from: r */
    Object f50136r;

    /* JADX INFO: renamed from: s */
    int f50137s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f50138t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ EngineInterceptor f50139u;

    /* JADX INFO: renamed from: v */
    int f50140v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$fetch$1(EngineInterceptor engineInterceptor, Continuation continuation) {
        super(continuation);
        this.f50139u = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50138t = obj;
        this.f50140v |= Integer.MIN_VALUE;
        return this.f50139u.m43030k(null, null, null, null, null, this);
    }
}
