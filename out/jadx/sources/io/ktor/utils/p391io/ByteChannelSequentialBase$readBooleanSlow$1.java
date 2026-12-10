package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {564, 566}, m151443m = "readBooleanSlow")
final class ByteChannelSequentialBase$readBooleanSlow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169776l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169777m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169778n;

    /* JADX INFO: renamed from: o */
    int f169779o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readBooleanSlow$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169778n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169777m = obj;
        this.f169779o |= Integer.MIN_VALUE;
        return this.f169778n.m148511Q0(this);
    }
}
