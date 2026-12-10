package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1417}, m151443m = "writeFullySuspend")
final class ByteBufferChannel$writeFullySuspend$5 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169642l;

    /* JADX INFO: renamed from: m */
    Object f169643m;

    /* JADX INFO: renamed from: n */
    int f169644n;

    /* JADX INFO: renamed from: o */
    int f169645o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169646p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBufferChannel f169647q;

    /* JADX INFO: renamed from: r */
    int f169648r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeFullySuspend$5(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169647q = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169646p = obj;
        this.f169648r |= Integer.MIN_VALUE;
        return this.f169647q.m148405x2(null, 0, 0, this);
    }
}
