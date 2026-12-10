package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSSocket", m151441f = "TLSClientSessionJvm.kt", m151442l = {99, 58}, m151443m = "appDataInputLoop")
final class TLSSocket$appDataInputLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168923l;

    /* JADX INFO: renamed from: m */
    Object f168924m;

    /* JADX INFO: renamed from: n */
    Object f168925n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168926o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TLSSocket f168927p;

    /* JADX INFO: renamed from: q */
    int f168928q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSSocket$appDataInputLoop$1(TLSSocket tLSSocket, Continuation continuation) {
        super(continuation);
        this.f168927p = tLSSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168926o = obj;
        this.f168928q |= Integer.MIN_VALUE;
        return this.f168927p.m147949g(null, this);
    }
}
