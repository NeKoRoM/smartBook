package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {722}, m151443m = "readUTF8Line$suspendImpl")
final class ByteChannelSequentialBase$readUTF8Line$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169841l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169842m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteChannelSequentialBase f169843n;

    /* JADX INFO: renamed from: o */
    int f169844o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readUTF8Line$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169843n = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169842m = obj;
        this.f169844o |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148550n1(this.f169843n, 0, this);
    }
}
