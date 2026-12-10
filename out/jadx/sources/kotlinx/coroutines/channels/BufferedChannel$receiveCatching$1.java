package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.BufferedChannel", m151441f = "BufferedChannel.kt", m151442l = {759}, m151443m = "receiveCatching-JP2dKIU$suspendImpl")
final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f180892l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BufferedChannel f180893m;

    /* JADX INFO: renamed from: n */
    int f180894n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatching$1(BufferedChannel bufferedChannel, Continuation continuation) {
        super(continuation);
        this.f180893m = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180892l = obj;
        this.f180894n |= Integer.MIN_VALUE;
        Object objM158769h1 = BufferedChannel.m158769h1(this.f180893m, this);
        return objM158769h1 == IntrinsicsKt.m151432f() ? objM158769h1 : ChannelResult.m158893b(objM158769h1);
    }
}
