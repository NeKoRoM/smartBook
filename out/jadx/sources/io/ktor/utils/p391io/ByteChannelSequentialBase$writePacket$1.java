package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {186}, m151443m = "writePacket$suspendImpl")
final class ByteChannelSequentialBase$writePacket$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169905l;

    /* JADX INFO: renamed from: m */
    Object f169906m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169907n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169908o;

    /* JADX INFO: renamed from: p */
    int f169909p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writePacket$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169908o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169907n = obj;
        this.f169909p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148504H1(this.f169908o, null, this);
    }
}
