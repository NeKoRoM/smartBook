package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1737, 1739}, m151443m = "writePacketSuspend")
final class ByteBufferChannel$writePacketSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169665l;

    /* JADX INFO: renamed from: m */
    Object f169666m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169667n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169668o;

    /* JADX INFO: renamed from: p */
    int f169669p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writePacketSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169668o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169667n = obj;
        this.f169669p |= Integer.MIN_VALUE;
        return this.f169668o.m148289B2(null, this);
    }
}
