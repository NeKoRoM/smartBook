package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.ChannelLittleEndianKt", m151441f = "ChannelLittleEndian.kt", m151442l = {15}, m151443m = "readLong")
final class ChannelLittleEndianKt$readLong$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170001l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170002m;

    /* JADX INFO: renamed from: n */
    int f170003n;

    ChannelLittleEndianKt$readLong$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170002m = obj;
        this.f170003n |= Integer.MIN_VALUE;
        return ChannelLittleEndianKt.m148645g(null, null, this);
    }
}
