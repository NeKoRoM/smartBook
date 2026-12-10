package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {483}, m151443m = "readAvailable$ktor_io")
final class ByteChannelSequentialBase$readAvailable$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169764l;

    /* JADX INFO: renamed from: m */
    Object f169765m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169766n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169767o;

    /* JADX INFO: renamed from: p */
    int f169768p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readAvailable$2(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169767o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169766n = obj;
        this.f169768p |= Integer.MIN_VALUE;
        return this.f169767o.m148573L0(null, this);
    }
}
