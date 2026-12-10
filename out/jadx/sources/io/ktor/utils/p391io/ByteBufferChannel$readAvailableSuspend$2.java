package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {730, 734}, m151443m = "readAvailableSuspend")
final class ByteBufferChannel$readAvailableSuspend$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169485l;

    /* JADX INFO: renamed from: m */
    Object f169486m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169487n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169488o;

    /* JADX INFO: renamed from: p */
    int f169489p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readAvailableSuspend$2(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169488o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169487n = obj;
        this.f169489p |= Integer.MIN_VALUE;
        return this.f169488o.m148379o1(null, this);
    }
}
