package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.ConnectUtilsJvmKt", m151441f = "ConnectUtilsJvm.kt", m151442l = {21}, m151443m = "connect")
final class ConnectUtilsJvmKt$connect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168519l;

    /* JADX INFO: renamed from: m */
    Object f168520m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168521n;

    /* JADX INFO: renamed from: o */
    int f168522o;

    ConnectUtilsJvmKt$connect$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168521n = obj;
        this.f168522o |= Integer.MIN_VALUE;
        return ConnectUtilsJvmKt.m147619a(null, null, null, this);
    }
}
