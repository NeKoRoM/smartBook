package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1434, 1436}, m151443m = "writeSuspend")
final class ByteBufferChannel$writeSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169678l;

    /* JADX INFO: renamed from: m */
    Object f169679m;

    /* JADX INFO: renamed from: n */
    int f169680n;

    /* JADX INFO: renamed from: o */
    int f169681o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169682p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBufferChannel f169683q;

    /* JADX INFO: renamed from: r */
    int f169684r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169683q = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169682p = obj;
        this.f169684r |= Integer.MIN_VALUE;
        return this.f169683q.m148298E2(null, 0, 0, this);
    }
}
