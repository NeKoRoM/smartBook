package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1864a;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletedWithCancellation;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.ThreadLocalEventLoop;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0010¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001aH\u0010¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00028\u0000H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u00104R\u001e\u00107\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0013\u00105\u0012\u0004\b6\u0010\u0014R\u0014\u00108\u001a\u00020 8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0017\u00105R\u001a\u0010:\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0018R\u001c\u0010=\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0013\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0A8\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020*8\u0016X\u0096\u0005¨\u0006C"}, m150671d2 = {"Lkotlinx/coroutines/internal/DispatchedContinuation;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/DispatchedTask;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "continuation", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)V", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "o", "()Z", "", "h", "()V", "r", "Lkotlinx/coroutines/CancellableContinuationImpl;", "i", "()Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlinx/coroutines/CancellableContinuation;", "", "s", "(Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Throwable;", "cause", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Throwable;)Z", "", "g", "()Ljava/lang/Object;", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "value", "j", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "f", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlin/coroutines/Continuation;", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "countOrElement", CampaignEx.JSON_KEY_AD_K, "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "c", "()Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T> {

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182226j = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Continuation continuation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object countOrElement;

    public DispatchedContinuation(CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(-1);
        this.dispatcher = coroutineDispatcher;
        this.continuation = continuation;
        this._state = DispatchedContinuationKt.f182231a;
        this.countOrElement = ThreadContextKt.m159534g(getContext());
    }

    /* JADX INFO: renamed from: k */
    private final CancellableContinuationImpl m159396k() {
        Object obj = f182226j.get(this);
        if (obj instanceof CancellableContinuationImpl) {
            return (CancellableContinuationImpl) obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: a */
    public void mo158335a(Object takenState, Throwable cause) {
        if (takenState instanceof CompletedWithCancellation) {
            ((CompletedWithCancellation) takenState).onCancellation.invoke(cause);
        }
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: c */
    public Continuation getDelegate() {
        return this;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* JADX INFO: renamed from: g */
    public Object mo158340g() {
        Object obj = this._state;
        this._state = DispatchedContinuationKt.f182231a;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.continuation;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.continuation.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m159398h() {
        while (f182226j.get(this) == DispatchedContinuationKt.f182232b) {
        }
    }

    /* JADX INFO: renamed from: i */
    public final CancellableContinuationImpl m159399i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182226j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f182226j.set(this, DispatchedContinuationKt.f182232b);
                return null;
            }
            if (obj instanceof CancellableContinuationImpl) {
                if (AbstractC1864a.m23946a(f182226j, this, obj, DispatchedContinuationKt.f182232b)) {
                    return (CancellableContinuationImpl) obj;
                }
            } else if (obj != DispatchedContinuationKt.f182232b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m159400j(CoroutineContext context, Object value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.mo158392h0(context, this);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m159401o() {
        return f182226j.get(this) != null;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m159402q(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182226j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = DispatchedContinuationKt.f182232b;
            if (Intrinsics.m151739e(obj, symbol)) {
                if (AbstractC1864a.m23946a(f182226j, this, symbol, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (AbstractC1864a.m23946a(f182226j, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m159403r() {
        m159398h();
        CancellableContinuationImpl cancellableContinuationImplM159396k = m159396k();
        if (cancellableContinuationImplM159396k != null) {
            cancellableContinuationImplM159396k.m158343q();
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        CoroutineContext context = this.continuation.getContext();
        Object objM158375d = CompletionStateKt.m158375d(result, null, 1, null);
        if (this.dispatcher.mo31394s0(context)) {
            this._state = objM158375d;
            this.resumeMode = 0;
            this.dispatcher.mo21117Q(context, this);
            return;
        }
        EventLoop eventLoopM158652b = ThreadLocalEventLoop.f180811a.m158652b();
        if (eventLoopM158652b.m158465U0()) {
            this._state = objM158375d;
            this.resumeMode = 0;
            eventLoopM158652b.m158462H0(this);
            return;
        }
        eventLoopM158652b.m158464L0(true);
        try {
            CoroutineContext context2 = getContext();
            Object objM159536i = ThreadContextKt.m159536i(context2, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                Unit unit = Unit.f175455a;
                ThreadContextKt.m159533f(context2, objM159536i);
                while (eventLoopM158652b.m158468X0()) {
                }
            } catch (Throwable th) {
                ThreadContextKt.m159533f(context2, objM159536i);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m158447f(th2, null);
            } finally {
                eventLoopM158652b.m158461D0(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final Throwable m159404s(CancellableContinuation continuation) {
        Symbol symbol;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182226j;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            symbol = DispatchedContinuationKt.f182232b;
            if (obj != symbol) {
                if (obj instanceof Throwable) {
                    if (AbstractC1864a.m23946a(f182226j, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!AbstractC1864a.m23946a(f182226j, this, symbol, continuation));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + DebugStringsKt.m158422c(this.continuation) + ']';
    }
}
