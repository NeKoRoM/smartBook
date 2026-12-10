package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2397}, m151443m = "readInt")
final class ByteBufferChannel$readInt$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169540l;

    /* JADX INFO: renamed from: m */
    int f169541m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169542n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169543o;

    /* JADX INFO: renamed from: p */
    int f169544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readInt$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169543o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169542n = obj;
        this.f169544p |= Integer.MIN_VALUE;
        return this.f169543o.mo148471t(this);
    }
}
