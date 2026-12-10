package androidx.compose.foundation;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2", m151441f = "BasicTooltip.android.kt", m151442l = {180}, m151443m = "invokeSuspend")
final class BasicTooltip_androidKt$handleGestures$2 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5598l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f5599m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BasicTooltipState f5600n;

    /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1", m151441f = "BasicTooltip.android.kt", m151442l = {181}, m151443m = "invokeSuspend")
    static final class C05831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f5601l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f5602m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f5603n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ BasicTooltipState f5604o;

        /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {185}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f5605l;

            /* JADX INFO: renamed from: m */
            int f5606m;

            /* JADX INFO: renamed from: n */
            private /* synthetic */ Object f5607n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutineScope f5608o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ BasicTooltipState f5609p;

            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {190}, m151443m = "invokeSuspend")
            static final class C282231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f5610l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ BasicTooltipState f5611m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C282231(BasicTooltipState basicTooltipState, Continuation continuation) {
                    super(2, continuation);
                    this.f5611m = basicTooltipState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C282231(this.f5611m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C282231) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f5610l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        BasicTooltipState basicTooltipState = this.f5611m;
                        MutatePriority mutatePriority = MutatePriority.UserInput;
                        this.f5610l = 1;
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
                this.f5608o = coroutineScope;
                this.f5609p = basicTooltipState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f5608o, this.f5609p, continuation);
                anonymousClass1.f5607n = obj;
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
                    int r1 = r12.f5606m
                    r2 = 1
                    if (r1 == 0) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r12.f5605l
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.p005ui.input.pointer.PointerEventPass) r1
                    java.lang.Object r3 = r12.f5607n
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
                    java.lang.Object r13 = r12.f5607n
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r13
                    androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.p005ui.input.pointer.PointerEventPass.Main
                    r3 = r13
                L29:
                    r12.f5607n = r3
                    r12.f5605l = r1
                    r12.f5606m = r2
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
                    kotlinx.coroutines.CoroutineScope r6 = r12.f5608o
                    androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1$1 r9 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2$1$1$1
                    androidx.compose.foundation.BasicTooltipState r13 = r12.f5609p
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
                    androidx.compose.foundation.BasicTooltipState r13 = r12.f5609p
                    r13.dismiss()
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2.C05831.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05831(PointerInputScope pointerInputScope, BasicTooltipState basicTooltipState, Continuation continuation) {
            super(2, continuation);
            this.f5603n = pointerInputScope;
            this.f5604o = basicTooltipState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05831 c05831 = new C05831(this.f5603n, this.f5604o, continuation);
            c05831.f5602m = obj;
            return c05831;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05831) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5601l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f5602m;
                PointerInputScope pointerInputScope = this.f5603n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.f5604o, null);
                this.f5601l = 1;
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
    BasicTooltip_androidKt$handleGestures$2(BasicTooltipState basicTooltipState, Continuation continuation) {
        super(2, continuation);
        this.f5600n = basicTooltipState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BasicTooltip_androidKt$handleGestures$2 basicTooltip_androidKt$handleGestures$2 = new BasicTooltip_androidKt$handleGestures$2(this.f5600n, continuation);
        basicTooltip_androidKt$handleGestures$2.f5599m = obj;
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
        int i3 = this.f5598l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C05831 c05831 = new C05831((PointerInputScope) this.f5599m, this.f5600n, null);
            this.f5598l = 1;
            if (CoroutineScopeKt.m158413g(c05831, this) == objF) {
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
