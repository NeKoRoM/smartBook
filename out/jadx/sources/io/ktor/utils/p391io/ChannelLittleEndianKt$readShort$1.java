package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {7}, m151443m = "readShort")
final class ChannelLittleEndianKt$readShort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170006l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170007m;

    /* JADX INFO: renamed from: n */
    int f170008n;

    ChannelLittleEndianKt$readShort$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170007m = obj;
        this.f170008n |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148647i(null, null, this);
    }
}
