package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.DatagramSendChannel", m151441f = "DatagramSendChannel.kt", m151442l = {160, 76}, m151443m = "send")
final class DatagramSendChannel$send$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168534l;

    /* JADX INFO: renamed from: m */
    Object f168535m;

    /* JADX INFO: renamed from: n */
    Object f168536n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168537o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DatagramSendChannel f168538p;

    /* JADX INFO: renamed from: q */
    int f168539q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSendChannel$send$1(DatagramSendChannel datagramSendChannel, Continuation continuation) {
        super(continuation);
        this.f168538p = datagramSendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168537o = obj;
        this.f168539q |= Integer.MIN_VALUE;
        return this.f168538p.mo147631H(null, this);
    }
}
