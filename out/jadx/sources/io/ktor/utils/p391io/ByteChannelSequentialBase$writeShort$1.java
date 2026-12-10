package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {156}, m151443m = "writeShort$suspendImpl")
final class ByteChannelSequentialBase$writeShort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169910l;

    /* JADX INFO: renamed from: m */
    short f169911m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169912n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169913o;

    /* JADX INFO: renamed from: p */
    int f169914p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeShort$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169913o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169912n = obj;
        this.f169914p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148505I1(this.f169913o, (short) 0, this);
    }
}
