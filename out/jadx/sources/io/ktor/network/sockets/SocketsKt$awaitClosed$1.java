package io.ktor.network.sockets;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.SocketsKt", m151441f = "Sockets.kt", m151442l = {C24020c9.f164484K}, m151443m = "awaitClosed")
final class SocketsKt$awaitClosed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168615l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168616m;

    /* JADX INFO: renamed from: n */
    int f168617n;

    SocketsKt$awaitClosed$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168616m = obj;
        this.f168617n |= Integer.MIN_VALUE;
        return SocketsKt.m147710a(null, this);
    }
}
