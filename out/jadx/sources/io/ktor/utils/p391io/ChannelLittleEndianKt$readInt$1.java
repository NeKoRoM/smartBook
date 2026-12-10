package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {11}, m151443m = "readInt")
final class ChannelLittleEndianKt$readInt$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169996l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169997m;

    /* JADX INFO: renamed from: n */
    int f169998n;

    ChannelLittleEndianKt$readInt$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169997m = obj;
        this.f169998n |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148643e(null, null, this);
    }
}
