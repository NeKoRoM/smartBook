package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.sockets.CIOReaderKt", m151441f = "CIOReader.kt", m151442l = {133}, m151443m = "readFrom")
final class CIOReaderKt$readFrom$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168473l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168474m;

    /* JADX INFO: renamed from: n */
    int f168475n;

    CIOReaderKt$readFrom$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168474m = obj;
        this.f168475n |= Integer.MIN_VALUE;
        return CIOReaderKt.m147607e(null, null, this);
    }
}
