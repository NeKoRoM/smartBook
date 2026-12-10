package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {698}, m151443m = "readSuspendableSession$suspendImpl")
final class ByteChannelSequentialBase$readSuspendableSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169837l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169838m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169839n;

    /* JADX INFO: renamed from: o */
    int f169840o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readSuspendableSession$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169839n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169838m = obj;
        this.f169840o |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148548m1(this.f169839n, null, this);
    }
}
