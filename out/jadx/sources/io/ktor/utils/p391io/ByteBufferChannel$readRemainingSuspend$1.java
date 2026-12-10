package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2053}, m151443m = "readRemainingSuspend")
final class ByteBufferChannel$readRemainingSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169557l;

    /* JADX INFO: renamed from: m */
    Object f169558m;

    /* JADX INFO: renamed from: n */
    Object f169559n;

    /* JADX INFO: renamed from: o */
    Object f169560o;

    /* JADX INFO: renamed from: p */
    Object f169561p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169562q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169563r;

    /* JADX INFO: renamed from: s */
    int f169564s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readRemainingSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169563r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169562q = obj;
        this.f169564s |= Integer.MIN_VALUE;
        return this.f169563r.m148410z1(0L, this);
    }
}
