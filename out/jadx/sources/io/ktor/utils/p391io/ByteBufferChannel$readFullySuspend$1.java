package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {578}, m151443m = "readFullySuspend")
final class ByteBufferChannel$readFullySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169519l;

    /* JADX INFO: renamed from: m */
    Object f169520m;

    /* JADX INFO: renamed from: n */
    int f169521n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169522o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169523p;

    /* JADX INFO: renamed from: q */
    int f169524q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readFullySuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169523p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169522o = obj;
        this.f169524q |= Integer.MIN_VALUE;
        return this.f169523p.m148395u1(null, 0, this);
    }
}
