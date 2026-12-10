package kotlinx.coroutines.tasks;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectClause1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rH\u0096A¢\u0006\u0004\b\u0015\u0010\u0003J5\u0010\u001c\u001a\u00020\u001b2#\u0010\u001a\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0016H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJE\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2#\u0010\u001a\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0016H\u0097\u0001¢\u0006\u0004\b \u0010!J\u0018\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0096\u0003¢\u0006\u0004\b$\u0010%J>\u0010,\u001a\u00028\u0001\"\n\b\u0001\u0010'*\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00028\u00012\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00028\u00010)H\u0096\u0001¢\u0006\u0004\b,\u0010-J*\u00101\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010.*\u00020*2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010/H\u0096\u0003¢\u0006\u0004\b1\u00102J\u001c\u00103\u001a\u00020\"2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/H\u0096\u0001¢\u0006\u0004\b3\u00104R\u0011\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0016X\u0096\u0005R\u000b\u00108\u001a\u00020\t8\u0016X\u0096\u0005R\u000b\u00109\u001a\u00020\t8\u0016X\u0096\u0005R\u000b\u0010:\u001a\u00020\t8\u0016X\u0096\u0005R\u000f\u00100\u001a\u0006\u0012\u0002\b\u00030/8\u0016X\u0096\u0005R\u0011\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;8\u0016X\u0096\u0005R\u000b\u0010>\u001a\u00020=8\u0016X\u0096\u0005R\r\u0010?\u001a\u0004\u0018\u0001068\u0016X\u0097\u0005¨\u0006@"}, m150671d2 = {"kotlinx/coroutines/tasks/TasksKt$asDeferredImpl$3", "Lkotlinx/coroutines/Deferred;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "i0", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "", "c", "(Ljava/util/concurrent/CancellationException;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "Y", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "r0", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "handler", "Lkotlinx/coroutines/DisposableHandle;", "r", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "onCancelling", "invokeImmediately", "b0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlin/coroutines/CoroutineContext;", "context", "plus", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "", "R", "initial", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "E", "Lkotlin/coroutines/CoroutineContext$Key;", C14170v8.h.f104159W, "get", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusKey", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;", "Lkotlin/sequences/Sequence;", "Lkotlinx/coroutines/Job;", "children", "isActive", "isCancelled", "isCompleted", "Lkotlinx/coroutines/selects/SelectClause1;", "onAwait", "Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "parent", "kotlinx-coroutines-play-services"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TasksKt$asDeferredImpl$3 implements Deferred<Object> {

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ CompletableDeferred f182484b;

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: W */
    public SelectClause0 mo148627W() {
        return this.f182484b.mo148627W();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: Y */
    public ChildHandle mo148628Y(ChildJob child) {
        return this.f182484b.mo148628Y(child);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: a */
    public Sequence mo148629a() {
        return this.f182484b.mo148629a();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: b0 */
    public DisposableHandle mo148630b0(boolean onCancelling, boolean invokeImmediately, Function1 handler) {
        return this.f182484b.mo148630b0(onCancelling, invokeImmediately, handler);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: c */
    public void mo148631c(CancellationException cause) {
        this.f182484b.mo148631c(cause);
    }

    @Override // kotlinx.coroutines.Deferred
    /* JADX INFO: renamed from: d */
    public Object mo158357d(Continuation continuation) {
        return this.f182484b.mo158357d(continuation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object initial, Function2 operation) {
        return this.f182484b.fold(initial, operation);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.f182484b.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.f182484b.getKey();
    }

    @Override // kotlinx.coroutines.Deferred
    /* JADX INFO: renamed from: i */
    public Object mo158358i() {
        return this.f182484b.mo158358i();
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: i0 */
    public CancellationException mo148633i0() {
        return this.f182484b.mo148633i0();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isActive() {
        return this.f182484b.isActive();
    }

    @Override // kotlinx.coroutines.Job
    public boolean isCancelled() {
        return this.f182484b.isCancelled();
    }

    @Override // kotlinx.coroutines.Deferred
    /* JADX INFO: renamed from: l0 */
    public SelectClause1 mo158359l0() {
        return this.f182484b.mo158359l0();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.f182484b.minusKey(key);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: n */
    public boolean mo148634n() {
        return this.f182484b.mo148634n();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext context) {
        return this.f182484b.plus(context);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r */
    public DisposableHandle mo148635r(Function1 handler) {
        return this.f182484b.mo148635r(handler);
    }

    @Override // kotlinx.coroutines.Job
    /* JADX INFO: renamed from: r0 */
    public Object mo148636r0(Continuation continuation) {
        return this.f182484b.mo148636r0(continuation);
    }

    @Override // kotlinx.coroutines.Job
    public boolean start() {
        return this.f182484b.start();
    }
}
