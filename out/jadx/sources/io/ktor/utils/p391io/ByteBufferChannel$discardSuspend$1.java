package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1697}, m151443m = "discardSuspend")
final class ByteBufferChannel$discardSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169449l;

    /* JADX INFO: renamed from: m */
    Object f169450m;

    /* JADX INFO: renamed from: n */
    long f169451n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169452o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169453p;

    /* JADX INFO: renamed from: q */
    int f169454q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$discardSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169453p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169452o = obj;
        this.f169454q |= Integer.MIN_VALUE;
        return this.f169453p.m148323Q0(0L, 0L, this);
    }
}
