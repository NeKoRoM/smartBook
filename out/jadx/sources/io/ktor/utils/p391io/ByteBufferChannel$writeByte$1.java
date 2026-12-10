package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {929, 929, 929, 2386, 2441, 929, 929, 2468}, m151443m = "writeByte$suspendImpl")
final class ByteBufferChannel$writeByte$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    byte f169624l;

    /* JADX INFO: renamed from: m */
    Object f169625m;

    /* JADX INFO: renamed from: n */
    Object f169626n;

    /* JADX INFO: renamed from: o */
    Object f169627o;

    /* JADX INFO: renamed from: p */
    int f169628p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169629q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169630r;

    /* JADX INFO: renamed from: s */
    int f169631s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeByte$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169630r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169629q = obj;
        this.f169631s |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148386q2(this.f169630r, (byte) 0, this);
    }
}
