package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {223, 284}, m151443m = "handleCertificatesAndKeys")
final class TLSClientHandshake$handleCertificatesAndKeys$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168787l;

    /* JADX INFO: renamed from: m */
    Object f168788m;

    /* JADX INFO: renamed from: n */
    Object f168789n;

    /* JADX INFO: renamed from: o */
    Object f168790o;

    /* JADX INFO: renamed from: p */
    Object f168791p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168792q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ TLSClientHandshake f168793r;

    /* JADX INFO: renamed from: s */
    int f168794s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$handleCertificatesAndKeys$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168793r = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168792q = obj;
        this.f168794s |= Integer.MIN_VALUE;
        return this.f168793r.m147886w(this);
    }
}
