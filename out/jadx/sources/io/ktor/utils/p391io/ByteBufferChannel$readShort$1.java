package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {2397}, m151443m = "readShort")
final class ByteBufferChannel$readShort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169567l;

    /* JADX INFO: renamed from: m */
    int f169568m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169569n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169570o;

    /* JADX INFO: renamed from: p */
    int f169571p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readShort$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169570o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169569n = obj;
        this.f169571p |= Integer.MIN_VALUE;
        return this.f169570o.mo148420I(this);
    }
}
