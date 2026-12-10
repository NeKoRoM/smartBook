package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {375}, m151443m = "readFloatSlow")
final class ByteChannelSequentialBase$readFloatSlow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169788l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169789m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169790n;

    /* JADX INFO: renamed from: o */
    int f169791o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readFloatSlow$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169790n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169789m = obj;
        this.f169791o |= Integer.MIN_VALUE;
        return this.f169790n.m148519W0(this);
    }
}
