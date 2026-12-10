package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2334}, m151443m = "peekTo-lBXzO7A$suspendImpl")
final class ByteBufferChannel$peekTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169469l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169470m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBufferChannel f169471n;

    /* JADX INFO: renamed from: o */
    int f169472o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$peekTo$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169471n = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169470m = obj;
        this.f169472o |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148349c1(this.f169471n, null, 0L, 0L, 0L, 0L, this);
    }
}
