package io.ktor.utils.p391io;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {C24020c9.f164483J}, m151443m = "readLongLittleEndian")
final class ChannelLittleEndianKt$readLongLittleEndian$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f170004l;

    /* JADX INFO: renamed from: m */
    int f170005m;

    ChannelLittleEndianKt$readLongLittleEndian$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170004l = obj;
        this.f170005m |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148646h(null, this);
    }
}
