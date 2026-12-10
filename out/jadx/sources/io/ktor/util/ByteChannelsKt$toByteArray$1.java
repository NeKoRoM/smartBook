package io.ktor.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.ByteChannelsKt", m151441f = "ByteChannels.kt", m151442l = {90}, m151443m = "toByteArray")
final class ByteChannelsKt$toByteArray$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f169123l;

    /* JADX INFO: renamed from: m */
    int f169124m;

    ByteChannelsKt$toByteArray$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169123l = obj;
        this.f169124m |= Integer.MIN_VALUE;
        return ByteChannelsKt.m148058b(null, this);
    }
}
