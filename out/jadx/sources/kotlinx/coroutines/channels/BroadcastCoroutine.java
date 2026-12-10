package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractCoroutine;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000f\u001a\u00020\u00032#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\tH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00032\u000e\u0010\r\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR \u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u000b\u0010*\u001a\u00020\u001a8\u0016X\u0097\u0005R\u001d\u0010,\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000&0+8\u0016X\u0096\u0005¨\u0006-"}, m150671d2 = {"Lkotlinx/coroutines/channels/BroadcastCoroutine;", "E", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "t", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "handler", "z", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "c", "(Ljava/util/concurrent/CancellationException;)V", "o0", "(Ljava/lang/Throwable;)V", "value", "D1", "(Lkotlin/Unit;)V", "", "handled", "z1", "(Ljava/lang/Throwable;Z)V", "f", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/channels/BroadcastChannel;", "C1", "()Lkotlinx/coroutines/channels/BroadcastChannel;", "_channel", "isActive", "()Z", "Lkotlinx/coroutines/channels/SendChannel;", "y", "()Lkotlinx/coroutines/channels/SendChannel;", "channel", "isClosedForSend", "Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
class BroadcastCoroutine<E> extends AbstractCoroutine<Unit> implements ProducerScope<E>, BroadcastChannel<E> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BroadcastChannel _channel;

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: A */
    public Object mo147629A(Object obj) {
        return this._channel.mo147629A(obj);
    }

    /* JADX INFO: renamed from: C1, reason: from getter */
    protected final BroadcastChannel get_channel() {
        return this._channel;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.AbstractCoroutine
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] */
    public void mo158244A1(Unit value) {
        SendChannel.DefaultImpls.m158990a(this._channel, null, 1, null);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: E */
    public boolean mo147630E() {
        return this._channel.mo147630E();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: H */
    public Object mo147631H(Object obj, Continuation continuation) {
        return this._channel.mo147631H(obj, continuation);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    /* JADX INFO: renamed from: c */
    public final void mo148631c(CancellationException cause) {
        if (cause == null) {
            cause = new JobCancellationException(mo158249u0(), null, this);
        }
        mo158614o0(cause);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: f */
    public boolean mo147634f(Throwable cause) {
        boolean zMo147634f = this._channel.mo147634f(cause);
        start();
        return zMo147634f;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine, kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: o0 */
    public void mo158614o0(Throwable cause) {
        CancellationException cancellationExceptionM158588r1 = JobSupport.m158588r1(this, cause, null, 1, null);
        this._channel.mo158688c(cancellationExceptionM158588r1);
        m158610m0(cancellationExceptionM158588r1);
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    /* JADX INFO: renamed from: t */
    public ReceiveChannel mo158689t() {
        return this._channel.mo158689t();
    }

    @Override // kotlinx.coroutines.channels.ProducerScope
    /* JADX INFO: renamed from: y */
    public SendChannel mo158703y() {
        return this;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: z */
    public void mo147637z(Function1 handler) {
        this._channel.mo147637z(handler);
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    /* JADX INFO: renamed from: z1 */
    protected void mo158251z1(Throwable cause, boolean handled) {
        if (this._channel.mo147634f(cause) || handled) {
            return;
        }
        CoroutineExceptionHandlerKt.m158401a(getContext(), cause);
    }
}
