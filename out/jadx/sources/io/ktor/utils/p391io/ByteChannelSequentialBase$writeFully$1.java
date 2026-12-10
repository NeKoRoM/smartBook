package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {193}, m151443m = "writeFully$suspendImpl")
final class ByteChannelSequentialBase$writeFully$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169876l;

    /* JADX INFO: renamed from: m */
    Object f169877m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169878n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169879o;

    /* JADX INFO: renamed from: p */
    int f169880p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeFully$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169879o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169878n = obj;
        this.f169880p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148497C1(this.f169879o, null, this);
    }
}
