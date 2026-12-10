package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {43}, m151443m = "readDoubleLittleEndian")
final class ChannelLittleEndianKt$readDoubleLittleEndian$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f169989l;

    /* JADX INFO: renamed from: m */
    int f169990m;

    ChannelLittleEndianKt$readDoubleLittleEndian$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169989l = obj;
        this.f169990m |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148640b(null, this);
    }
}
