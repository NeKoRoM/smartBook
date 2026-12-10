package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.intrinsics.CancellableKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lkotlinx/coroutines/channels/LazyBroadcastCoroutine;", "E", "Lkotlinx/coroutines/channels/BroadcastCoroutine;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "t", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "", "i1", "()V", "Lkotlin/coroutines/Continuation;", "g", "Lkotlin/coroutines/Continuation;", "continuation", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class LazyBroadcastCoroutine<E> extends BroadcastCoroutine<E> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Continuation continuation;

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: i1 */
    protected void mo158608i1() throws Throwable {
        CancellableKt.m159555b(this.continuation, this);
    }

    @Override // kotlinx.coroutines.channels.BroadcastCoroutine, kotlinx.coroutines.channels.BroadcastChannel
    /* JADX INFO: renamed from: t */
    public ReceiveChannel mo158689t() {
        ReceiveChannel receiveChannelMo158689t = get_channel().mo158689t();
        start();
        return receiveChannelMo158689t;
    }
}
