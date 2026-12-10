package androidx.p504lifecycle;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m151441f = "RepeatOnLifecycle.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f38280l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f38281m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Lifecycle f38282n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Lifecycle.State f38283o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f38284p;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m151441f = "RepeatOnLifecycle.kt", m151442l = {166}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C23721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f38285l;

        /* JADX INFO: renamed from: m */
        Object f38286m;

        /* JADX INFO: renamed from: n */
        Object f38287n;

        /* JADX INFO: renamed from: o */
        Object f38288o;

        /* JADX INFO: renamed from: p */
        Object f38289p;

        /* JADX INFO: renamed from: q */
        Object f38290q;

        /* JADX INFO: renamed from: r */
        int f38291r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ Lifecycle f38292s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ Lifecycle.State f38293t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ CoroutineScope f38294u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ Function2 f38295v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23721(Lifecycle lifecycle, Lifecycle.State state, CoroutineScope coroutineScope, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.f38292s = lifecycle;
            this.f38293t = state;
            this.f38294u = coroutineScope;
            this.f38295v = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23721(this.f38292s, this.f38293t, this.f38294u, this.f38295v, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23721) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Job job;
            LifecycleEventObserver lifecycleEventObserver;
            Job job2;
            LifecycleEventObserver lifecycleEventObserver2;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f38291r;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.f38286m;
                objectRef = (Ref.ObjectRef) this.f38285l;
                try {
                    ResultKt.m150695b(obj);
                    job2 = (Job) objectRef.f175969b;
                    if (job2 != null) {
                        Job.DefaultImpls.m158513a(job2, null, 1, null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) objectRef2.f175969b;
                    if (lifecycleEventObserver2 != null) {
                        this.f38292s.mo31330d(lifecycleEventObserver2);
                    }
                    return Unit.f175455a;
                } catch (Throwable th) {
                    th = th;
                    job = (Job) objectRef.f175969b;
                    if (job != null) {
                        Job.DefaultImpls.m158513a(job, null, 1, null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) objectRef2.f175969b;
                    if (lifecycleEventObserver != null) {
                        this.f38292s.mo31330d(lifecycleEventObserver);
                    }
                    throw th;
                }
            }
            ResultKt.m150695b(obj);
            if (this.f38292s.getState() == Lifecycle.State.DESTROYED) {
                return Unit.f175455a;
            }
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            try {
                Lifecycle.State state = this.f38293t;
                Lifecycle lifecycle = this.f38292s;
                final CoroutineScope coroutineScope = this.f38294u;
                final Function2 function2 = this.f38295v;
                this.f38285l = objectRef3;
                this.f38286m = objectRef4;
                this.f38287n = state;
                this.f38288o = lifecycle;
                this.f38289p = coroutineScope;
                this.f38290q = function2;
                this.f38291r = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                cancellableContinuationImpl.m158328C();
                Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                final Lifecycle.Event eventM31337c = companion.m31337c(state);
                final Lifecycle.Event eventM31335a = companion.m31335a(state);
                final Mutex mutexM159734b = MutexKt.m159734b(false, 1, null);
                LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 */
                    /* JADX INFO: loaded from: classes8.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m151441f = "RepeatOnLifecycle.kt", m151442l = {171, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "invokeSuspend")
                    @SourceDebugExtension
                    static final class C23731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        Object f38303l;

                        /* JADX INFO: renamed from: m */
                        Object f38304m;

                        /* JADX INFO: renamed from: n */
                        int f38305n;

                        /* JADX INFO: renamed from: o */
                        final /* synthetic */ Mutex f38306o;

                        /* JADX INFO: renamed from: p */
                        final /* synthetic */ Function2 f38307p;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C23731(Mutex mutex, Function2 function2, Continuation continuation) {
                            super(2, continuation);
                            this.f38306o = mutex;
                            this.f38307p = function2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C23731(this.f38306o, this.f38307p, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C23731) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) throws Throwable {
                            Mutex mutex;
                            Function2 function2;
                            Mutex mutex2;
                            Throwable th;
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f38305n;
                            try {
                                if (i3 == 0) {
                                    ResultKt.m150695b(obj);
                                    mutex = this.f38306o;
                                    function2 = this.f38307p;
                                    this.f38303l = mutex;
                                    this.f38304m = function2;
                                    this.f38305n = 1;
                                    if (mutex.mo159705d(null, this) == objF) {
                                        return objF;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        if (i3 != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        mutex2 = (Mutex) this.f38303l;
                                        try {
                                            ResultKt.m150695b(obj);
                                            Unit unit = Unit.f175455a;
                                            mutex2.mo159706e(null);
                                            return Unit.f175455a;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            mutex2.mo159706e(null);
                                            throw th;
                                        }
                                    }
                                    function2 = (Function2) this.f38304m;
                                    Mutex mutex3 = (Mutex) this.f38303l;
                                    ResultKt.m150695b(obj);
                                    mutex = mutex3;
                                }
                                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(function2, null);
                                this.f38303l = mutex;
                                this.f38304m = null;
                                this.f38305n = 2;
                                if (CoroutineScopeKt.m158413g(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == objF) {
                                    return objF;
                                }
                                mutex2 = mutex;
                                Unit unit2 = Unit.f175455a;
                                mutex2.mo159706e(null);
                                return Unit.f175455a;
                            } catch (Throwable th3) {
                                mutex2 = mutex;
                                th = th3;
                                mutex2.mo159706e(null);
                                throw th;
                            }
                        }
                    }

                    @Override // androidx.p504lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        Intrinsics.m151744j(lifecycleOwner, "<anonymous parameter 0>");
                        Intrinsics.m151744j(event, "event");
                        if (event == eventM31337c) {
                            objectRef3.f175969b = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C23731(mutexM159734b, function2, null), 3, null);
                            return;
                        }
                        if (event == eventM31335a) {
                            Job job3 = (Job) objectRef3.f175969b;
                            if (job3 != null) {
                                Job.DefaultImpls.m158513a(job3, null, 1, null);
                            }
                            objectRef3.f175969b = null;
                        }
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                            Result.Companion companion2 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m150685b(Unit.f175455a));
                        }
                    }
                };
                objectRef4.f175969b = lifecycleEventObserver3;
                Intrinsics.m151742h(lifecycleEventObserver3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                lifecycle.mo31327a(lifecycleEventObserver3);
                Object objM158345v = cancellableContinuationImpl.m158345v();
                if (objM158345v == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(this);
                }
                if (objM158345v == objF) {
                    return objF;
                }
                objectRef = objectRef3;
                objectRef2 = objectRef4;
                job2 = (Job) objectRef.f175969b;
                if (job2 != null) {
                    Job.DefaultImpls.m158513a(job2, null, 1, null);
                }
                lifecycleEventObserver2 = (LifecycleEventObserver) objectRef2.f175969b;
                if (lifecycleEventObserver2 != null) {
                    this.f38292s.mo31330d(lifecycleEventObserver2);
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                objectRef = objectRef3;
                objectRef2 = objectRef4;
                job = (Job) objectRef.f175969b;
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                lifecycleEventObserver = (LifecycleEventObserver) objectRef2.f175969b;
                if (lifecycleEventObserver != null) {
                    this.f38292s.mo31330d(lifecycleEventObserver);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f38282n = lifecycle;
        this.f38283o = state;
        this.f38284p = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.f38282n, this.f38283o, this.f38284p, continuation);
        repeatOnLifecycleKt$repeatOnLifecycle$3.f38281m = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f38280l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f38281m;
            MainCoroutineDispatcher mainCoroutineDispatcherMo158676G0 = Dispatchers.m158455c().mo158676G0();
            C23721 c23721 = new C23721(this.f38282n, this.f38283o, coroutineScope, this.f38284p, null);
            this.f38280l = 1;
            if (BuildersKt.m158288g(mainCoroutineDispatcherMo158676G0, c23721, this) == objF) {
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
