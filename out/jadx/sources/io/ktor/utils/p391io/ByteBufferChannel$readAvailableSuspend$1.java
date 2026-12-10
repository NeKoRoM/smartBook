package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {722, 726}, m151443m = "readAvailableSuspend")
final class ByteBufferChannel$readAvailableSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169478l;

    /* JADX INFO: renamed from: m */
    Object f169479m;

    /* JADX INFO: renamed from: n */
    int f169480n;

    /* JADX INFO: renamed from: o */
    int f169481o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169482p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBufferChannel f169483q;

    /* JADX INFO: renamed from: r */
    int f169484r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readAvailableSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169483q = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169482p = obj;
        this.f169484r |= Integer.MIN_VALUE;
        return this.f169483q.m148382p1(null, 0, 0, this);
    }
}
