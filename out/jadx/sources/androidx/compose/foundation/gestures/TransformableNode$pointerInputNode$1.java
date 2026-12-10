package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1", m151441f = "Transformable.kt", m151442l = {155}, m151443m = "invokeSuspend")
final class TransformableNode$pointerInputNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f7027l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f7028m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TransformableNode f7029n;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", m151441f = "Transformable.kt", m151442l = {174}, m151443m = "invokeSuspend")
    static final class C06441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f7030l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f7031m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f7032n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ TransformableNode f7033o;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", m151441f = "Transformable.kt", m151442l = {158, 161}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f7034l;

            /* JADX INFO: renamed from: m */
            Object f7035m;

            /* JADX INFO: renamed from: n */
            int f7036n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f7037o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ TransformableNode f7038p;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", m151441f = "Transformable.kt", m151442l = {166}, m151443m = "invokeSuspend")
            static final class C282241 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                Object f7039l;

                /* JADX INFO: renamed from: m */
                int f7040m;

                /* JADX INFO: renamed from: n */
                private /* synthetic */ Object f7041n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ Ref.ObjectRef f7042o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ TransformableNode f7043p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C282241(Ref.ObjectRef objectRef, TransformableNode transformableNode, Continuation continuation) {
                    super(2, continuation);
                    this.f7042o = objectRef;
                    this.f7043p = transformableNode;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C282241 c282241 = new C282241(this.f7042o, this.f7043p, continuation);
                    c282241.f7041n = obj;
                    return c282241;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object invoke(TransformScope transformScope, Continuation continuation) {
                    return ((C282241) create(transformScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x002f  */
                /* JADX WARN: Code duplicated, block: B:13:0x0033  */
                /* JADX WARN: Code duplicated, block: B:14:0x0036  */
                /* JADX WARN: Code duplicated, block: B:16:0x0039  */
                /* JADX WARN: Code duplicated, block: B:19:0x005c A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:21:0x0060  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:20:0x005d). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        r6 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                        int r1 = r6.f7040m
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r6.f7039l
                        kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                        java.lang.Object r3 = r6.f7041n
                        androidx.compose.foundation.gestures.TransformScope r3 = (androidx.compose.foundation.gestures.TransformScope) r3
                        kotlin.ResultKt.m150695b(r7)
                        goto L5d
                    L17:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r0)
                        throw r7
                    L1f:
                        kotlin.ResultKt.m150695b(r7)
                        java.lang.Object r7 = r6.f7041n
                        androidx.compose.foundation.gestures.TransformScope r7 = (androidx.compose.foundation.gestures.TransformScope) r7
                        r3 = r7
                    L27:
                        kotlin.jvm.internal.Ref$ObjectRef r7 = r6.f7042o
                        java.lang.Object r7 = r7.f175969b
                        boolean r1 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStopped
                        if (r1 != 0) goto L60
                        boolean r1 = r7 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformDelta
                        if (r1 == 0) goto L36
                        androidx.compose.foundation.gestures.TransformEvent$TransformDelta r7 = (androidx.compose.foundation.gestures.TransformEvent.TransformDelta) r7
                        goto L37
                    L36:
                        r7 = 0
                    L37:
                        if (r7 == 0) goto L48
                        float r1 = r7.getZoomChange()
                        long r4 = r7.getPanChange()
                        float r7 = r7.getRotationChange()
                        r3.mo4575a(r1, r4, r7)
                    L48:
                        kotlin.jvm.internal.Ref$ObjectRef r1 = r6.f7042o
                        androidx.compose.foundation.gestures.TransformableNode r7 = r6.f7043p
                        kotlinx.coroutines.channels.Channel r7 = androidx.compose.foundation.gestures.TransformableNode.m4842y2(r7)
                        r6.f7041n = r3
                        r6.f7039l = r1
                        r6.f7040m = r2
                        java.lang.Object r7 = r7.mo158816G(r6)
                        if (r7 != r0) goto L5d
                        return r0
                    L5d:
                        r1.f175969b = r7
                        goto L27
                    L60:
                        kotlin.Unit r7 = kotlin.Unit.f175455a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.C06441.AnonymousClass1.C282241.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TransformableNode transformableNode, Continuation continuation) {
                super(2, continuation);
                this.f7038p = transformableNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f7038p, continuation);
                anonymousClass1.f7037o = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x003e  */
            /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:24:0x0081 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:29:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:14:0x0038). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                    int r1 = r9.f7036n
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L21
                    if (r1 != r2) goto L19
                    java.lang.Object r1 = r9.f7037o
                    kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                    kotlin.ResultKt.m150695b(r10)     // Catch: java.util.concurrent.CancellationException -> L17
                L15:
                    r10 = r1
                    goto L38
                L17:
                    goto L15
                L19:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L21:
                    java.lang.Object r1 = r9.f7035m
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r4 = r9.f7034l
                    kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                    java.lang.Object r5 = r9.f7037o
                    kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                    kotlin.ResultKt.m150695b(r10)
                    goto L5b
                L31:
                    kotlin.ResultKt.m150695b(r10)
                    java.lang.Object r10 = r9.f7037o
                    kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
                L38:
                    boolean r1 = kotlinx.coroutines.CoroutineScopeKt.m158415i(r10)
                    if (r1 == 0) goto L85
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    androidx.compose.foundation.gestures.TransformableNode r4 = r9.f7038p
                    kotlinx.coroutines.channels.Channel r4 = androidx.compose.foundation.gestures.TransformableNode.m4842y2(r4)
                    r9.f7037o = r10
                    r9.f7034l = r1
                    r9.f7035m = r1
                    r9.f7036n = r3
                    java.lang.Object r4 = r4.mo158816G(r9)
                    if (r4 != r0) goto L58
                    return r0
                L58:
                    r5 = r10
                    r10 = r4
                    r4 = r1
                L5b:
                    r1.f175969b = r10
                    java.lang.Object r10 = r4.f175969b
                    boolean r10 = r10 instanceof androidx.compose.foundation.gestures.TransformEvent.TransformStarted
                    if (r10 == 0) goto L83
                    androidx.compose.foundation.gestures.TransformableNode r10 = r9.f7038p     // Catch: java.util.concurrent.CancellationException -> L82
                    androidx.compose.foundation.gestures.TransformableState r10 = androidx.compose.foundation.gestures.TransformableNode.m4839B2(r10)     // Catch: java.util.concurrent.CancellationException -> L82
                    androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput     // Catch: java.util.concurrent.CancellationException -> L82
                    androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1 r6 = new androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1     // Catch: java.util.concurrent.CancellationException -> L82
                    androidx.compose.foundation.gestures.TransformableNode r7 = r9.f7038p     // Catch: java.util.concurrent.CancellationException -> L82
                    r8 = 0
                    r6.<init>(r4, r7, r8)     // Catch: java.util.concurrent.CancellationException -> L82
                    r9.f7037o = r5     // Catch: java.util.concurrent.CancellationException -> L82
                    r9.f7034l = r8     // Catch: java.util.concurrent.CancellationException -> L82
                    r9.f7035m = r8     // Catch: java.util.concurrent.CancellationException -> L82
                    r9.f7036n = r2     // Catch: java.util.concurrent.CancellationException -> L82
                    java.lang.Object r10 = r10.mo4572a(r1, r6, r9)     // Catch: java.util.concurrent.CancellationException -> L82
                    if (r10 != r0) goto L83
                    return r0
                L82:
                L83:
                    r10 = r5
                    goto L38
                L85:
                    kotlin.Unit r10 = kotlin.Unit.f175455a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1.C06441.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", m151441f = "Transformable.kt", m151442l = {176}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f7044l;

            /* JADX INFO: renamed from: m */
            private /* synthetic */ Object f7045m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ TransformableNode f7046n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ CoroutineScope f7047o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TransformableNode transformableNode, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.f7046n = transformableNode;
                this.f7047o = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f7046n, this.f7047o, continuation);
                anonymousClass2.f7045m = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f7044l;
                try {
                    try {
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.f7045m;
                            boolean z2 = this.f7046n.lockRotationOnZoomPan;
                            Channel channel = this.f7046n.channel;
                            Function1 function1 = this.f7046n.updatedCanPan;
                            this.f7044l = 1;
                            if (TransformableKt.m4836b(awaitPointerEventScope, z2, channel, function1, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                    } catch (CancellationException e3) {
                        if (!CoroutineScopeKt.m158415i(this.f7047o)) {
                            throw e3;
                        }
                    }
                    this.f7046n.channel.mo147629A(TransformEvent.TransformStopped.f6990a);
                    return Unit.f175455a;
                } catch (Throwable th) {
                    this.f7046n.channel.mo147629A(TransformEvent.TransformStopped.f6990a);
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06441(PointerInputScope pointerInputScope, TransformableNode transformableNode, Continuation continuation) {
            super(2, continuation);
            this.f7032n = pointerInputScope;
            this.f7033o = transformableNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06441 c06441 = new C06441(this.f7032n, this.f7033o, continuation);
            c06441.f7031m = obj;
            return c06441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C06441) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f7030l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f7031m;
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.f7033o, null), 1, null);
                PointerInputScope pointerInputScope = this.f7032n;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f7033o, coroutineScope, null);
                this.f7030l = 1;
                if (ForEachGestureKt.m4700d(pointerInputScope, anonymousClass2, this) == objF) {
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
    TransformableNode$pointerInputNode$1(TransformableNode transformableNode, Continuation continuation) {
        super(2, continuation);
        this.f7029n = transformableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableNode$pointerInputNode$1 transformableNode$pointerInputNode$1 = new TransformableNode$pointerInputNode$1(this.f7029n, continuation);
        transformableNode$pointerInputNode$1.f7028m = obj;
        return transformableNode$pointerInputNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((TransformableNode$pointerInputNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f7027l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f7028m;
            if (!this.f7029n.enabled) {
                return Unit.f175455a;
            }
            C06441 c06441 = new C06441(pointerInputScope, this.f7029n, null);
            this.f7027l = 1;
            if (CoroutineScopeKt.m158413g(c06441, this) == objF) {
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
