package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {456}, m151443m = "readPacketSuspend")
final class ByteChannelSequentialBase$readPacketSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169821l;

    /* JADX INFO: renamed from: m */
    Object f169822m;

    /* JADX INFO: renamed from: n */
    int f169823n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169824o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialBase f169825p;

    /* JADX INFO: renamed from: q */
    int f169826q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readPacketSuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169825p = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169824o = obj;
        this.f169826q |= Integer.MIN_VALUE;
        return this.f169825p.m148539g1(null, 0, this);
    }
}
