package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {174}, m151443m = "writeFloat$suspendImpl")
final class ByteChannelSequentialBase$writeFloat$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169871l;

    /* JADX INFO: renamed from: m */
    float f169872m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169873n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169874o;

    /* JADX INFO: renamed from: p */
    int f169875p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeFloat$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169874o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169873n = obj;
        this.f169875p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148495B1(this.f169874o, 0.0f, this);
    }
}
