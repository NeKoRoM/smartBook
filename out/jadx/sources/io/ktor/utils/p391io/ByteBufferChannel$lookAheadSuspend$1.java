package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1785, 1787, 1792, 1797, 1799, 1803}, m151443m = "lookAheadSuspend$suspendImpl")
final class ByteBufferChannel$lookAheadSuspend$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169461l;

    /* JADX INFO: renamed from: m */
    Object f169462m;

    /* JADX INFO: renamed from: n */
    Object f169463n;

    /* JADX INFO: renamed from: o */
    Object f169464o;

    /* JADX INFO: renamed from: p */
    Object f169465p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169466q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169467r;

    /* JADX INFO: renamed from: s */
    int f169468s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$lookAheadSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169467r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169466q = obj;
        this.f169468s |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148344a1(this.f169467r, null, this);
    }
}
