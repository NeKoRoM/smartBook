package io.ktor.utils.p391io.jvm.javaio;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.EventLoopKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\"\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\bH¤@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010&8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0011R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R$\u0010\u0015\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00148\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001d\u00104\u001a\u0004\b5\u00106R$\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00148\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b7\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m150671d2 = {"Lio/ktor/utils/io/jvm/javaio/BlockingAdapter;", "", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "Ljava/lang/Thread;", "thread", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Thread;)V", "Lkotlin/coroutines/Continuation;", "ucont", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "m", "()V", "", "buffer", "", "offset", "length", "o", "([BII)I", "jobToken", C13832nb.f102296q, "(Ljava/lang/Object;)I", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "f", "(I)V", "a", "Lkotlinx/coroutines/Job;", "i", "()Lkotlinx/coroutines/Job;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/Continuation;", TtmlNode.END, "Lkotlinx/atomicfu/AtomicRef;", "c", "Lkotlinx/atomicfu/AtomicRef;", "getState$annotations", "state", "Lkotlinx/atomicfu/AtomicInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/atomicfu/AtomicInt;", "result", "Lkotlinx/coroutines/DisposableHandle;", "e", "Lkotlinx/coroutines/DisposableHandle;", "disposable", "<set-?>", "I", "h", "()I", "g", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
abstract class BlockingAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Job parent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Continuation end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef state;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicInt result;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DisposableHandle disposable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int length;

    public BlockingAdapter(Job job) {
        this.parent = job;
        Continuation<Unit> continuation = new Continuation<Unit>() { // from class: io.ktor.utils.io.jvm.javaio.BlockingAdapter$end$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final CoroutineContext context;

            {
                this.context = this.f170257c.getParent() != null ? UnsafeBlockingTrampoline.f170304c.plus(this.f170257c.getParent()) : UnsafeBlockingTrampoline.f170304c;
            }

            @Override // kotlin.coroutines.Continuation
            public CoroutineContext getContext() {
                return this.context;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object result) {
                Object value;
                boolean z2;
                Throwable thM150688e;
                Job parent;
                Object objM150688e = Result.m150688e(result);
                if (objM150688e == null) {
                    objM150688e = Unit.f175455a;
                }
                AtomicRef atomicRef = this.f170257c.state;
                do {
                    value = atomicRef.getValue();
                    z2 = value instanceof Thread;
                    if (!(z2 ? true : value instanceof Continuation ? true : Intrinsics.m151739e(value, this))) {
                        return;
                    }
                } while (!atomicRef.m158237a(value, objM150688e));
                if (z2) {
                    PollersKt.m149159a().mo149154b(value);
                } else if ((value instanceof Continuation) && (thM150688e = Result.m150688e(result)) != null) {
                    ((Continuation) value).resumeWith(Result.m150685b(ResultKt.m150694a(thM150688e)));
                }
                if (Result.m150690g(result) && !(Result.m150688e(result) instanceof CancellationException) && (parent = this.f170257c.getParent()) != null) {
                    Job.DefaultImpls.m158513a(parent, null, 1, null);
                }
                DisposableHandle disposableHandle = this.f170257c.disposable;
                if (disposableHandle != null) {
                    disposableHandle.dispose();
                }
            }
        };
        this.end = continuation;
        AtomicRef atomicRefM158223g = AtomicFU.m158223g(this);
        this.state = atomicRefM158223g;
        this.result = AtomicFU.m158219c(0);
        this.disposable = job != null ? job.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.utils.io.jvm.javaio.BlockingAdapter$disposable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    Continuation continuation2 = this.f170255g.end;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m150685b(ResultKt.m150694a(th)));
                }
            }
        }) : null;
        ((Function1) TypeIntrinsics.m151802f(new BlockingAdapter$block$1(this, null), 1)).invoke(continuation);
        if (atomicRefM158223g.getValue() == this) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m149135k(Thread thread) {
        if (this.state.getValue() != thread) {
            return;
        }
        if (!PollersKt.m149160b()) {
            BlockingKt.m149148d().mo165250n("Blocking network thread detected. \nIt can possible lead to a performance decline or even a deadlock.\nPlease make sure you're using blocking IO primitives like InputStream and OutputStream only in \nthe context of Dispatchers.IO:\n```\nwithContext(Dispatchers.IO) {\n    myInputStream.read()\n}\n```");
        }
        while (true) {
            long jM158494b = EventLoopKt.m158494b();
            if (this.state.getValue() != thread) {
                return;
            }
            if (jM158494b > 0) {
                PollersKt.m149159a().mo149153a(jM158494b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Object m149136l(Continuation ucont) {
        Object obj;
        Continuation continuationC;
        AtomicRef atomicRef = this.state;
        Object obj2 = null;
        while (true) {
            Object value = atomicRef.getValue();
            if (value instanceof Thread) {
                continuationC = IntrinsicsKt.m151429c(ucont);
                obj = value;
            } else {
                if (!Intrinsics.m151739e(value, this)) {
                    throw new IllegalStateException("Already suspended or in finished state");
                }
                obj = obj2;
                continuationC = IntrinsicsKt.m151429c(ucont);
            }
            if (atomicRef.m158237a(value, continuationC)) {
                if (obj != null) {
                    PollersKt.m149159a().mo149154b(obj);
                }
                return IntrinsicsKt.m151432f();
            }
            obj2 = obj;
        }
    }

    /* JADX INFO: renamed from: f */
    protected final void m149137f(int rc) {
        this.result.m158232h(rc);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    protected final int getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    protected final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Job getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: j */
    protected abstract Object mo149141j(Continuation continuation);

    /* JADX INFO: renamed from: m */
    public final void m149142m() {
        DisposableHandle disposableHandle = this.disposable;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        Continuation continuation = this.end;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m150685b(ResultKt.m150694a(new CancellationException("Stream closed"))));
    }

    /* JADX INFO: renamed from: n */
    public final int m149143n(Object jobToken) throws Throwable {
        Object value;
        Object noWhenBranchMatchedException;
        Intrinsics.m151744j(jobToken, "jobToken");
        Thread thread = Thread.currentThread();
        AtomicRef atomicRef = this.state;
        Continuation continuation = null;
        do {
            value = atomicRef.getValue();
            if (value instanceof Continuation) {
                Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any>");
                continuation = (Continuation) value;
                noWhenBranchMatchedException = thread;
            } else {
                if (value instanceof Unit) {
                    return this.result.getValue();
                }
                if (value instanceof Throwable) {
                    throw ((Throwable) value);
                }
                if (value instanceof Thread) {
                    throw new IllegalStateException("There is already thread owning adapter");
                }
                if (Intrinsics.m151739e(value, this)) {
                    throw new IllegalStateException("Not yet started");
                }
                noWhenBranchMatchedException = new NoWhenBranchMatchedException();
            }
            Intrinsics.m151743i(noWhenBranchMatchedException, "when (value) {\n         …Exception()\n            }");
        } while (!atomicRef.m158237a(value, noWhenBranchMatchedException));
        Intrinsics.m151741g(continuation);
        continuation.resumeWith(Result.m150685b(jobToken));
        Intrinsics.m151743i(thread, "thread");
        m149135k(thread);
        Object value2 = this.state.getValue();
        if (value2 instanceof Throwable) {
            throw ((Throwable) value2);
        }
        return this.result.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final int m149144o(byte[] buffer, int offset, int length) {
        Intrinsics.m151744j(buffer, "buffer");
        this.offset = offset;
        this.length = length;
        return m149143n(buffer);
    }
}
