package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2015}, m151443m = "readUTF8Line$suspendImpl")
final class ByteBufferChannel$readUTF8Line$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169585l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169586m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBufferChannel f169587n;

    /* JADX INFO: renamed from: o */
    int f169588o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readUTF8Line$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169587n = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169586m = obj;
        this.f169588o |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148294D1(this.f169587n, 0, this);
    }
}
