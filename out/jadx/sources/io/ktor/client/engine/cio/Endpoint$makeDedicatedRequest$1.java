package io.ktor.client.engine.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint", m151441f = "Endpoint.kt", m151442l = {98, 122, 123}, m151443m = "makeDedicatedRequest")
final class Endpoint$makeDedicatedRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166615l;

    /* JADX INFO: renamed from: m */
    Object f166616m;

    /* JADX INFO: renamed from: n */
    Object f166617n;

    /* JADX INFO: renamed from: o */
    Object f166618o;

    /* JADX INFO: renamed from: p */
    Object f166619p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f166620q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Endpoint f166621r;

    /* JADX INFO: renamed from: s */
    int f166622s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$makeDedicatedRequest$1(Endpoint endpoint, Continuation continuation) {
        super(continuation);
        this.f166621r = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166620q = obj;
        this.f166622s |= Integer.MIN_VALUE;
        return this.f166621r.m146214t(null, null, this);
    }
}
