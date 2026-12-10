package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1116, 1118}, m151443m = "writeFullySuspend")
final class ByteBufferChannel$writeFullySuspend$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169637l;

    /* JADX INFO: renamed from: m */
    Object f169638m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169639n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169640o;

    /* JADX INFO: renamed from: p */
    int f169641p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeFullySuspend$3(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169640o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169639n = obj;
        this.f169641p |= Integer.MIN_VALUE;
        return this.f169640o.m148399v2(null, this);
    }
}
