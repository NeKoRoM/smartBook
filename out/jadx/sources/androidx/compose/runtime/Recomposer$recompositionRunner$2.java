package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.ReaderKind;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", m151441f = "Recomposer.kt", m151442l = {IronSourceError.ERROR_DO_RV_CALL_LOAD_BEFORE_SHOW}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f24940l;

    /* JADX INFO: renamed from: m */
    int f24941m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f24942n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Recomposer f24943o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function3 f24944p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MonotonicFrameClock f24945q;

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", m151441f = "Recomposer.kt", m151442l = {1055}, m151443m = "invokeSuspend")
    static final class C13863 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f24946l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f24947m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Function3 f24948n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ MonotonicFrameClock f24949o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13863(Function3 function3, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
            super(2, continuation);
            this.f24948n = function3;
            this.f24949o = monotonicFrameClock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13863 c13863 = new C13863(this.f24948n, this.f24949o, continuation);
            c13863.f24947m = obj;
            return c13863;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13863) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f24946l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f24947m;
                Function3 function3 = this.f24948n;
                MonotonicFrameClock monotonicFrameClock = this.f24949o;
                this.f24946l = 1;
                if (function3.invoke(coroutineScope, monotonicFrameClock, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Recomposer$recompositionRunner$2(Recomposer recomposer, Function3 function3, MonotonicFrameClock monotonicFrameClock, Continuation continuation) {
        super(2, continuation);
        this.f24943o = recomposer;
        this.f24944p = function3;
        this.f24945q = monotonicFrameClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.f24943o, this.f24944p, this.f24945q, continuation);
        recomposer$recompositionRunner$2.f24942n = obj;
        return recomposer$recompositionRunner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Recomposer$recompositionRunner$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f A[Catch: all -> 0x00a3, TryCatch #2 {all -> 0x00a3, blocks: (B:28:0x0099, B:30:0x009f, B:33:0x00a5), top: B:58:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce A[Catch: all -> 0x00d2, TryCatch #1 {all -> 0x00d2, blocks: (B:44:0x00c8, B:46:0x00ce, B:49:0x00d4), top: B:56:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job jobM158535n;
        ObserverHandle observerHandle;
        Throwable th;
        List listM15486t0;
        Object obj2;
        Recomposer recomposer;
        Object obj3;
        Recomposer recomposer2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f24941m;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            observerHandle = (ObserverHandle) this.f24940l;
            jobM158535n = (Job) this.f24942n;
            try {
                ResultKt.m150695b(obj);
                observerHandle.dispose();
                obj3 = this.f24943o.stateLock;
                recomposer2 = this.f24943o;
                synchronized (obj3) {
                    try {
                        if (recomposer2.runnerJob == jobM158535n) {
                            recomposer2.runnerJob = null;
                        }
                        recomposer2.m15479k0();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Recomposer.INSTANCE.m15507d(this.f24943o.recomposerInfo);
                return Unit.f175455a;
            } catch (Throwable th3) {
                th = th3;
                observerHandle.dispose();
                obj2 = this.f24943o.stateLock;
                recomposer = this.f24943o;
                synchronized (obj2) {
                    try {
                        if (recomposer.runnerJob == jobM158535n) {
                            recomposer.runnerJob = null;
                        }
                        recomposer.m15479k0();
                        Recomposer.INSTANCE.m15507d(this.f24943o.recomposerInfo);
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        ResultKt.m150695b(obj);
        jobM158535n = JobKt.m158535n(((CoroutineScope) this.f24942n).getCoroutineContext());
        this.f24943o.m15449H0(jobM158535n);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        final Recomposer recomposer3 = this.f24943o;
        ObserverHandle observerHandleM16673j = companion.m16673j(new Function2<Set<? extends Object>, Snapshot, Unit>() { // from class: androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x0084 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:29:0x0086 A[Catch: all -> 0x0074, LOOP:0: B:11:0x0038->B:29:0x0086, LOOP_END, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x000e, B:6:0x0020, B:8:0x0028, B:11:0x0038, B:13:0x0048, B:15:0x0054, B:17:0x005d, B:19:0x0066, B:24:0x0076, B:25:0x0079, B:29:0x0086, B:39:0x00ae, B:30:0x0088, B:31:0x008e, B:33:0x0094, B:35:0x009c, B:38:0x00aa), top: B:48:0x000e }] */
            /* JADX WARN: Code duplicated, block: B:51:0x00ae A[EDGE_INSN: B:51:0x00ae->B:39:0x00ae BREAK  A[LOOP:0: B:11:0x0038->B:29:0x0086], SYNTHETIC] */
            /* JADX INFO: renamed from: b */
            public final void m15513b(Set set, Snapshot snapshot) {
                CancellableContinuation cancellableContinuationM15479k0;
                Object obj4 = recomposer3.stateLock;
                Recomposer recomposer4 = recomposer3;
                synchronized (obj4) {
                    try {
                        if (((Recomposer.State) recomposer4._state.getValue()).compareTo(Recomposer.State.Idle) >= 0) {
                            MutableScatterSet mutableScatterSet = recomposer4.snapshotInvalidations;
                            if (set instanceof ScatterSetWrapper) {
                                ScatterSet set2 = ((ScatterSetWrapper) set).getSet();
                                Object[] objArr = set2.elements;
                                long[] jArr = set2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j3 = jArr[i4];
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i4 != length) {
                                                break;
                                                break;
                                            }
                                            i4++;
                                        } else {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((255 & j3) < 128) {
                                                    Object obj5 = objArr[(i4 << 3) + i6];
                                                    if (!(obj5 instanceof StateObjectImpl) || ((StateObjectImpl) obj5).m16870y(ReaderKind.m16641a(1))) {
                                                        mutableScatterSet.m2535i(obj5);
                                                    }
                                                }
                                                j3 >>= 8;
                                            }
                                            if (i5 != 8) {
                                                break;
                                            } else if (i4 != length) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj6 : set) {
                                    if (!(obj6 instanceof StateObjectImpl) || ((StateObjectImpl) obj6).m16870y(ReaderKind.m16641a(1))) {
                                        mutableScatterSet.m2535i(obj6);
                                    }
                                }
                            }
                            cancellableContinuationM15479k0 = recomposer4.m15479k0();
                        } else {
                            cancellableContinuationM15479k0 = null;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (cancellableContinuationM15479k0 != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuationM15479k0.resumeWith(Result.m150685b(Unit.f175455a));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                m15513b((Set) obj4, (Snapshot) obj5);
                return Unit.f175455a;
            }
        });
        Recomposer.INSTANCE.m15506c(this.f24943o.recomposerInfo);
        try {
            Object obj4 = this.f24943o.stateLock;
            Recomposer recomposer4 = this.f24943o;
            synchronized (obj4) {
                listM15486t0 = recomposer4.m15486t0();
            }
            int size = listM15486t0.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((ControlledComposition) listM15486t0.get(i4)).mo15123A();
            }
            C13863 c13863 = new C13863(this.f24944p, this.f24945q, null);
            this.f24942n = jobM158535n;
            this.f24940l = observerHandleM16673j;
            this.f24941m = 1;
            if (CoroutineScopeKt.m158413g(c13863, this) == objF) {
                return objF;
            }
            observerHandle = observerHandleM16673j;
            observerHandle.dispose();
            obj3 = this.f24943o.stateLock;
            recomposer2 = this.f24943o;
            synchronized (obj3) {
                if (recomposer2.runnerJob == jobM158535n) {
                    recomposer2.runnerJob = null;
                }
                recomposer2.m15479k0();
                Recomposer.INSTANCE.m15507d(this.f24943o.recomposerInfo);
                return Unit.f175455a;
            }
        } catch (Throwable th5) {
            observerHandle = observerHandleM16673j;
            th = th5;
            observerHandle.dispose();
            obj2 = this.f24943o.stateLock;
            recomposer = this.f24943o;
            synchronized (obj2) {
                if (recomposer.runnerJob == jobM158535n) {
                    recomposer.runnerJob = null;
                }
                recomposer.m15479k0();
            }
            Recomposer.INSTANCE.m15507d(this.f24943o.recomposerInfo);
            throw th;
        }
    }
}
