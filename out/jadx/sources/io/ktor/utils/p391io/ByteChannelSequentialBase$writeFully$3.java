package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {218}, m151443m = "writeFully-JT6ljtQ$suspendImpl")
final class ByteChannelSequentialBase$writeFully$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169888l;

    /* JADX INFO: renamed from: m */
    Object f169889m;

    /* JADX INFO: renamed from: n */
    int f169890n;

    /* JADX INFO: renamed from: o */
    int f169891o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169892p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannelSequentialBase f169893q;

    /* JADX INFO: renamed from: r */
    int f169894r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeFully$3(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169893q = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169892p = obj;
        this.f169894r |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148499E1(this.f169893q, null, 0, 0, this);
    }
}
