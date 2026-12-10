package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {541, 545}, m151443m = "readFully$suspendImpl")
final class ByteChannelSequentialBase$readFully$6 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169792l;

    /* JADX INFO: renamed from: m */
    Object f169793m;

    /* JADX INFO: renamed from: n */
    int f169794n;

    /* JADX INFO: renamed from: o */
    int f169795o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169796p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannelSequentialBase f169797q;

    /* JADX INFO: renamed from: r */
    int f169798r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readFully$6(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169797q = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169796p = obj;
        this.f169798r |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148523Y0(this.f169797q, null, 0, 0, this);
    }
}
