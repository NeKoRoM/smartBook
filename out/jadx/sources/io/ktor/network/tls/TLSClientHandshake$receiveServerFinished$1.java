package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientHandshake", m151441f = "TLSClientHandshake.kt", m151442l = {433}, m151443m = "receiveServerFinished")
final class TLSClientHandshake$receiveServerFinished$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168828l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168829m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TLSClientHandshake f168830n;

    /* JADX INFO: renamed from: o */
    int f168831o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLSClientHandshake$receiveServerFinished$1(TLSClientHandshake tLSClientHandshake, Continuation continuation) {
        super(continuation);
        this.f168830n = tLSClientHandshake;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168829m = obj;
        this.f168831o |= Integer.MIN_VALUE;
        return this.f168830n.m147859A(this);
    }
}
