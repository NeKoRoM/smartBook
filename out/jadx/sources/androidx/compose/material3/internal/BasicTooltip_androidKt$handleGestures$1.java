package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.material3.TooltipState;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.PointerType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1", m151441f = "BasicTooltip.android.kt", m151442l = {162}, m151443m = "invokeSuspend")
final class BasicTooltip_androidKt$handleGestures$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f22311l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f22312m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TooltipState f22313n;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {163}, m151443m = "invokeSuspend")
    static final class C13361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f22314l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f22315m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f22316n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ TooltipState f22317o;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {171, 177, 197}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f22318l;

            /* JADX INFO: renamed from: m */
            Object f22319m;

            /* JADX INFO: renamed from: n */
            long f22320n;

            /* JADX INFO: renamed from: o */
            int f22321o;

            /* JADX INFO: renamed from: p */
            private /* synthetic */ Object f22322p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ CoroutineScope f22323q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ TooltipState f22324r;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {178}, m151443m = "invokeSuspend")
            static final class C282271 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {

                /* JADX INFO: renamed from: l */
                int f22325l;

                /* JADX INFO: renamed from: m */
                private /* synthetic */ Object f22326m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ PointerEventPass f22327n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C282271(PointerEventPass pointerEventPass, Continuation continuation) {
                    super(2, continuation);
                    this.f22327n = pointerEventPass;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C282271 c282271 = new C282271(this.f22327n, continuation);
                    c282271.f22326m = obj;
                    return c282271;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                    return ((C282271) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f22325l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.f22326m;
                        PointerEventPass pointerEventPass = this.f22327n;
                        this.f22325l = 1;
                        obj = TapGestureDetectorKt.m4807k(awaitPointerEventScope, pointerEventPass, this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return obj;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes11.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2", m151441f = "BasicTooltip.android.kt", m151442l = {185, 187, 187}, m151443m = "invokeSuspend")
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                Object f22328l;

                /* JADX INFO: renamed from: m */
                int f22329m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ MutableStateFlow f22330n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ TooltipState f22331o;

                /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: loaded from: classes8.dex */
                @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "isLongPressed", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1$1$1$2$1", m151441f = "BasicTooltip.android.kt", m151442l = {}, m151443m = "invokeSuspend")
                static final class C282281 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f22332l;

                    /* JADX INFO: renamed from: m */
                    /* synthetic */ boolean f22333m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ TooltipState f22334n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C282281(TooltipState tooltipState, Continuation continuation) {
                        super(2, continuation);
                        this.f22334n = tooltipState;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C282281 c282281 = new C282281(this.f22334n, continuation);
                        c282281.f22333m = ((Boolean) obj).booleanValue();
                        return c282281;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Boolean) obj).booleanValue(), (Continuation) obj2);
                    }

                    public final Object invoke(boolean z2, Continuation continuation) {
                        return ((C282281) create(Boolean.valueOf(z2), continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.m151432f();
                        if (this.f22332l != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                        if (!this.f22333m) {
                            this.f22334n.dismiss();
                        }
                        return Unit.f175455a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(MutableStateFlow mutableStateFlow, TooltipState tooltipState, Continuation continuation) {
                    super(2, continuation);
                    this.f22330n = mutableStateFlow;
                    this.f22331o = tooltipState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.f22330n, this.f22331o, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0 */
                /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.material3.TooltipState] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f22329m;
                    int i4 = 3;
                    try {
                        if (i3 != 0) {
                            if (i3 == 1) {
                                ResultKt.m150695b(obj);
                            } else {
                                if (i3 != 2) {
                                    if (i3 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    Throwable th = (Throwable) this.f22328l;
                                    ResultKt.m150695b(obj);
                                    throw th;
                                }
                                ResultKt.m150695b(obj);
                            }
                            return Unit.f175455a;
                        }
                        ResultKt.m150695b(obj);
                        this.f22330n.mo159240c(Boxing.m151433a(true));
                        TooltipState tooltipState = this.f22331o;
                        MutatePriority mutatePriority = MutatePriority.PreventUserInput;
                        this.f22329m = 1;
                        if (tooltipState.mo11942c(mutatePriority, this) == objF) {
                            return objF;
                        }
                        MutableStateFlow mutableStateFlow = this.f22330n;
                        i4 = this.f22331o;
                        C282281 c282281 = new C282281(i4, null);
                        this.f22329m = 2;
                        if (FlowKt.m159110k(mutableStateFlow, c282281, this) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    } catch (Throwable th2) {
                        MutableStateFlow mutableStateFlow2 = this.f22330n;
                        C282281 c282282 = new C282281(this.f22331o, null);
                        this.f22328l = th2;
                        this.f22329m = i4;
                        if (FlowKt.m159110k(mutableStateFlow2, c282282, this) == objF) {
                            return objF;
                        }
                        throw th2;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CoroutineScope coroutineScope, TooltipState tooltipState, Continuation continuation) {
                super(2, continuation);
                this.f22323q = coroutineScope;
                this.f22324r = tooltipState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f22323q, this.f22324r, continuation);
                anonymousClass1.f22322p = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00f4 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:42:0x00f9 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001a, B:40:0x00f5, B:42:0x00f9, B:37:0x00d3), top: B:48:0x000d }] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v17, types: [kotlinx.coroutines.flow.MutableSharedFlow] */
            /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.flow.MutableSharedFlow] */
            /* JADX WARN: Type inference failed for: r1v22 */
            /* JADX WARN: Type inference failed for: r1v27 */
            /* JADX WARN: Type inference failed for: r1v28 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                long jMo20250f;
                Object objM4801e;
                AwaitPointerEventScope awaitPointerEventScope;
                MutableStateFlow mutableStateFlow;
                PointerEventPass pointerEventPass;
                MutableStateFlow mutableStateFlow2;
                MutableStateFlow mutableStateFlow3;
                Object objM4807k;
                PointerInputChange pointerInputChange;
                Object objF = IntrinsicsKt.m151432f();
                ?? r2 = this.f22321o;
                try {
                    if (r2 == 0) {
                        ResultKt.m150695b(obj);
                        AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.f22322p;
                        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(Boxing.m151433a(false));
                        jMo20250f = awaitPointerEventScope2.getViewConfiguration().mo20250f();
                        PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
                        this.f22322p = awaitPointerEventScope2;
                        this.f22318l = mutableStateFlowM159308a;
                        this.f22319m = pointerEventPass2;
                        this.f22320n = jMo20250f;
                        this.f22321o = 1;
                        objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope2, false, pointerEventPass2, this, 1, null);
                        if (objM4801e == objF) {
                            return objF;
                        }
                        awaitPointerEventScope = awaitPointerEventScope2;
                        mutableStateFlow = mutableStateFlowM159308a;
                        pointerEventPass = pointerEventPass2;
                    } else {
                        if (r2 != 1) {
                            if (r2 != 2) {
                                if (r2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                MutableStateFlow mutableStateFlow4 = (MutableStateFlow) this.f22322p;
                                ResultKt.m150695b(obj);
                                objM4807k = obj;
                                r2 = mutableStateFlow4;
                                pointerInputChange = (PointerInputChange) objM4807k;
                                if (pointerInputChange != null) {
                                    pointerInputChange.m19396a();
                                }
                                r2.mo159240c(Boxing.m151433a(false));
                                return Unit.f175455a;
                            }
                            PointerEventPass pointerEventPass3 = (PointerEventPass) this.f22319m;
                            mutableStateFlow3 = (MutableStateFlow) this.f22318l;
                            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.f22322p;
                            try {
                                ResultKt.m150695b(obj);
                                mutableStateFlow3.mo159240c(Boxing.m151433a(false));
                            } catch (PointerEventTimeoutCancellationException unused) {
                                awaitPointerEventScope = awaitPointerEventScope3;
                                pointerEventPass = pointerEventPass3;
                                mutableStateFlow2 = mutableStateFlow3;
                                BuildersKt__Builders_commonKt.m158294d(this.f22323q, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(mutableStateFlow2, this.f22324r, null), 1, null);
                                this.f22322p = mutableStateFlow2;
                                this.f22318l = null;
                                this.f22319m = null;
                                this.f22321o = 3;
                                objM4807k = TapGestureDetectorKt.m4807k(awaitPointerEventScope, pointerEventPass, this);
                                r2 = mutableStateFlow2;
                                if (objM4807k == objF) {
                                    return objF;
                                }
                                pointerInputChange = (PointerInputChange) objM4807k;
                                if (pointerInputChange != null) {
                                    pointerInputChange.m19396a();
                                }
                                r2.mo159240c(Boxing.m151433a(false));
                            } catch (Throwable th) {
                                th = th;
                                r2 = mutableStateFlow3;
                                r2.mo159240c(Boxing.m151433a(false));
                                throw th;
                            }
                            return Unit.f175455a;
                        }
                        long j3 = this.f22320n;
                        pointerEventPass = (PointerEventPass) this.f22319m;
                        mutableStateFlow = (MutableStateFlow) this.f22318l;
                        awaitPointerEventScope = (AwaitPointerEventScope) this.f22322p;
                        ResultKt.m150695b(obj);
                        jMo20250f = j3;
                        objM4801e = obj;
                    }
                    int type = ((PointerInputChange) objM4801e).getType();
                    PointerType.Companion companion = PointerType.INSTANCE;
                    if (PointerType.m19475h(type, companion.m19482d()) || PointerType.m19475h(type, companion.m19481c())) {
                        try {
                            C282271 c282271 = new C282271(pointerEventPass, null);
                            this.f22322p = awaitPointerEventScope;
                            this.f22318l = mutableStateFlow;
                            this.f22319m = pointerEventPass;
                            this.f22321o = 2;
                            if (awaitPointerEventScope.mo19266e0(jMo20250f, c282271, this) == objF) {
                                return objF;
                            }
                            mutableStateFlow3 = mutableStateFlow;
                            mutableStateFlow3.mo159240c(Boxing.m151433a(false));
                        } catch (PointerEventTimeoutCancellationException unused2) {
                            mutableStateFlow2 = mutableStateFlow;
                            BuildersKt__Builders_commonKt.m158294d(this.f22323q, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(mutableStateFlow2, this.f22324r, null), 1, null);
                            this.f22322p = mutableStateFlow2;
                            this.f22318l = null;
                            this.f22319m = null;
                            this.f22321o = 3;
                            objM4807k = TapGestureDetectorKt.m4807k(awaitPointerEventScope, pointerEventPass, this);
                            r2 = mutableStateFlow2;
                            if (objM4807k == objF) {
                                return objF;
                            }
                            pointerInputChange = (PointerInputChange) objM4807k;
                            if (pointerInputChange != null) {
                                pointerInputChange.m19396a();
                            }
                            r2.mo159240c(Boxing.m151433a(false));
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = mutableStateFlow;
                            r2.mo159240c(Boxing.m151433a(false));
                            throw th;
                        }
                    }
                    return Unit.f175455a;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13361(PointerInputScope pointerInputScope, TooltipState tooltipState, Continuation continuation) {
            super(2, continuation);
            this.f22316n = pointerInputScope;
            this.f22317o = tooltipState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13361 c13361 = new C13361(this.f22316n, this.f22317o, continuation);
            c13361.f22315m = obj;
            return c13361;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13361) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f22314l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f22315m;
                PointerInputScope pointerInputScope = this.f22316n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.f22317o, null);
                this.f22314l = 1;
                if (ForEachGestureKt.m4700d(pointerInputScope, anonymousClass1, this) == objF) {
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
    BasicTooltip_androidKt$handleGestures$1(TooltipState tooltipState, Continuation continuation) {
        super(2, continuation);
        this.f22313n = tooltipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BasicTooltip_androidKt$handleGestures$1 basicTooltip_androidKt$handleGestures$1 = new BasicTooltip_androidKt$handleGestures$1(this.f22313n, continuation);
        basicTooltip_androidKt$handleGestures$1.f22312m = obj;
        return basicTooltip_androidKt$handleGestures$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((BasicTooltip_androidKt$handleGestures$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f22311l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C13361 c13361 = new C13361((PointerInputScope) this.f22312m, this.f22313n, null);
            this.f22311l = 1;
            if (CoroutineScopeKt.m158413g(c13361, this) == objF) {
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
