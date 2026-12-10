package kotlinx.coroutines.channels;

import com.google.android.gms.ads.RequestConfiguration;
import io.ktor.utils.p391io.pool.AbstractC24756a;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0001\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r038\u0002X\u0082\u0004¨\u00065"}, m150671d2 = {"Lkotlinx/coroutines/channels/ChannelSegment;", "E", "Lkotlinx/coroutines/internal/Segment;", "", "id", "prev", "Lkotlinx/coroutines/channels/BufferedChannel;", "channel", "", "pointers", "<init>", "(JLkotlinx/coroutines/channels/ChannelSegment;Lkotlinx/coroutines/channels/BufferedChannel;I)V", "index", "", "value", "", "(ILjava/lang/Object;)V", "element", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "A", "(I)Ljava/lang/Object;", "D", "w", "(I)V", "B", "F", "from", "to", "", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "receiver", "C", "(IZ)V", "g", "Lkotlinx/coroutines/channels/BufferedChannel;", "_channel", "y", "()Lkotlinx/coroutines/channels/BufferedChannel;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChannelSegment<E> extends Segment<ChannelSegment<E>> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final BufferedChannel _channel;

    /* JADX INFO: renamed from: h */
    private final /* synthetic */ AtomicReferenceArray f180936h;

    public ChannelSegment(long j3, ChannelSegment channelSegment, BufferedChannel bufferedChannel, int i3) {
        super(j3, channelSegment, i3);
        this._channel = bufferedChannel;
        this.f180936h = new AtomicReferenceArray(BufferedChannelKt.f180905b * 2);
    }

    /* JADX INFO: renamed from: E */
    private final void m158908E(int index, Object value) {
        getF180936h().set(index * 2, value);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    private final /* synthetic */ AtomicReferenceArray getF180936h() {
        return this.f180936h;
    }

    /* JADX INFO: renamed from: A */
    public final Object m158910A(int index) {
        return getF180936h().get(index * 2);
    }

    /* JADX INFO: renamed from: B */
    public final Object m158911B(int index) {
        return getF180936h().get((index * 2) + 1);
    }

    /* JADX INFO: renamed from: C */
    public final void m158912C(int index, boolean receiver) {
        if (receiver) {
            m158921y().m158818H1((this.id * ((long) BufferedChannelKt.f180905b)) + ((long) index));
        }
        m159502t();
    }

    /* JADX INFO: renamed from: D */
    public final Object m158913D(int index) {
        Object objM158910A = m158910A(index);
        m158919w(index);
        return objM158910A;
    }

    /* JADX INFO: renamed from: F */
    public final void m158914F(int index, Object value) {
        getF180936h().set((index * 2) + 1, value);
    }

    /* JADX INFO: renamed from: G */
    public final void m158915G(int index, Object element) {
        m158908E(index, element);
    }

    @Override // kotlinx.coroutines.internal.Segment
    /* JADX INFO: renamed from: r */
    public int mo158916r() {
        return BufferedChannelKt.f180905b;
    }

    @Override // kotlinx.coroutines.internal.Segment
    /* JADX INFO: renamed from: s */
    public void mo158917s(int index, Throwable cause, CoroutineContext context) {
        Function1 function1;
        Function1 function2;
        int i3 = BufferedChannelKt.f180905b;
        boolean z2 = index >= i3;
        if (z2) {
            index -= i3;
        }
        Object objM158910A = m158910A(index);
        while (true) {
            Object objM158911B = m158911B(index);
            if ((objM158911B instanceof Waiter) || (objM158911B instanceof WaiterEB)) {
                if (m158918v(index, objM158911B, z2 ? BufferedChannelKt.f180913j : BufferedChannelKt.f180914k)) {
                    m158919w(index);
                    m158912C(index, !z2);
                    if (!z2 || (function1 = m158921y().onUndeliveredElement) == null) {
                        return;
                    }
                    OnUndeliveredElementKt.m159494a(function1, objM158910A, context);
                    return;
                }
            } else {
                if (objM158911B == BufferedChannelKt.f180913j || objM158911B == BufferedChannelKt.f180914k) {
                    break;
                }
                if (objM158911B != BufferedChannelKt.f180910g && objM158911B != BufferedChannelKt.f180909f) {
                    if (objM158911B == BufferedChannelKt.f180912i || objM158911B == BufferedChannelKt.f180907d || objM158911B == BufferedChannelKt.m158884z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM158911B).toString());
                }
            }
        }
        m158919w(index);
        if (!z2 || (function2 = m158921y().onUndeliveredElement) == null) {
            return;
        }
        OnUndeliveredElementKt.m159494a(function2, objM158910A, context);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m158918v(int index, Object from, Object to) {
        return AbstractC24756a.m149191a(getF180936h(), (index * 2) + 1, from, to);
    }

    /* JADX INFO: renamed from: w */
    public final void m158919w(int index) {
        m158908E(index, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m158920x(int index, Object update) {
        return getF180936h().getAndSet((index * 2) + 1, update);
    }

    /* JADX INFO: renamed from: y */
    public final BufferedChannel m158921y() {
        BufferedChannel bufferedChannel = this._channel;
        Intrinsics.m151741g(bufferedChannel);
        return bufferedChannel;
    }
}
