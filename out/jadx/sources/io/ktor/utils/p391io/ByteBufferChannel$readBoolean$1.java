package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {811}, m151443m = "readBoolean")
final class ByteBufferChannel$readBoolean$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f169501l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ByteBufferChannel f169502m;

    /* JADX INFO: renamed from: n */
    int f169503n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readBoolean$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169502m = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169501l = obj;
        this.f169503n |= Integer.MIN_VALUE;
        return this.f169502m.m148468r1(this);
    }
}
