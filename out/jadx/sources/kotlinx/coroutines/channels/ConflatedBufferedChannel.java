package kotlinx.coroutines.channels;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0090@¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001f¨\u0006&"}, m150671d2 = {"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "", "capacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "element", "", "isSendOp", "Lkotlinx/coroutines/channels/ChannelResult;", "L1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "K1", "H", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r1", "A", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "", "l1", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "v1", "()Z", "o", "I", TtmlNode.TAG_P, "Lkotlinx/coroutines/channels/BufferOverflow;", "G0", "isConflatedDropOldest", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class ConflatedBufferedChannel<E> extends BufferedChannel<E> {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i3, BufferOverflow bufferOverflow, Function1 function1) {
        super(i3, function1);
        this.capacity = i3;
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.m151767b(BufferedChannel.class).mo151714I() + " instead").toString());
        }
        if (i3 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i3 + " was specified").toString());
    }

    public /* synthetic */ ConflatedBufferedChannel(int i3, BufferOverflow bufferOverflow, Function1 function1, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, bufferOverflow, (i4 & 4) != 0 ? null : function1);
    }

    /* JADX INFO: renamed from: I1 */
    static /* synthetic */ Object m158974I1(ConflatedBufferedChannel conflatedBufferedChannel, Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionM159496c;
        Object objM158977L1 = conflatedBufferedChannel.m158977L1(obj, true);
        if (!(objM158977L1 instanceof ChannelResult.Closed)) {
            return Unit.f175455a;
        }
        ChannelResult.m158896e(objM158977L1);
        Function1 function1 = conflatedBufferedChannel.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionM159496c = OnUndeliveredElementKt.m159496c(function1, obj, null, 2, null)) == null) {
            throw conflatedBufferedChannel.m158829s0();
        }
        ExceptionsKt.m150662a(undeliveredElementExceptionM159496c, conflatedBufferedChannel.m158829s0());
        throw undeliveredElementExceptionM159496c;
    }

    /* JADX INFO: renamed from: J1 */
    static /* synthetic */ Object m158975J1(ConflatedBufferedChannel conflatedBufferedChannel, Object obj, Continuation continuation) {
        Object objM158977L1 = conflatedBufferedChannel.m158977L1(obj, true);
        if (objM158977L1 instanceof ChannelResult.Failed) {
            return Boxing.m151433a(false);
        }
        return Boxing.m151433a(true);
    }

    /* JADX INFO: renamed from: K1 */
    private final Object m158976K1(Object element, boolean isSendOp) {
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionM159496c;
        Object objMo147629A = super.mo147629A(element);
        if (ChannelResult.m158902k(objMo147629A) || ChannelResult.m158900i(objMo147629A)) {
            return objMo147629A;
        }
        if (!isSendOp || (function1 = this.onUndeliveredElement) == null || (undeliveredElementExceptionM159496c = OnUndeliveredElementKt.m159496c(function1, element, null, 2, null)) == null) {
            return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
        }
        throw undeliveredElementExceptionM159496c;
    }

    /* JADX INFO: renamed from: L1 */
    private final Object m158977L1(Object element, boolean isSendOp) {
        return this.onBufferOverflow == BufferOverflow.DROP_LATEST ? m158976K1(element, isSendOp) : m158833y1(element);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: A */
    public Object mo147629A(Object element) {
        return m158977L1(element, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* JADX INFO: renamed from: G0 */
    protected boolean mo158817G0() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: H */
    public Object mo147631H(Object obj, Continuation continuation) {
        return m158974I1(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* JADX INFO: renamed from: l1 */
    protected void mo158697l1(SelectInstance select, Object element) {
        Object objMo147629A = mo147629A(element);
        if (!(objMo147629A instanceof ChannelResult.Failed)) {
            select.mo159667d(Unit.f175455a);
        } else {
            if (!(objMo147629A instanceof ChannelResult.Closed)) {
                throw new IllegalStateException("unreachable");
            }
            ChannelResult.m158896e(objMo147629A);
            select.mo159667d(BufferedChannelKt.m158884z());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* JADX INFO: renamed from: r1 */
    public Object mo158828r1(Object obj, Continuation continuation) {
        return m158975J1(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* JADX INFO: renamed from: v1 */
    public boolean mo158831v1() {
        return false;
    }
}
