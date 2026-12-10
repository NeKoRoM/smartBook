package io.ktor.network.sockets;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.SocketImpl", m151441f = "SocketImpl.kt", m151442l = {47, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m151443m = "connect$ktor_network")
final class SocketImpl$connect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168593l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168594m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SocketImpl f168595n;

    /* JADX INFO: renamed from: o */
    int f168596o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SocketImpl$connect$1(SocketImpl socketImpl, Continuation continuation) {
        super(continuation);
        this.f168595n = socketImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168594m = obj;
        this.f168596o |= Integer.MIN_VALUE;
        return this.f168595n.m147681s(null, this);
    }
}
