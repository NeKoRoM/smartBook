package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {667}, m151443m = "discardSuspend")
final class ByteChannelSequentialBase$discardSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169746l;

    /* JADX INFO: renamed from: m */
    long f169747m;

    /* JADX INFO: renamed from: n */
    long f169748n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169749o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialBase f169750p;

    /* JADX INFO: renamed from: q */
    int f169751q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$discardSuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169750p = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169749o = obj;
        this.f169751q |= Integer.MIN_VALUE;
        return this.f169750p.m148562x0(0L, 0L, this);
    }
}
