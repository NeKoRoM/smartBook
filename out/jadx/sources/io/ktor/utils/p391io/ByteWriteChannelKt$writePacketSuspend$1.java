package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteWriteChannelKt", m151441f = "ByteWriteChannel.kt", m151442l = {199, 199}, m151443m = "writePacketSuspend")
final class ByteWriteChannelKt$writePacketSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169979l;

    /* JADX INFO: renamed from: m */
    Object f169980m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169981n;

    /* JADX INFO: renamed from: o */
    int f169982o;

    ByteWriteChannelKt$writePacketSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169981n = obj;
        this.f169982o |= Integer.MIN_VALUE;
        return ByteWriteChannelKt.m148625c(null, null, this);
    }
}
