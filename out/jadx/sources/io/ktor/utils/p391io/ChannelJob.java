package io.ktor.utils.p391io;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.SelectClause0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0016H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001b*\u00020\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010 \u001a\u00060\u000ej\u0002`\u000fH\u0097\u0001¢\u0006\u0004\b \u0010!JM\u0010,\u001a\u00020+2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2'\u0010*\u001a#\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110%j\u0002`)H\u0097\u0001¢\u0006\u0004\b,\u0010-J9\u0010.\u001a\u00020+2'\u0010*\u001a#\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110%j\u0002`)H\u0096\u0001¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u0011H\u0096Aø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001c\u00103\u001a\u0002022\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0096\u0001¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u0002022\u0006\u00105\u001a\u000202H\u0096\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00030B8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020\"8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u00109R\u0014\u0010G\u001a\u00020\"8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bG\u00109R\u0014\u0010I\u001a\u00020\"8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bH\u00109R\u0018\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020L8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bM\u0010N\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, m150671d2 = {"Lio/ktor/utils/io/ChannelJob;", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/WriterJob;", "Lkotlinx/coroutines/Job;", "delegate", "Lio/ktor/utils/io/ByteChannel;", "channel", "<init>", "(Lkotlinx/coroutines/Job;Lio/ktor/utils/io/ByteChannel;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "Y", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "c", "(Ljava/util/concurrent/CancellationException;)V", "R", "initial", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "E", "Lkotlin/coroutines/CoroutineContext$Key;", C14170v8.h.f104159W, "get", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "i0", "()Ljava/util/concurrent/CancellationException;", "", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "b0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "r", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "r0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "minusKey", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;", "context", "plus", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "start", "()Z", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/Job;", "Lio/ktor/utils/io/ByteChannel;", "f", "()Lio/ktor/utils/io/ByteChannel;", "Lkotlin/sequences/Sequence;", "a", "()Lkotlin/sequences/Sequence;", "children", "isActive", "isCancelled", C13832nb.f102296q, "isCompleted", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/selects/SelectClause0;", "W", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class ChannelJob implements ReaderJob, WriterJob, Job {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Job delegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteChannel channel;

    public ChannelJob(Job delegate, ByteChannel channel) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(channel, "channel");
        this.delegate = delegate;
        this.channel = channel;
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: W */
    public SelectClause0 mo148627W() {
        return this.delegate.mo148627W();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: Y */
    public ChildHandle mo148628Y(ChildJob child) {
        Intrinsics.m151744j(child, "child");
        return this.delegate.mo148628Y(child);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public Sequence mo148629a() {
        return this.delegate.mo148629a();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: b0 */
    public DisposableHandle mo148630b0(boolean onCancelling, boolean invokeImmediately, Function1 handler) {
        Intrinsics.m151744j(handler, "handler");
        return this.delegate.mo148630b0(onCancelling, invokeImmediately, handler);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: c */
    public void mo148631c(CancellationException cause) {
        this.delegate.mo148631c(cause);
    }

    @Override // io.ktor.utils.p391io.ReaderJob
    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ByteChannel mo148638y() {
        return this.channel;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object initial, Function2 operation) {
        Intrinsics.m151744j(operation, "operation");
        return this.delegate.fold(initial, operation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.delegate.getKey();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: i0 */
    public CancellationException mo148633i0() {
        return this.delegate.mo148633i0();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isActive() {
        return this.delegate.isActive();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isCancelled() {
        return this.delegate.isCancelled();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.minusKey(key);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: n */
    public boolean mo148634n() {
        return this.delegate.mo148634n();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext context) {
        Intrinsics.m151744j(context, "context");
        return this.delegate.plus(context);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public DisposableHandle mo148635r(Function1 handler) {
        Intrinsics.m151744j(handler, "handler");
        return this.delegate.mo148635r(handler);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r0 */
    public Object mo148636r0(Continuation continuation) {
        return this.delegate.mo148636r0(continuation);
    }

    @Override // kotlinx.coroutines.Job
    public boolean start() {
        return this.delegate.start();
    }

    public String toString() {
        return "ChannelJob[" + this.delegate + ']';
    }
}
