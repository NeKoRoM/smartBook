package androidx.compose.material;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.State;
import com.json.mediationsdk.logger.IronSourceError;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1", m151441f = "Slider.kt", m151442l = {992}, m151443m = "invokeSuspend")
final class SliderKt$rangeSliderPressDragModifier$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14260l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f14261m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutableInteractionSource f14262n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableInteractionSource f14263o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ State f14264p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ State f14265q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ State f14266r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f14267s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ float f14268t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ State f14269u;

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1", m151441f = "Slider.kt", m151442l = {993}, m151443m = "invokeSuspend")
    static final class C10951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f14270l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f14271m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PointerInputScope f14272n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ boolean f14273o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ float f14274p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ RangeSliderLogic f14275q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ State f14276r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ State f14277s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ State f14278t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ State f14279u;

        /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1", m151441f = "Slider.kt", m151442l = {994, 1004, 1023}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            Object f14280l;

            /* JADX INFO: renamed from: m */
            Object f14281m;

            /* JADX INFO: renamed from: n */
            Object f14282n;

            /* JADX INFO: renamed from: o */
            Object f14283o;

            /* JADX INFO: renamed from: p */
            int f14284p;

            /* JADX INFO: renamed from: q */
            private /* synthetic */ Object f14285q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ boolean f14286r;

            /* JADX INFO: renamed from: s */
            final /* synthetic */ float f14287s;

            /* JADX INFO: renamed from: t */
            final /* synthetic */ RangeSliderLogic f14288t;

            /* JADX INFO: renamed from: u */
            final /* synthetic */ State f14289u;

            /* JADX INFO: renamed from: v */
            final /* synthetic */ CoroutineScope f14290v;

            /* JADX INFO: renamed from: w */
            final /* synthetic */ State f14291w;

            /* JADX INFO: renamed from: x */
            final /* synthetic */ State f14292x;

            /* JADX INFO: renamed from: y */
            final /* synthetic */ State f14293y;

            /* JADX INFO: renamed from: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2", m151441f = "Slider.kt", m151442l = {IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION}, m151443m = "invokeSuspend")
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f14294l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ RangeSliderLogic f14295m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ Ref.BooleanRef f14296n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ DragInteraction f14297o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(RangeSliderLogic rangeSliderLogic, Ref.BooleanRef booleanRef, DragInteraction dragInteraction, Continuation continuation) {
                    super(2, continuation);
                    this.f14295m = rangeSliderLogic;
                    this.f14296n = booleanRef;
                    this.f14297o = dragInteraction;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.f14295m, this.f14296n, this.f14297o, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f14294l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        MutableInteractionSource mutableInteractionSourceM9974a = this.f14295m.m9974a(this.f14296n.f175962b);
                        DragInteraction dragInteraction = this.f14297o;
                        this.f14294l = 1;
                        if (mutableInteractionSourceM9974a.mo4970b(dragInteraction, this) == objF) {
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
            AnonymousClass1(boolean z2, float f3, RangeSliderLogic rangeSliderLogic, State state, CoroutineScope coroutineScope, State state2, State state3, State state4, Continuation continuation) {
                super(2, continuation);
                this.f14286r = z2;
                this.f14287s = f3;
                this.f14288t = rangeSliderLogic;
                this.f14289u = state;
                this.f14290v = coroutineScope;
                this.f14291w = state2;
                this.f14292x = state3;
                this.f14293y = state4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f14286r, this.f14287s, this.f14288t, this.f14289u, this.f14290v, this.f14291w, this.f14292x, this.f14293y, continuation);
                anonymousClass1.f14285q = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
            /* JADX WARN: Code duplicated, block: B:53:0x017a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:56:0x0183 A[Catch: CancellationException -> 0x0189, TryCatch #1 {CancellationException -> 0x0189, blocks: (B:54:0x017b, B:56:0x0183, B:58:0x018b, B:51:0x015b), top: B:66:0x015b }] */
            /* JADX WARN: Code duplicated, block: B:58:0x018b A[Catch: CancellationException -> 0x0189, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0189, blocks: (B:54:0x017b, B:56:0x0183, B:58:0x018b, B:51:0x015b), top: B:66:0x015b }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM4801e;
                AwaitPointerEventScope awaitPointerEventScope;
                Ref.FloatRef floatRef;
                Object objM10058x;
                DragInteraction.Start start;
                final Ref.BooleanRef booleanRef;
                AwaitPointerEventScope awaitPointerEventScope2;
                PointerInputChange pointerInputChange;
                Pair pair;
                DragInteraction.Start start2;
                Object objM4594p;
                State state;
                boolean z2;
                float fM9538c;
                DragInteraction cancel;
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f14284p;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.f14285q;
                    this.f14285q = awaitPointerEventScope3;
                    this.f14284p = 1;
                    objM4801e = TapGestureDetectorKt.m4801e(awaitPointerEventScope3, false, null, this, 2, null);
                    if (objM4801e == objF) {
                        return objF;
                    }
                    awaitPointerEventScope = awaitPointerEventScope3;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            booleanRef = (Ref.BooleanRef) this.f14280l;
                            start2 = (DragInteraction.Start) this.f14285q;
                            try {
                                ResultKt.m150695b(obj);
                                start = start2;
                                objM4594p = obj;
                                if (((Boolean) objM4594p).booleanValue()) {
                                    cancel = new DragInteraction.Stop(start);
                                } else {
                                    cancel = new DragInteraction.Cancel(start);
                                }
                            } catch (CancellationException unused) {
                                cancel = new DragInteraction.Cancel(start2);
                            }
                            ((Function1) this.f14291w.getValue()).invoke(Boxing.m151433a(booleanRef.f175962b));
                            BuildersKt__Builders_commonKt.m158294d(this.f14290v, null, null, new AnonymousClass2(this.f14288t, booleanRef, cancel, null), 3, null);
                            return Unit.f175455a;
                        }
                        booleanRef = (Ref.BooleanRef) this.f14283o;
                        floatRef = (Ref.FloatRef) this.f14282n;
                        DragInteraction.Start start3 = (DragInteraction.Start) this.f14281m;
                        PointerInputChange pointerInputChange2 = (PointerInputChange) this.f14280l;
                        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) this.f14285q;
                        ResultKt.m150695b(obj);
                        awaitPointerEventScope2 = awaitPointerEventScope4;
                        pointerInputChange = pointerInputChange2;
                        start = start3;
                        objM10058x = obj;
                        pair = (Pair) objM10058x;
                        if (pair != null) {
                            state = this.f14292x;
                            State state2 = this.f14289u;
                            z2 = this.f14286r;
                            fM9538c = DragGestureDetectorCopyKt.m9538c(awaitPointerEventScope2.getViewConfiguration(), pointerInputChange.getType());
                            if (Math.abs(((Number) state.getValue()).floatValue() - floatRef.f175966b) < fM9538c && Math.abs(((Number) state2.getValue()).floatValue() - floatRef.f175966b) < fM9538c) {
                                float fFloatValue = ((Number) pair.m150682f()).floatValue();
                                booleanRef.f175962b = z2 ? fFloatValue < 0.0f : fFloatValue >= 0.0f;
                                floatRef.f175966b += Offset.m17462m(PointerEventKt.m19328g((PointerInputChange) pair.m150681e()));
                            }
                        }
                        this.f14288t.m9975b(booleanRef.f175962b, floatRef.f175966b, start, this.f14290v);
                        try {
                            long id = pointerInputChange.getId();
                            final State state3 = this.f14293y;
                            final boolean z3 = this.f14286r;
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10098b(PointerInputChange pointerInputChange3) {
                                    float fM17462m = Offset.m17462m(PointerEventKt.m19328g(pointerInputChange3));
                                    Function2 function2 = (Function2) state3.getValue();
                                    Boolean boolValueOf = Boolean.valueOf(booleanRef.f175962b);
                                    if (z3) {
                                        fM17462m = -fM17462m;
                                    }
                                    function2.invoke(boolValueOf, Float.valueOf(fM17462m));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m10098b((PointerInputChange) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            this.f14285q = start;
                            this.f14280l = booleanRef;
                            this.f14281m = null;
                            this.f14282n = null;
                            this.f14283o = null;
                            this.f14284p = 3;
                            objM4594p = DragGestureDetectorKt.m4594p(awaitPointerEventScope2, id, function1, this);
                            if (objM4594p == objF) {
                                return objF;
                            }
                            if (((Boolean) objM4594p).booleanValue()) {
                                cancel = new DragInteraction.Stop(start);
                            } else {
                                cancel = new DragInteraction.Cancel(start);
                            }
                        } catch (CancellationException unused2) {
                            start2 = start;
                            cancel = new DragInteraction.Cancel(start2);
                        }
                        ((Function1) this.f14291w.getValue()).invoke(Boxing.m151433a(booleanRef.f175962b));
                        BuildersKt__Builders_commonKt.m158294d(this.f14290v, null, null, new AnonymousClass2(this.f14288t, booleanRef, cancel, null), 3, null);
                        return Unit.f175455a;
                    }
                    AwaitPointerEventScope awaitPointerEventScope5 = (AwaitPointerEventScope) this.f14285q;
                    ResultKt.m150695b(obj);
                    awaitPointerEventScope = awaitPointerEventScope5;
                    objM4801e = obj;
                }
                PointerInputChange pointerInputChange3 = (PointerInputChange) objM4801e;
                DragInteraction.Start start4 = new DragInteraction.Start();
                floatRef = new Ref.FloatRef();
                float fM17462m = this.f14286r ? this.f14287s - Offset.m17462m(pointerInputChange3.getPosition()) : Offset.m17462m(pointerInputChange3.getPosition());
                floatRef.f175966b = fM17462m;
                int iM9976c = this.f14288t.m9976c(fM17462m);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                booleanRef2.f175962b = iM9976c == 0 ? ((Number) this.f14289u.getValue()).floatValue() > floatRef.f175966b : iM9976c < 0;
                long id2 = pointerInputChange3.getId();
                int type = pointerInputChange3.getType();
                this.f14285q = awaitPointerEventScope;
                this.f14280l = pointerInputChange3;
                this.f14281m = start4;
                this.f14282n = floatRef;
                this.f14283o = booleanRef2;
                this.f14284p = 2;
                objM10058x = SliderKt.m10058x(awaitPointerEventScope, id2, type, this);
                if (objM10058x == objF) {
                    return objF;
                }
                start = start4;
                booleanRef = booleanRef2;
                awaitPointerEventScope2 = awaitPointerEventScope;
                pointerInputChange = pointerInputChange3;
                pair = (Pair) objM10058x;
                if (pair != null) {
                    state = this.f14292x;
                    State state4 = this.f14289u;
                    z2 = this.f14286r;
                    fM9538c = DragGestureDetectorCopyKt.m9538c(awaitPointerEventScope2.getViewConfiguration(), pointerInputChange.getType());
                    if (Math.abs(((Number) state.getValue()).floatValue() - floatRef.f175966b) < fM9538c) {
                        float fFloatValue2 = ((Number) pair.m150682f()).floatValue();
                        booleanRef.f175962b = z2 ? fFloatValue2 < 0.0f : fFloatValue2 >= 0.0f;
                        floatRef.f175966b += Offset.m17462m(PointerEventKt.m19328g((PointerInputChange) pair.m150681e()));
                    }
                }
                this.f14288t.m9975b(booleanRef.f175962b, floatRef.f175966b, start, this.f14290v);
                long id3 = pointerInputChange.getId();
                final State state5 = this.f14293y;
                final boolean z4 = this.f14286r;
                Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10098b(PointerInputChange pointerInputChange4) {
                        float fM17462m2 = Offset.m17462m(PointerEventKt.m19328g(pointerInputChange4));
                        Function2 function3 = (Function2) state5.getValue();
                        Boolean boolValueOf = Boolean.valueOf(booleanRef.f175962b);
                        if (z4) {
                            fM17462m2 = -fM17462m2;
                        }
                        function3.invoke(boolValueOf, Float.valueOf(fM17462m2));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m10098b((PointerInputChange) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f14285q = start;
                this.f14280l = booleanRef;
                this.f14281m = null;
                this.f14282n = null;
                this.f14283o = null;
                this.f14284p = 3;
                objM4594p = DragGestureDetectorKt.m4594p(awaitPointerEventScope2, id3, function2, this);
                if (objM4594p == objF) {
                    return objF;
                }
                if (((Boolean) objM4594p).booleanValue()) {
                    cancel = new DragInteraction.Stop(start);
                } else {
                    cancel = new DragInteraction.Cancel(start);
                }
                ((Function1) this.f14291w.getValue()).invoke(Boxing.m151433a(booleanRef.f175962b));
                BuildersKt__Builders_commonKt.m158294d(this.f14290v, null, null, new AnonymousClass2(this.f14288t, booleanRef, cancel, null), 3, null);
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10951(PointerInputScope pointerInputScope, boolean z2, float f3, RangeSliderLogic rangeSliderLogic, State state, State state2, State state3, State state4, Continuation continuation) {
            super(2, continuation);
            this.f14272n = pointerInputScope;
            this.f14273o = z2;
            this.f14274p = f3;
            this.f14275q = rangeSliderLogic;
            this.f14276r = state;
            this.f14277s = state2;
            this.f14278t = state3;
            this.f14279u = state4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10951 c10951 = new C10951(this.f14272n, this.f14273o, this.f14274p, this.f14275q, this.f14276r, this.f14277s, this.f14278t, this.f14279u, continuation);
            c10951.f14271m = obj;
            return c10951;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C10951) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f14270l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f14271m;
                PointerInputScope pointerInputScope = this.f14272n;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f14273o, this.f14274p, this.f14275q, this.f14276r, coroutineScope, this.f14277s, this.f14278t, this.f14279u, null);
                this.f14270l = 1;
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
    SliderKt$rangeSliderPressDragModifier$1(MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, State state, State state2, State state3, boolean z2, float f3, State state4, Continuation continuation) {
        super(2, continuation);
        this.f14262n = mutableInteractionSource;
        this.f14263o = mutableInteractionSource2;
        this.f14264p = state;
        this.f14265q = state2;
        this.f14266r = state3;
        this.f14267s = z2;
        this.f14268t = f3;
        this.f14269u = state4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SliderKt$rangeSliderPressDragModifier$1 sliderKt$rangeSliderPressDragModifier$1 = new SliderKt$rangeSliderPressDragModifier$1(this.f14262n, this.f14263o, this.f14264p, this.f14265q, this.f14266r, this.f14267s, this.f14268t, this.f14269u, continuation);
        sliderKt$rangeSliderPressDragModifier$1.f14261m = obj;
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
        int i3 = this.f14260l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C10951 c10951 = new C10951((PointerInputScope) this.f14261m, this.f14267s, this.f14268t, new RangeSliderLogic(this.f14262n, this.f14263o, this.f14264p, this.f14265q, this.f14266r), this.f14264p, this.f14269u, this.f14265q, this.f14266r, null);
            this.f14260l = 1;
            if (CoroutineScopeKt.m158413g(c10951, this) == objF) {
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
