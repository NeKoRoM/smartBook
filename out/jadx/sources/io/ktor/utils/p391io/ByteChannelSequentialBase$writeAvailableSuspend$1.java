package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {767, 768}, m151443m = "writeAvailableSuspend")
final class ByteChannelSequentialBase$writeAvailableSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169849l;

    /* JADX INFO: renamed from: m */
    Object f169850m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169851n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169852o;

    /* JADX INFO: renamed from: p */
    int f169853p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeAvailableSuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169852o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169851n = obj;
        this.f169853p |= Integer.MIN_VALUE;
        return this.f169852o.m148563x1(null, this);
    }
}
