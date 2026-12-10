package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {793}, m151443m = "readPacketSuspend")
final class ByteBufferChannel$readPacketSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169550l;

    /* JADX INFO: renamed from: m */
    Object f169551m;

    /* JADX INFO: renamed from: n */
    Object f169552n;

    /* JADX INFO: renamed from: o */
    int f169553o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169554p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBufferChannel f169555q;

    /* JADX INFO: renamed from: r */
    int f169556r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readPacketSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169555q = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169554p = obj;
        this.f169556r |= Integer.MIN_VALUE;
        return this.f169555q.m148404x1(0, null, null, this);
    }
}
