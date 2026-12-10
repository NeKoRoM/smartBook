package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {811}, m151443m = "peekTo-lBXzO7A")
final class ByteChannelSequentialBase$peekTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169752l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169753m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169754n;

    /* JADX INFO: renamed from: o */
    int f169755o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$peekTo$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169754n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169753m = obj;
        this.f169755o |= Integer.MIN_VALUE;
        return this.f169754n.mo148475x(null, 0L, 0L, 0L, 0L, this);
    }
}
