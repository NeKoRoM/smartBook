package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {937, 937, 937, 2386, 2441, 937, 937, 2468}, m151443m = "writeInt$suspendImpl")
final class ByteBufferChannel$writeInt$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    int f169649l;

    /* JADX INFO: renamed from: m */
    int f169650m;

    /* JADX INFO: renamed from: n */
    Object f169651n;

    /* JADX INFO: renamed from: o */
    Object f169652o;

    /* JADX INFO: renamed from: p */
    Object f169653p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169654q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169655r;

    /* JADX INFO: renamed from: s */
    int f169656s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeInt$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169655r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169654q = obj;
        this.f169656s |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148408y2(this.f169655r, 0, this);
    }
}
