package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {772, 773}, m151443m = "writeAvailableSuspend")
final class ByteChannelSequentialBase$writeAvailableSuspend$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169854l;

    /* JADX INFO: renamed from: m */
    Object f169855m;

    /* JADX INFO: renamed from: n */
    int f169856n;

    /* JADX INFO: renamed from: o */
    int f169857o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169858p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannelSequentialBase f169859q;

    /* JADX INFO: renamed from: r */
    int f169860r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeAvailableSuspend$2(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169859q = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169858p = obj;
        this.f169860r |= Integer.MIN_VALUE;
        return this.f169859q.m148565y1(null, 0, 0, this);
    }
}
