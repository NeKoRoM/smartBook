package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {168}, m151443m = "writeLong$suspendImpl")
final class ByteChannelSequentialBase$writeLong$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169900l;

    /* JADX INFO: renamed from: m */
    long f169901m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169902n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169903o;

    /* JADX INFO: renamed from: p */
    int f169904p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeLong$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169903o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169902n = obj;
        this.f169904p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148503G1(this.f169903o, 0L, this);
    }
}
