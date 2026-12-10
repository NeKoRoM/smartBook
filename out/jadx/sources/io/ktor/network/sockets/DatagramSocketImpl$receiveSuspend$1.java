package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.DatagramSocketImpl", m151441f = "DatagramSocketImpl.kt", m151442l = {88}, m151443m = "receiveSuspend")
final class DatagramSocketImpl$receiveSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168558l;

    /* JADX INFO: renamed from: m */
    Object f168559m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168560n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DatagramSocketImpl f168561o;

    /* JADX INFO: renamed from: p */
    int f168562p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSocketImpl$receiveSuspend$1(DatagramSocketImpl datagramSocketImpl, Continuation continuation) {
        super(continuation);
        this.f168561o = datagramSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168560n = obj;
        this.f168562p |= Integer.MIN_VALUE;
        return this.f168561o.m147647x(null, this);
    }
}
