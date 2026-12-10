package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m151441f = "Share.kt", m151442l = {210, 214, 215, 221}, m151443m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181712l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SharingStarted f181713m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f181714n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableSharedFlow f181715o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f181716p;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m151441f = "Share.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C251731 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: l */
        int f181717l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ int f181718m;

        C251731(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C251731 c251731 = new C251731(continuation);
            c251731.f181718m = ((Number) obj).intValue();
            return c251731;
        }

        public final Object invoke(int i3, Continuation continuation) {
            return ((C251731) create(Integer.valueOf(i3), continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (Continuation) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f181717l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return Boxing.m151433a(this.f181718m > 0);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlinx/coroutines/flow/SharingCommand;", "Lkotlin/ParameterName;", "name", "value"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m151441f = "Share.kt", m151442l = {223}, m151443m = "invokeSuspend")
    static final class C251742 extends SuspendLambda implements Function2<SharingCommand, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f181719l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f181720m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Flow f181721n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ MutableSharedFlow f181722o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Object f181723p;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$WhenMappings */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f181724a;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[SharingCommand.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f181724a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C251742(Flow flow, MutableSharedFlow mutableSharedFlow, Object obj, Continuation continuation) {
            super(2, continuation);
            this.f181721n = flow;
            this.f181722o = mutableSharedFlow;
            this.f181723p = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C251742 c251742 = new C251742(this.f181721n, this.f181722o, this.f181723p, continuation);
            c251742.f181720m = obj;
            return c251742;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SharingCommand sharingCommand, Continuation continuation) {
            return ((C251742) create(sharingCommand, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f181719l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                int i4 = WhenMappings.f181724a[((SharingCommand) this.f181720m).ordinal()];
                if (i4 == 1) {
                    Flow flow = this.f181721n;
                    MutableSharedFlow mutableSharedFlow = this.f181722o;
                    this.f181719l = 1;
                    if (flow.collect(mutableSharedFlow, this) == objF) {
                        return objF;
                    }
                } else if (i4 != 2) {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj2 = this.f181723p;
                    if (obj2 == SharedFlowKt.f182001a) {
                        this.f181722o.mo159239b();
                    } else {
                        Boxing.m151433a(this.f181722o.mo159240c(obj2));
                    }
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
    FlowKt__ShareKt$launchSharing$1(SharingStarted sharingStarted, Flow flow, MutableSharedFlow mutableSharedFlow, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f181713m = sharingStarted;
        this.f181714n = flow;
        this.f181715o = mutableSharedFlow;
        this.f181716p = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowKt__ShareKt$launchSharing$1(this.f181713m, this.f181714n, this.f181715o, this.f181716p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FlowKt__ShareKt$launchSharing$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        MutableSharedFlow mutableSharedFlow;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181712l;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.m150695b(obj);
                    flow = this.f181714n;
                    mutableSharedFlow = this.f181715o;
                    this.f181712l = 3;
                    if (flow.collect(mutableSharedFlow, this) == objF) {
                        return objF;
                    }
                } else if (i3 != 3 && i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.m150695b(obj);
        } else {
            ResultKt.m150695b(obj);
            SharingStarted sharingStarted = this.f181713m;
            SharingStarted.Companion companion = SharingStarted.INSTANCE;
            if (sharingStarted == companion.m159297c()) {
                Flow flow2 = this.f181714n;
                MutableSharedFlow mutableSharedFlow2 = this.f181715o;
                this.f181712l = 1;
                if (flow2.collect(mutableSharedFlow2, this) == objF) {
                    return objF;
                }
            } else if (this.f181713m == companion.m159298d()) {
                StateFlow stateFlowM159241f = this.f181715o.m159241f();
                C251731 c251731 = new C251731(null);
                this.f181712l = 2;
                if (FlowKt.m159070B(stateFlowM159241f, c251731, this) == objF) {
                    return objF;
                }
                flow = this.f181714n;
                mutableSharedFlow = this.f181715o;
                this.f181712l = 3;
                if (flow.collect(mutableSharedFlow, this) == objF) {
                    return objF;
                }
            } else {
                Flow flowM159117r = FlowKt.m159117r(this.f181713m.mo159294a(this.f181715o.m159241f()));
                C251742 c251742 = new C251742(this.f181714n, this.f181715o, this.f181716p, null);
                this.f181712l = 4;
                if (FlowKt.m159110k(flowM159117r, c251742, this) == objF) {
                    return objF;
                }
            }
        }
        return Unit.f175455a;
    }
}
