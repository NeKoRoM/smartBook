package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1705, 1713}, m151443m = "readBlockSuspend")
final class ByteBufferChannel$readBlockSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169495l;

    /* JADX INFO: renamed from: m */
    Object f169496m;

    /* JADX INFO: renamed from: n */
    int f169497n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169498o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169499p;

    /* JADX INFO: renamed from: q */
    int f169500q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readBlockSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169499p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169498o = obj;
        this.f169500q |= Integer.MIN_VALUE;
        return this.f169499p.m148385q1(0, null, this);
    }
}
