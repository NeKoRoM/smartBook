package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventPass;
import androidx.compose.p005ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.PointerType;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1", m151441f = "BasicTooltip.android.kt", m151442l = {152}, m151443m = "invokeSuspend")
final class BasicTooltip_androidKt$handleGestures$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5580l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f5581m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BasicTooltipState f5582n;

    /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {153}, m151443m = "invokeSuspend")
    static final class C05821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f5583l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f5584m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f5585n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ BasicTooltipState f5586o;

        /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {158, 164, 172}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f5587l;

            /* JADX INFO: renamed from: m */
            long f5588m;

            /* JADX INFO: renamed from: n */
            int f5589n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f5590o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ CoroutineScope f5591p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ BasicTooltipState f5592q;

            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {165}, m151443m = "invokeSuspend")
            static final class C282221 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {

                /* JADX INFO: renamed from: l */
                int f5593l;

                /* JADX INFO: renamed from: m */
                private /* synthetic */ Object f5594m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ PointerEventPass f5595n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C282221(PointerEventPass pointerEventPass, Continuation continuation) {
                    super(2, continuation);
                    this.f5595n = pointerEventPass;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C282221 c282221 = new C282221(this.f5595n, continuation);
                    c282221.f5594m = obj;
                    return c282221;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                    return ((C282221) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f5593l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.f5594m;
                        PointerEventPass pointerEventPass = this.f5595n;
                        this.f5593l = 1;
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

            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes2.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1$1$1$2", m151441f = "BasicTooltip.android.kt", m151442l = {169}, m151443m = "invokeSuspend")
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f5596l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ BasicTooltipState f5597m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(BasicTooltipState basicTooltipState, Continuation continuation) {
                    super(2, continuation);
                    this.f5597m = basicTooltipState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.f5597m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f5596l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        BasicTooltipState basicTooltipState = this.f5597m;
                        MutatePriority mutatePriority = MutatePriority.UserInput;
                        this.f5596l = 1;
                        if (basicTooltipState.mo3873c(mutatePriority, this) == objF) {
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
            AnonymousClass1(CoroutineScope coroutineScope, BasicTooltipState basicTooltipState, Continuation continuation) {
                super(2, continuation);
                this.f5591p = coroutineScope;
                this.f5592q = basicTooltipState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f5591p, this.f5592q, continuation);
                anonymousClass1.f5590o = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:29:0x00bc A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:32:0x00ca A[LOOP:0: B:31:0x00c8->B:32:0x00ca, LOOP_END] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long jMo20250f;
                PointerEventPass pointerEventPass;
                Object objM4801e;
                AwaitPointerEventScope awaitPointerEventScope;
                PointerEventPass pointerEventPass2;
                Object objMo19267k1;
                List changes;
                int size;
                int i3;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = this.f5589n;
                if (i4 != 0) {
                    if (i4 == 1) {
                        long j3 = this.f5588m;
                        PointerEventPass pointerEventPass3 = (PointerEventPass) this.f5587l;
                        AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.f5590o;
                        ResultKt.m150695b(obj);
                        jMo20250f = j3;
                        pointerEventPass = pointerEventPass3;
                        awaitPointerEventScope = awaitPointerEventScope2;
                        objM4801e = obj;
                    } else if (i4 == 2) {
                        pointerEventPass2 = (PointerEventPass) this.f5587l;
                        awaitPointerEventScope = (AwaitPointerEventScope) this.f5590o;
                        try {
                            ResultKt.m150695b(obj);
                        } catch (PointerEventTimeoutCancellationException unused) {
                            BuildersKt__Builders_commonKt.m158294d(this.f5591p, null, null, new AnonymousClass2(this.f5592q, null), 3, null);
                            this.f5590o = null;
                            this.f5587l = null;
                            this.f5589n = 3;
                            objMo19267k1 = awaitPointerEventScope.mo19267k1(pointerEventPass2, this);
                            if (objMo19267k1 == objF) {
                                return objF;
                            }
                            changes = ((PointerEvent) objMo19267k1).getChanges();
                            size = changes.size();
                            for (i3 = 0; i3 < size; i3++) {
                                ((PointerInputChange) changes.get(i3)).m19396a();
                            }
                        }
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                        objMo19267k1 = obj;
                        changes = ((PointerEvent) objMo19267k1).getChanges();
                        size = changes.size();
                        while (i3 < size) {
                            ((PointerInputChange) changes.get(i3)).m19396a();
                        }
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.f5590o;
                jMo20250f = awaitPointerEventScope3.getViewConfiguration().mo20250f();
                pointerEventPass = PointerEventPass.Initial;
                this.f5590o = awaitPointerEventScope3;
                this.f5587l = pointerEventPass;
                this.f5588m = jMo20250f;
                this.f5589n = 1;
                objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope3, false, pointerEventPass, this, 1, null);
                if (objM4801e == objF) {
                    return objF;
                }
                awaitPointerEventScope = awaitPointerEventScope3;
                int type = ((PointerInputChange) objM4801e).getType();
                PointerType.Companion companion = PointerType.INSTANCE;
                if (PointerType.m19475h(type, companion.m19482d()) || PointerType.m19475h(type, companion.m19481c())) {
                    try {
                        C282221 c282221 = new C282221(pointerEventPass, null);
                        this.f5590o = awaitPointerEventScope;
                        this.f5587l = pointerEventPass;
                        this.f5589n = 2;
                        if (awaitPointerEventScope.mo19266e0(jMo20250f, c282221, this) == objF) {
                            return objF;
                        }
                    } catch (PointerEventTimeoutCancellationException unused2) {
                        pointerEventPass2 = pointerEventPass;
                        BuildersKt__Builders_commonKt.m158294d(this.f5591p, null, null, new AnonymousClass2(this.f5592q, null), 3, null);
                        this.f5590o = null;
                        this.f5587l = null;
                        this.f5589n = 3;
                        objMo19267k1 = awaitPointerEventScope.mo19267k1(pointerEventPass2, this);
                        if (objMo19267k1 == objF) {
                            return objF;
                        }
                        changes = ((PointerEvent) objMo19267k1).getChanges();
                        size = changes.size();
                        while (i3 < size) {
                            ((PointerInputChange) changes.get(i3)).m19396a();
                        }
                    }
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05821(PointerInputScope pointerInputScope, BasicTooltipState basicTooltipState, Continuation continuation) {
            super(2, continuation);
            this.f5585n = pointerInputScope;
            this.f5586o = basicTooltipState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05821 c05821 = new C05821(this.f5585n, this.f5586o, continuation);
            c05821.f5584m = obj;
            return c05821;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05821) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5583l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f5584m;
                PointerInputScope pointerInputScope = this.f5585n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.f5586o, null);
                this.f5583l = 1;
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
    BasicTooltip_androidKt$handleGestures$1(BasicTooltipState basicTooltipState, Continuation continuation) {
        super(2, continuation);
        this.f5582n = basicTooltipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BasicTooltip_androidKt$handleGestures$1 basicTooltip_androidKt$handleGestures$1 = new BasicTooltip_androidKt$handleGestures$1(this.f5582n, continuation);
        basicTooltip_androidKt$handleGestures$1.f5581m = obj;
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
        int i3 = this.f5580l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C05821 c05821 = new C05821((PointerInputScope) this.f5581m, this.f5582n, null);
            this.f5580l = 1;
            if (CoroutineScopeKt.m158413g(c05821, this) == objF) {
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
