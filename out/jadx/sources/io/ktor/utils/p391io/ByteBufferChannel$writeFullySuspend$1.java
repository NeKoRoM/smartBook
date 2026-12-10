package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1106, 1108}, m151443m = "writeFullySuspend")
final class ByteBufferChannel$writeFullySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169632l;

    /* JADX INFO: renamed from: m */
    Object f169633m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169634n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169635o;

    /* JADX INFO: renamed from: p */
    int f169636p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeFullySuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169635o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169634n = obj;
        this.f169636p |= Integer.MIN_VALUE;
        return this.f169635o.m148402w2(null, this);
    }
}
