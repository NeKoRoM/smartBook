package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.material3.TooltipState;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2", m151441f = "BasicTooltip.android.kt", m151442l = {207}, m151443m = "invokeSuspend")
final class BasicTooltip_androidKt$handleGestures$2 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f22335l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f22336m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TooltipState f22337n;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1", m151441f = "BasicTooltip.android.kt", m151442l = {208}, m151443m = "invokeSuspend")
    static final class C13371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f22338l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f22339m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f22340n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ TooltipState f22341o;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {212}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f22342l;

            /* JADX INFO: renamed from: m */
            int f22343m;

            /* JADX INFO: renamed from: n */
            private /* synthetic */ Object f22344n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutineScope f22345o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ TooltipState f22346p;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {217}, m151443m = "invokeSuspend")
            static final class C282291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f22347l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ TooltipState f22348m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C282291(TooltipState tooltipState, Continuation continuation) {
                    super(2, continuation);
                    this.f22348m = tooltipState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C282291(this.f22348m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C282291) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f22347l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        TooltipState tooltipState = this.f22348m;
                        MutatePriority mutatePriority = MutatePriority.UserInput;
                        this.f22347l = 1;
                        if (tooltipState.mo11942c(mutatePriority, this) == objF) {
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
            AnonymousClass1(CoroutineScope coroutineScope, TooltipState tooltipState, Continuation continuation) {
                super(2, continuation);
                this.f22345o = coroutineScope;
                this.f22346p = tooltipState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f22345o, this.f22346p, continuation);
                anonymousClass1.f22344n = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0053  */
            /* JADX WARN: Code duplicated, block: B:16:0x0063  */
            /* JADX WARN: Code duplicated, block: B:17:0x0075  */
            /* JADX WARN: Code duplicated, block: B:19:0x007f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                    int r1 = r12.f22343m
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r12.f22342l
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.p005ui.input.pointer.PointerEventPass) r1
                    java.lang.Object r3 = r12.f22344n
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r3
                    kotlin.ResultKt.m150695b(r13)
                    goto L36
                L17:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L1f:
                    kotlin.ResultKt.m150695b(r13)
                    java.lang.Object r13 = r12.f22344n
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r13
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.p005ui.input.pointer.PointerEventPass.Main
                    r3 = r13
                L29:
                    r12.f22344n = r3
                    r12.f22342l = r1
                    r12.f22343m = r2
                    java.lang.Object r13 = r3.mo19267k1(r1, r12)
                    if (r13 != r0) goto L36
                    return r0
                L36:
                    androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.p005ui.input.pointer.PointerEvent) r13
                    java.util.List r4 = r13.getChanges()
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r4
                    int r4 = r4.getType()
                    androidx.compose.ui.input.pointer.PointerType$Companion r5 = androidx.compose.p005ui.input.pointer.PointerType.INSTANCE
                    int r5 = r5.m19480b()
                    boolean r4 = androidx.compose.p005ui.input.pointer.PointerType.m19475h(r4, r5)
                    if (r4 == 0) goto L29
                    int r13 = r13.getType()
                    androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.p005ui.input.pointer.PointerEventType.INSTANCE
                    int r5 = r4.m19347a()
                    boolean r5 = androidx.compose.p005ui.input.pointer.PointerEventType.m19343j(r13, r5)
                    if (r5 == 0) goto L75
                    kotlinx.coroutines.CoroutineScope r6 = r12.f22345o
                    androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1$1 r9 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2$1$1$1
                    androidx.compose.material3.TooltipState r13 = r12.f22346p
                    r4 = 0
                    r9.<init>(r13, r4)
                    r10 = 3
                    r11 = 0
                    r7 = 0
                    r8 = 0
                    kotlinx.coroutines.BuildersKt.m158285d(r6, r7, r8, r9, r10, r11)
                    goto L29
                L75:
                    int r4 = r4.m19348b()
                    boolean r13 = androidx.compose.p005ui.input.pointer.PointerEventType.m19343j(r13, r4)
                    if (r13 == 0) goto L29
                    androidx.compose.material3.TooltipState r13 = r12.f22346p
                    r13.dismiss()
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2.C13371.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13371(PointerInputScope pointerInputScope, TooltipState tooltipState, Continuation continuation) {
            super(2, continuation);
            this.f22340n = pointerInputScope;
            this.f22341o = tooltipState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13371 c13371 = new C13371(this.f22340n, this.f22341o, continuation);
            c13371.f22339m = obj;
            return c13371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13371) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f22338l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f22339m;
                PointerInputScope pointerInputScope = this.f22340n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.f22341o, null);
                this.f22338l = 1;
                if (pointerInputScope.mo4387P0(anonymousClass1, this) == objF) {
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
    BasicTooltip_androidKt$handleGestures$2(TooltipState tooltipState, Continuation continuation) {
        super(2, continuation);
        this.f22337n = tooltipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BasicTooltip_androidKt$handleGestures$2 basicTooltip_androidKt$handleGestures$2 = new BasicTooltip_androidKt$handleGestures$2(this.f22337n, continuation);
        basicTooltip_androidKt$handleGestures$2.f22336m = obj;
        return basicTooltip_androidKt$handleGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((BasicTooltip_androidKt$handleGestures$2) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f22335l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C13371 c13371 = new C13371((PointerInputScope) this.f22336m, this.f22337n, null);
            this.f22335l = 1;
            if (CoroutineScopeKt.m158413g(c13371, this) == objF) {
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
