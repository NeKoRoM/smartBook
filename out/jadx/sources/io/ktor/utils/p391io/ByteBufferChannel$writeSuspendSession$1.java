package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1830}, m151443m = "writeSuspendSession$suspendImpl")
final class ByteBufferChannel$writeSuspendSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169690l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169691m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteBufferChannel f169692n;

    /* JADX INFO: renamed from: o */
    int f169693o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeSuspendSession$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169692n = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169691m = obj;
        this.f169693o |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148307H2(this.f169692n, null, this);
    }
}
