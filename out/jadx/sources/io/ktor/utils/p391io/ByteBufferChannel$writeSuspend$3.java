package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2372}, m151443m = "writeSuspend")
final class ByteBufferChannel$writeSuspend$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169685l;

    /* JADX INFO: renamed from: m */
    int f169686m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169687n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169688o;

    /* JADX INFO: renamed from: p */
    int f169689p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeSuspend$3(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169688o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169687n = obj;
        this.f169689p |= Integer.MIN_VALUE;
        return this.f169688o.m148295D2(0, this);
    }
}
