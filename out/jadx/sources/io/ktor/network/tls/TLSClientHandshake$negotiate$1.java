package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {160, 161, 164, 165}, m151443m = "negotiate")
final class TLSClientHandshake$negotiate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168815l;

    /* JADX INFO: renamed from: m */
    Object f168816m;

    /* JADX INFO: renamed from: n */
    Object f168817n;

    /* JADX INFO: renamed from: o */
    int f168818o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168819p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TLSClientHandshake f168820q;

    /* JADX INFO: renamed from: r */
    int f168821r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$negotiate$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168820q = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168819p = obj;
        this.f168821r |= Integer.MIN_VALUE;
        return this.f168820q.m147890z(this);
    }
}
