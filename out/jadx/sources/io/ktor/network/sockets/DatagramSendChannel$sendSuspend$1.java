package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.DatagramSendChannel", m151441f = "DatagramSendChannel.kt", m151442l = {95}, m151443m = "sendSuspend")
final class DatagramSendChannel$sendSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168545l;

    /* JADX INFO: renamed from: m */
    Object f168546m;

    /* JADX INFO: renamed from: n */
    Object f168547n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168548o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DatagramSendChannel f168549p;

    /* JADX INFO: renamed from: q */
    int f168550q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSendChannel$sendSuspend$1(DatagramSendChannel datagramSendChannel, Continuation continuation) {
        super(continuation);
        this.f168549p = datagramSendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168548o = obj;
        this.f168550q |= Integer.MIN_VALUE;
        return this.f168549p.m147628h(null, null, this);
    }
}
