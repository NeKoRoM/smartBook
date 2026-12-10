package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {23}, m151443m = "readDouble")
final class ChannelLittleEndianKt$readDouble$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169986l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169987m;

    /* JADX INFO: renamed from: n */
    int f169988n;

    ChannelLittleEndianKt$readDouble$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169987m = obj;
        this.f169988n |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148639a(null, null, this);
    }
}
