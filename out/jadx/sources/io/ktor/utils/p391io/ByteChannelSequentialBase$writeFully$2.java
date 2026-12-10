package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {204}, m151443m = "writeFully$suspendImpl")
final class ByteChannelSequentialBase$writeFully$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169881l;

    /* JADX INFO: renamed from: m */
    Object f169882m;

    /* JADX INFO: renamed from: n */
    int f169883n;

    /* JADX INFO: renamed from: o */
    int f169884o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169885p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteChannelSequentialBase f169886q;

    /* JADX INFO: renamed from: r */
    int f169887r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeFully$2(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169886q = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169885p = obj;
        this.f169887r |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148498D1(this.f169886q, null, 0, 0, this);
    }
}
