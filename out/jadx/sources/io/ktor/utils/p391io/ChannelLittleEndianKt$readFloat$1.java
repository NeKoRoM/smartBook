package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {19}, m151443m = "readFloat")
final class ChannelLittleEndianKt$readFloat$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169991l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169992m;

    /* JADX INFO: renamed from: n */
    int f169993n;

    ChannelLittleEndianKt$readFloat$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169992m = obj;
        this.f169993n |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148641c(null, null, this);
    }
}
