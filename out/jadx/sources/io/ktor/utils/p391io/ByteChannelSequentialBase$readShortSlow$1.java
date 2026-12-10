package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {327}, m151443m = "readShortSlow")
final class ByteChannelSequentialBase$readShortSlow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169833l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169834m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169835n;

    /* JADX INFO: renamed from: o */
    int f169836o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readShortSlow$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169835n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169834m = obj;
        this.f169836o |= Integer.MIN_VALUE;
        return this.f169835n.m148547k1(this);
    }
}
