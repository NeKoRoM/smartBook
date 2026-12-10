package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.ServerSocketImpl", m151441f = "ServerSocketImpl.kt", m151442l = {41}, m151443m = "acceptSuspend")
final class ServerSocketImpl$acceptSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168586l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168587m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ServerSocketImpl f168588n;

    /* JADX INFO: renamed from: o */
    int f168589o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServerSocketImpl$acceptSuspend$1(ServerSocketImpl serverSocketImpl, Continuation continuation) {
        super(continuation);
        this.f168588n = serverSocketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168587m = obj;
        this.f168589o |= Integer.MIN_VALUE;
        return this.f168588n.m147671a(this);
    }
}
