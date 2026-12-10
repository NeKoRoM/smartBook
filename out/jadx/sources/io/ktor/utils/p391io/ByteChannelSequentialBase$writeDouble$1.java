package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {180}, m151443m = "writeDouble$suspendImpl")
final class ByteChannelSequentialBase$writeDouble$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169866l;

    /* JADX INFO: renamed from: m */
    double f169867m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169868n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169869o;

    /* JADX INFO: renamed from: p */
    int f169870p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeDouble$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169869o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169868n = obj;
        this.f169870p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148493A1(this.f169869o, 0.0d, this);
    }
}
