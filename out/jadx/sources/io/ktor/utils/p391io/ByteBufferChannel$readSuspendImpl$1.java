package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2196}, m151443m = "readSuspendImpl")
final class ByteBufferChannel$readSuspendImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169572l;

    /* JADX INFO: renamed from: m */
    int f169573m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169574n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169575o;

    /* JADX INFO: renamed from: p */
    int f169576p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readSuspendImpl$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169575o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169574n = obj;
        this.f169576p |= Integer.MIN_VALUE;
        return this.f169575o.m148288B1(0, this);
    }
}
