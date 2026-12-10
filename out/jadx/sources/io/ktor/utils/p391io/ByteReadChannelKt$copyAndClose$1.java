package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteReadChannelKt", m151441f = "ByteReadChannel.kt", m151442l = {255}, m151443m = "copyAndClose")
final class ByteReadChannelKt$copyAndClose$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169973l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169974m;

    /* JADX INFO: renamed from: n */
    int f169975n;

    ByteReadChannelKt$copyAndClose$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169974m = obj;
        this.f169975n |= Integer.MIN_VALUE;
        return ByteReadChannelKt.m148614b(null, null, 0L, this);
    }
}
