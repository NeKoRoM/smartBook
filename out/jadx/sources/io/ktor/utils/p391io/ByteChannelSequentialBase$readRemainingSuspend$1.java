package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {423}, m151443m = "readRemainingSuspend")
final class ByteChannelSequentialBase$readRemainingSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169827l;

    /* JADX INFO: renamed from: m */
    Object f169828m;

    /* JADX INFO: renamed from: n */
    long f169829n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169830o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialBase f169831p;

    /* JADX INFO: renamed from: q */
    int f169832q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readRemainingSuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169831p = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169830o = obj;
        this.f169832q |= Integer.MIN_VALUE;
        return this.f169831p.m148543i1(null, 0L, this);
    }
}
