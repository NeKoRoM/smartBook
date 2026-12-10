package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteReadChannelKt", m151441f = "ByteReadChannel.kt", m151442l = {226}, m151443m = "discardExact")
final class ByteReadChannelKt$discardExact$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f169976l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169977m;

    /* JADX INFO: renamed from: n */
    int f169978n;

    ByteReadChannelKt$discardExact$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169977m = obj;
        this.f169978n |= Integer.MIN_VALUE;
        return ByteReadChannelKt.m148618f(null, 0L, this);
    }
}
