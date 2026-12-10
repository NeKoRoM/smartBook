package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1866}, m151443m = "awaitAtLeastSuspend")
final class ByteBufferChannel$awaitAtLeastSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169423l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169424m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBufferChannel f169425n;

    /* JADX INFO: renamed from: o */
    int f169426o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$awaitAtLeastSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169425n = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169424m = obj;
        this.f169426o |= Integer.MIN_VALUE;
        return this.f169425n.m148299F0(0, this);
    }
}
