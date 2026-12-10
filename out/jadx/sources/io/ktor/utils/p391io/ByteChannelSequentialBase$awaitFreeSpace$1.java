package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {790}, m151443m = "awaitFreeSpace$suspendImpl")
final class ByteChannelSequentialBase$awaitFreeSpace$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169736l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169737m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169738n;

    /* JADX INFO: renamed from: o */
    int f169739o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$awaitFreeSpace$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169738n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169737m = obj;
        this.f169739o |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148553q0(this.f169738n, this);
    }
}
