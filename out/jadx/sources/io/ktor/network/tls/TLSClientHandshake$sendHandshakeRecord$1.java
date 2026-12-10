package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {467}, m151443m = "sendHandshakeRecord")
final class TLSClientHandshake$sendHandshakeRecord$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168850l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168851m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TLSClientHandshake f168852n;

    /* JADX INFO: renamed from: o */
    int f168853o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$sendHandshakeRecord$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168852n = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168851m = obj;
        this.f168853o |= Integer.MIN_VALUE;
        return this.f168852n.m147867I(null, null, this);
    }
}
