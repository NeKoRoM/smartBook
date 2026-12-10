package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1073, 1075, 1077}, m151443m = "writeAvailableSuspend")
final class ByteBufferChannel$writeAvailableSuspend$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169619l;

    /* JADX INFO: renamed from: m */
    Object f169620m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169621n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169622o;

    /* JADX INFO: renamed from: p */
    int f169623p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeAvailableSuspend$3(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169622o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169621n = obj;
        this.f169623p |= Integer.MIN_VALUE;
        return this.f169622o.m148380o2(null, this);
    }
}
