package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSSocket", m151441f = "TLSClientSessionJvm.kt", m151442l = {76, 80}, m151443m = "appDataOutputLoop")
final class TLSSocket$appDataOutputLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168929l;

    /* JADX INFO: renamed from: m */
    Object f168930m;

    /* JADX INFO: renamed from: n */
    Object f168931n;

    /* JADX INFO: renamed from: o */
    Object f168932o;

    /* JADX INFO: renamed from: p */
    Object f168933p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168934q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ TLSSocket f168935r;

    /* JADX INFO: renamed from: s */
    int f168936s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSSocket$appDataOutputLoop$1(TLSSocket tLSSocket, Continuation continuation) {
        super(continuation);
        this.f168935r = tLSSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168934q = obj;
        this.f168936s |= Integer.MIN_VALUE;
        return this.f168935r.m147950i(null, this);
    }
}
