package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.internal.DragGestureDetectorCopyKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", m151441f = "Slider.kt", m151442l = {1651}, m151443m = "invokeSuspend")
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f20466l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f20467m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RangeSliderState f20468n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableInteractionSource f20469o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableInteractionSource f20470p;

    /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", m151441f = "Slider.kt", m151442l = {1652}, m151443m = "invokeSuspend")
    static final class C12681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f20471l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f20472m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f20473n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ RangeSliderState f20474o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ RangeSliderLogic f20475p;

        /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", m151441f = "Slider.kt", m151442l = {1653, 1665, 1687}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f20476l;

            /* JADX INFO: renamed from: m */
            Object f20477m;

            /* JADX INFO: renamed from: n */
            Object f20478n;

            /* JADX INFO: renamed from: o */
            Object f20479o;

            /* JADX INFO: renamed from: p */
            int f20480p;

            /* JADX INFO: renamed from: q */
            private /* synthetic */ Object f20481q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ RangeSliderState f20482r;

            /* JADX INFO: renamed from: s */
            final /* synthetic */ RangeSliderLogic f20483s;

            /* JADX INFO: renamed from: t */
            final /* synthetic */ CoroutineScope f20484t;

            /* JADX INFO: renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes11.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", m151441f = "Slider.kt", m151442l = {1705}, m151443m = "invokeSuspend")
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f20485l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ RangeSliderLogic f20486m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ Ref.BooleanRef f20487n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ DragInteraction f20488o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(RangeSliderLogic rangeSliderLogic, Ref.BooleanRef booleanRef, DragInteraction dragInteraction, Continuation continuation) {
                    super(2, continuation);
                    this.f20486m = rangeSliderLogic;
                    this.f20487n = booleanRef;
                    this.f20488o = dragInteraction;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.f20486m, this.f20487n, this.f20488o, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f20485l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        MutableInteractionSource mutableInteractionSourceM12474a = this.f20486m.m12474a(this.f20487n.f175962b);
                        DragInteraction dragInteraction = this.f20488o;
                        this.f20485l = 1;
                        if (mutableInteractionSourceM12474a.mo4970b(dragInteraction, this) == objF) {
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
            AnonymousClass1(RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.f20482r = rangeSliderState;
                this.f20483s = rangeSliderLogic;
                this.f20484t = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f20482r, this.f20483s, this.f20484t, continuation);
                anonymousClass1.f20481q = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
            /* JADX WARN: Code duplicated, block: B:52:0x015e A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:53:0x015f  */
            /* JADX WARN: Code duplicated, block: B:56:0x0169 A[Catch: CancellationException -> 0x0177, TryCatch #0 {CancellationException -> 0x0177, blocks: (B:8:0x001b, B:54:0x0161, B:56:0x0169, B:57:0x016f), top: B:64:0x001b }] */
            /* JADX WARN: Code duplicated, block: B:57:0x016f A[Catch: CancellationException -> 0x0177, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0177, blocks: (B:8:0x001b, B:54:0x0161, B:56:0x0169, B:57:0x016f), top: B:64:0x001b }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AwaitPointerEventScope awaitPointerEventScope;
                PointerInputChange pointerInputChange;
                DragInteraction.Start start;
                Ref.FloatRef floatRef;
                final Ref.BooleanRef booleanRef;
                Pair pair;
                Ref.BooleanRef booleanRef2;
                DragInteraction.Start start2;
                RangeSliderState rangeSliderState;
                float fM13769c;
                DragInteraction cancel;
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f20480p;
                boolean z2 = false;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.f20481q;
                    this.f20481q = awaitPointerEventScope2;
                    this.f20480p = 1;
                    Object objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope2, false, null, this, 2, null);
                    if (objM4801e == objF) {
                        return objF;
                    }
                    awaitPointerEventScope = awaitPointerEventScope2;
                    obj = objM4801e;
                } else if (i3 == 1) {
                    AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.f20481q;
                    ResultKt.m150695b(obj);
                    awaitPointerEventScope = awaitPointerEventScope3;
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        booleanRef2 = (Ref.BooleanRef) this.f20476l;
                        start2 = (DragInteraction.Start) this.f20481q;
                        try {
                            ResultKt.m150695b(obj);
                            if (((Boolean) obj).booleanValue()) {
                                cancel = new DragInteraction.Stop(start2);
                            } else {
                                cancel = new DragInteraction.Cancel(start2);
                            }
                        } catch (CancellationException unused) {
                            cancel = new DragInteraction.Cancel(start2);
                        }
                        this.f20482r.getGestureEndAction().invoke(Boxing.m151433a(booleanRef2.f175962b));
                        BuildersKt__Builders_commonKt.m158294d(this.f20484t, null, null, new AnonymousClass2(this.f20483s, booleanRef2, cancel, null), 3, null);
                        return Unit.f175455a;
                    }
                    booleanRef = (Ref.BooleanRef) this.f20479o;
                    floatRef = (Ref.FloatRef) this.f20478n;
                    start = (DragInteraction.Start) this.f20477m;
                    pointerInputChange = (PointerInputChange) this.f20476l;
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f20481q;
                    ResultKt.m150695b(obj);
                    pair = (Pair) obj;
                    if (pair != null) {
                        rangeSliderState = this.f20482r;
                        fM13769c = DragGestureDetectorCopyKt.m13769c(awaitPointerEventScope.getViewConfiguration(), pointerInputChange.getType());
                        if (Math.abs(rangeSliderState.m12508n() - floatRef.f175966b) < fM13769c && Math.abs(rangeSliderState.m12509o() - floatRef.f175966b) < fM13769c) {
                            float fFloatValue = ((Number) pair.m150682f()).floatValue();
                            if (rangeSliderState.m12517w() ? fFloatValue < 0.0f : fFloatValue >= 0.0f) {
                            }
                            booleanRef.f175962b = z2;
                            floatRef.f175966b += Offset.m17462m(PointerEventKt.m19328g((PointerInputChange) pair.m150681e()));
                        }
                    }
                    this.f20483s.m12475b(booleanRef.f175962b, floatRef.f175966b, start, this.f20484t);
                    try {
                        long id = pointerInputChange.getId();
                        final RangeSliderState rangeSliderState2 = this.f20482r;
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12826b(PointerInputChange pointerInputChange2) {
                                float fM17462m = Offset.m17462m(PointerEventKt.m19328g(pointerInputChange2));
                                RangeSliderState rangeSliderState3 = rangeSliderState2;
                                boolean z3 = booleanRef.f175962b;
                                if (rangeSliderState3.m12517w()) {
                                    fM17462m = -fM17462m;
                                }
                                rangeSliderState3.m12518x(z3, fM17462m);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m12826b((PointerInputChange) obj2);
                                return Unit.f175455a;
                            }
                        };
                        this.f20481q = start;
                        this.f20476l = booleanRef;
                        this.f20477m = null;
                        this.f20478n = null;
                        this.f20479o = null;
                        this.f20480p = 3;
                        obj = DragGestureDetectorKt.m4594p(awaitPointerEventScope, id, function1, this);
                        if (obj == objF) {
                            return objF;
                        }
                        booleanRef2 = booleanRef;
                        start2 = start;
                        if (((Boolean) obj).booleanValue()) {
                            cancel = new DragInteraction.Stop(start2);
                        } else {
                            cancel = new DragInteraction.Cancel(start2);
                        }
                        this.f20482r.getGestureEndAction().invoke(Boxing.m151433a(booleanRef2.f175962b));
                        BuildersKt__Builders_commonKt.m158294d(this.f20484t, null, null, new AnonymousClass2(this.f20483s, booleanRef2, cancel, null), 3, null);
                        return Unit.f175455a;
                    } catch (CancellationException unused2) {
                        booleanRef2 = booleanRef;
                        start2 = start;
                        cancel = new DragInteraction.Cancel(start2);
                    }
                }
                pointerInputChange = (PointerInputChange) obj;
                DragInteraction.Start start3 = new DragInteraction.Start();
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                float fM12514t = this.f20482r.m12517w() ? this.f20482r.m12514t() - Offset.m17462m(pointerInputChange.getPosition()) : Offset.m17462m(pointerInputChange.getPosition());
                floatRef2.f175966b = fM12514t;
                int iM12476c = this.f20483s.m12476c(fM12514t);
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                booleanRef3.f175962b = iM12476c == 0 ? this.f20482r.m12509o() > floatRef2.f175966b : iM12476c < 0;
                long id2 = pointerInputChange.getId();
                int type = pointerInputChange.getType();
                this.f20481q = awaitPointerEventScope;
                this.f20476l = pointerInputChange;
                this.f20477m = start3;
                this.f20478n = floatRef2;
                this.f20479o = booleanRef3;
                this.f20480p = 2;
                Object objM12783u = SliderKt.m12783u(awaitPointerEventScope, id2, type, this);
                if (objM12783u == objF) {
                    return objF;
                }
                start = start3;
                obj = objM12783u;
                floatRef = floatRef2;
                booleanRef = booleanRef3;
                pair = (Pair) obj;
                if (pair != null) {
                    rangeSliderState = this.f20482r;
                    fM13769c = DragGestureDetectorCopyKt.m13769c(awaitPointerEventScope.getViewConfiguration(), pointerInputChange.getType());
                    if (Math.abs(rangeSliderState.m12508n() - floatRef.f175966b) < fM13769c) {
                        float fFloatValue2 = ((Number) pair.m150682f()).floatValue();
                        z2 = rangeSliderState.m12517w() ? true : true;
                        booleanRef.f175962b = z2;
                        floatRef.f175966b += Offset.m17462m(PointerEventKt.m19328g((PointerInputChange) pair.m150681e()));
                    }
                }
                this.f20483s.m12475b(booleanRef.f175962b, floatRef.f175966b, start, this.f20484t);
                long id3 = pointerInputChange.getId();
                final RangeSliderState rangeSliderState3 = this.f20482r;
                Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12826b(PointerInputChange pointerInputChange2) {
                        float fM17462m = Offset.m17462m(PointerEventKt.m19328g(pointerInputChange2));
                        RangeSliderState rangeSliderState4 = rangeSliderState3;
                        boolean z3 = booleanRef.f175962b;
                        if (rangeSliderState4.m12517w()) {
                            fM17462m = -fM17462m;
                        }
                        rangeSliderState4.m12518x(z3, fM17462m);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m12826b((PointerInputChange) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f20481q = start;
                this.f20476l = booleanRef;
                this.f20477m = null;
                this.f20478n = null;
                this.f20479o = null;
                this.f20480p = 3;
                obj = DragGestureDetectorKt.m4594p(awaitPointerEventScope, id3, function2, this);
                if (obj == objF) {
                    return objF;
                }
                booleanRef2 = booleanRef;
                start2 = start;
                if (((Boolean) obj).booleanValue()) {
                    cancel = new DragInteraction.Stop(start2);
                } else {
                    cancel = new DragInteraction.Cancel(start2);
                }
                this.f20482r.getGestureEndAction().invoke(Boxing.m151433a(booleanRef2.f175962b));
                BuildersKt__Builders_commonKt.m158294d(this.f20484t, null, null, new AnonymousClass2(this.f20483s, booleanRef2, cancel, null), 3, null);
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12681(PointerInputScope pointerInputScope, RangeSliderState rangeSliderState, RangeSliderLogic rangeSliderLogic, Continuation continuation) {
            super(2, continuation);
            this.f20473n = pointerInputScope;
            this.f20474o = rangeSliderState;
            this.f20475p = rangeSliderLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12681 c12681 = new C12681(this.f20473n, this.f20474o, this.f20475p, continuation);
            c12681.f20472m = obj;
            return c12681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C12681) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f20471l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f20472m;
                PointerInputScope pointerInputScope = this.f20473n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f20474o, this.f20475p, coroutineScope, null);
                this.f20471l = 1;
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
    SliderKt$rangeSliderPressDragModifier$1(RangeSliderState rangeSliderState, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, Continuation continuation) {
        super(2, continuation);
        this.f20468n = rangeSliderState;
        this.f20469o = mutableInteractionSource;
        this.f20470p = mutableInteractionSource2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.f20468n, this.f20469o, this.f20470p, continuation);
        sliderKt$rangeSliderPressDragModifier$1.f20467m = obj;
        return sliderKt$rangeSliderPressDragModifier$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((SliderKt$rangeSliderPressDragModifier$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f20466l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C12681 c12681 = new C12681((PointerInputScope) this.f20467m, this.f20468n, new RangeSliderLogic(this.f20468n, this.f20469o, this.f20470p), null);
            this.f20466l = 1;
            if (CoroutineScopeKt.m158413g(c12681, this) == objF) {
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
