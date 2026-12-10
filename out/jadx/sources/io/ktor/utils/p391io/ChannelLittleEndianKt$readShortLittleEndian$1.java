package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {27}, m151443m = "readShortLittleEndian")
final class ChannelLittleEndianKt$readShortLittleEndian$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f170009l;

    /* JADX INFO: renamed from: m */
    int f170010m;

    ChannelLittleEndianKt$readShortLittleEndian$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170009l = obj;
        this.f170010m |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148648j(null, this);
    }
}
