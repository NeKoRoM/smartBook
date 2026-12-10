package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "", "f", "(Landroidx/compose/foundation/layout/BoxWithConstraintsScope;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SliderKt$RangeSlider$2 extends Lambda implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ClosedFloatingPointRange f14088g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ClosedFloatingPointRange f14089h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ List f14090i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f14091j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ State f14092k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ MutableInteractionSource f14093l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MutableInteractionSource f14094m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f14095n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f14096o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SliderColors f14097p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$RangeSlider$2(ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, List list, Function0 function0, State state, MutableInteractionSource mutableInteractionSource, MutableInteractionSource mutableInteractionSource2, boolean z2, int i3, SliderColors sliderColors) {
        super(3);
        this.f14088g = closedFloatingPointRange;
        this.f14089h = closedFloatingPointRange2;
        this.f14090i = list;
        this.f14091j = function0;
        this.f14092k = state;
        this.f14093l = mutableInteractionSource;
        this.f14094m = mutableInteractionSource2;
        this.f14095n = z2;
        this.f14096o = i3;
        this.f14097p = sliderColors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m10064g(ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f3) {
        return SliderKt.m10029B(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f3, floatRef.f175966b, floatRef2.f175966b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final ClosedFloatingPointRange m10065i(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2) {
        return SliderKt.m10030C(floatRef.f175966b, floatRef2.f175966b, closedFloatingPointRange2, ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: renamed from: f */
    public final void m10066f(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, int i3) {
        int i4;
        if ((i3 & 6) == 0) {
            i4 = i3 | (composer.mo14935p(boxWithConstraintsScope) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i4 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(652589923, i4, -1, "androidx.compose.material.RangeSlider.<anonymous> (Slider.kt:320)");
        }
        boolean z2 = composer.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
        float fM23518l = Constraints.m23518l(boxWithConstraintsScope.mo5097d());
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        floatRef.f175966b = fM23518l - density.mo4383D1(SliderKt.m10060z());
        floatRef2.f175966b = density.mo4383D1(SliderKt.m10060z());
        ClosedFloatingPointRange closedFloatingPointRange = this.f14089h;
        ClosedFloatingPointRange closedFloatingPointRange2 = this.f14088g;
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = PrimitiveSnapshotStateKt.m15370a(m10064g(closedFloatingPointRange2, floatRef2, floatRef, ((Number) closedFloatingPointRange.getStart()).floatValue()));
            composer.mo14902E(objMo14909L);
        }
        final MutableFloatState mutableFloatState = (MutableFloatState) objMo14909L;
        ClosedFloatingPointRange closedFloatingPointRange3 = this.f14089h;
        ClosedFloatingPointRange closedFloatingPointRange4 = this.f14088g;
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = PrimitiveSnapshotStateKt.m15370a(m10064g(closedFloatingPointRange4, floatRef2, floatRef, ((Number) closedFloatingPointRange3.getEndInclusive()).floatValue()));
            composer.mo14902E(objMo14909L2);
        }
        final MutableFloatState mutableFloatState2 = (MutableFloatState) objMo14909L2;
        boolean zMo14935p = composer.mo14935p(this.f14088g) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b);
        ClosedFloatingPointRange closedFloatingPointRange5 = this.f14088g;
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14935p || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new SliderKt$RangeSlider$2$2$1(closedFloatingPointRange5, floatRef2, floatRef);
            composer.mo14902E(objMo14909L3);
        }
        SliderKt.m10035a((Function1) ((KFunction) objMo14909L3), this.f14088g, RangesKt.m151901b(floatRef2.f175966b, floatRef.f175966b), mutableFloatState, ((Number) this.f14089h.getStart()).floatValue(), composer, 3072);
        boolean zMo14935p2 = composer.mo14935p(this.f14088g) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b);
        ClosedFloatingPointRange closedFloatingPointRange6 = this.f14088g;
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14935p2 || objMo14909L4 == companion.m14946a()) {
            objMo14909L4 = new SliderKt$RangeSlider$2$3$1(closedFloatingPointRange6, floatRef2, floatRef);
            composer.mo14902E(objMo14909L4);
        }
        SliderKt.m10035a((Function1) ((KFunction) objMo14909L4), this.f14088g, RangesKt.m151901b(floatRef2.f175966b, floatRef.f175966b), mutableFloatState2, ((Number) this.f14089h.getEndInclusive()).floatValue(), composer, 3072);
        Object objMo14909L5 = composer.mo14909L();
        if (objMo14909L5 == companion.m14946a()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer));
            composer.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L5 = compositionScopedCoroutineScopeCanceller;
        }
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L5).getCoroutineScope();
        boolean zMo14911N = composer.mo14911N(this.f14090i) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b) | composer.mo14935p(this.f14091j) | composer.mo14911N(coroutineScope) | composer.mo14935p(this.f14092k) | composer.mo14935p(this.f14088g);
        final List list = this.f14090i;
        final Function0 function0 = this.f14091j;
        final State state = this.f14092k;
        final ClosedFloatingPointRange closedFloatingPointRange7 = this.f14088g;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N || objMo14909L6 == companion.m14946a()) {
            objMo14909L6 = new Function1<Boolean, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1$1 */
                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1$1", m151441f = "Slider.kt", m151442l = {366}, m151443m = "invokeSuspend")
                static final class C10911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f14115l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ float f14116m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ float f14117n;

                    /* JADX INFO: renamed from: o */
                    final /* synthetic */ Function0 f14118o;

                    /* JADX INFO: renamed from: p */
                    final /* synthetic */ boolean f14119p;

                    /* JADX INFO: renamed from: q */
                    final /* synthetic */ MutableFloatState f14120q;

                    /* JADX INFO: renamed from: r */
                    final /* synthetic */ MutableFloatState f14121r;

                    /* JADX INFO: renamed from: s */
                    final /* synthetic */ State f14122s;

                    /* JADX INFO: renamed from: t */
                    final /* synthetic */ Ref.FloatRef f14123t;

                    /* JADX INFO: renamed from: u */
                    final /* synthetic */ Ref.FloatRef f14124u;

                    /* JADX INFO: renamed from: v */
                    final /* synthetic */ ClosedFloatingPointRange f14125v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C10911(float f3, float f4, Function0 function0, boolean z2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, State state, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange closedFloatingPointRange, Continuation continuation) {
                        super(2, continuation);
                        this.f14116m = f3;
                        this.f14117n = f4;
                        this.f14118o = function0;
                        this.f14119p = z2;
                        this.f14120q = mutableFloatState;
                        this.f14121r = mutableFloatState2;
                        this.f14122s = state;
                        this.f14123t = floatRef;
                        this.f14124u = floatRef2;
                        this.f14125v = closedFloatingPointRange;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C10911(this.f14116m, this.f14117n, this.f14118o, this.f14119p, this.f14120q, this.f14121r, this.f14122s, this.f14123t, this.f14124u, this.f14125v, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((C10911) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f14115l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            Animatable animatableM3200b = AnimatableKt.m3200b(this.f14116m, 0.0f, 2, null);
                            Float fM151436d = Boxing.m151436d(this.f14117n);
                            TweenSpec tweenSpec = SliderKt.f14076i;
                            Float fM151436d2 = Boxing.m151436d(0.0f);
                            final boolean z2 = this.f14119p;
                            final MutableFloatState mutableFloatState = this.f14120q;
                            final MutableFloatState mutableFloatState2 = this.f14121r;
                            final State state = this.f14122s;
                            final Ref.FloatRef floatRef = this.f14123t;
                            final Ref.FloatRef floatRef2 = this.f14124u;
                            final ClosedFloatingPointRange closedFloatingPointRange = this.f14125v;
                            Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material.SliderKt.RangeSlider.2.gestureEndAction.1.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10071b(Animatable animatable) {
                                    (z2 ? mutableFloatState : mutableFloatState2).mo15325o(((Number) animatable.m3192m()).floatValue());
                                    ((Function1) state.getValue()).invoke(SliderKt$RangeSlider$2.m10065i(floatRef, floatRef2, closedFloatingPointRange, RangesKt.m151901b(mutableFloatState.mo15227c(), mutableFloatState2.mo15227c())));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m10071b((Animatable) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            this.f14115l = 1;
                            if (animatableM3200b.m3187e(fM151436d, tweenSpec, fM151436d2, function1, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                        Function0 function0 = this.f14118o;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return Unit.f175455a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10070b(boolean z3) {
                    float fMo15227c = (z3 ? mutableFloatState : mutableFloatState2).mo15227c();
                    float fM10033F = SliderKt.m10033F(fMo15227c, list, floatRef2.f175966b, floatRef.f175966b);
                    if (fMo15227c != fM10033F) {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10911(fMo15227c, fM10033F, function0, z3, mutableFloatState, mutableFloatState2, state, floatRef2, floatRef, closedFloatingPointRange7, null), 3, null);
                        return;
                    }
                    Function0 function1 = function0;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m10070b(((Boolean) obj).booleanValue());
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        State stateM15832o = SnapshotStateKt.m15832o((Function1) objMo14909L6, composer, 0);
        boolean zMo14935p3 = composer.mo14935p(this.f14088g) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b) | composer.mo14935p(this.f14089h) | composer.mo14935p(this.f14092k);
        final ClosedFloatingPointRange closedFloatingPointRange8 = this.f14089h;
        final State state2 = this.f14092k;
        final ClosedFloatingPointRange closedFloatingPointRange9 = this.f14088g;
        Object objMo14909L7 = composer.mo14909L();
        if (zMo14935p3 || objMo14909L7 == companion.m14946a()) {
            objMo14909L7 = new Function2<Boolean, Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$onDrag$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10072b(boolean z3, float f3) {
                    ClosedFloatingPointRange closedFloatingPointRangeB;
                    if (z3) {
                        MutableFloatState mutableFloatState3 = mutableFloatState;
                        mutableFloatState3.mo15325o(mutableFloatState3.mo15227c() + f3);
                        mutableFloatState2.mo15325o(SliderKt$RangeSlider$2.m10064g(closedFloatingPointRange9, floatRef2, floatRef, ((Number) closedFloatingPointRange8.getEndInclusive()).floatValue()));
                        float fMo15227c = mutableFloatState2.mo15227c();
                        closedFloatingPointRangeB = RangesKt.m151901b(RangesKt.m151911l(mutableFloatState.mo15227c(), floatRef2.f175966b, fMo15227c), fMo15227c);
                    } else {
                        MutableFloatState mutableFloatState4 = mutableFloatState2;
                        mutableFloatState4.mo15325o(mutableFloatState4.mo15227c() + f3);
                        mutableFloatState.mo15325o(SliderKt$RangeSlider$2.m10064g(closedFloatingPointRange9, floatRef2, floatRef, ((Number) closedFloatingPointRange8.getStart()).floatValue()));
                        float fMo15227c2 = mutableFloatState.mo15227c();
                        closedFloatingPointRangeB = RangesKt.m151901b(fMo15227c2, RangesKt.m151911l(mutableFloatState2.mo15227c(), fMo15227c2, floatRef.f175966b));
                    }
                    ((Function1) state2.getValue()).invoke(SliderKt$RangeSlider$2.m10065i(floatRef2, floatRef, closedFloatingPointRange9, closedFloatingPointRangeB));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10072b(((Boolean) obj).booleanValue(), ((Number) obj2).floatValue());
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L7);
        }
        State stateM15832o2 = SnapshotStateKt.m15832o((Function2) objMo14909L7, composer, 0);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM10028A = SliderKt.m10028A(companion2, this.f14093l, this.f14094m, mutableFloatState, mutableFloatState2, this.f14095n, z2, fM23518l, this.f14088g, stateM15832o, stateM15832o2);
        final float fL = RangesKt.m151911l(((Number) this.f14089h.getStart()).floatValue(), ((Number) this.f14088g.getStart()).floatValue(), ((Number) this.f14089h.getEndInclusive()).floatValue());
        final float fL2 = RangesKt.m151911l(((Number) this.f14089h.getEndInclusive()).floatValue(), ((Number) this.f14089h.getStart()).floatValue(), ((Number) this.f14088g.getEndInclusive()).floatValue());
        float fM10059y = SliderKt.m10059y(((Number) this.f14088g.getStart()).floatValue(), ((Number) this.f14088g.getEndInclusive()).floatValue(), fL);
        float fM10059y2 = SliderKt.m10059y(((Number) this.f14088g.getStart()).floatValue(), ((Number) this.f14088g.getEndInclusive()).floatValue(), fL2);
        int iFloor = (int) Math.floor(this.f14096o * fM10059y2);
        int iFloor2 = (int) Math.floor(this.f14096o * (1.0f - fM10059y));
        boolean z3 = this.f14095n;
        boolean zMo14935p4 = composer.mo14935p(this.f14092k) | composer.mo14939t(fL2);
        final State state3 = this.f14092k;
        Object objMo14909L8 = composer.mo14909L();
        if (zMo14935p4 || objMo14909L8 == companion.m14946a()) {
            objMo14909L8 = new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$startThumbSemantics$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10073b(float f3) {
                    ((Function1) state3.getValue()).invoke(RangesKt.m151901b(f3, fL2));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m10073b(((Number) obj).floatValue());
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L8);
        }
        Modifier modifierM10031D = SliderKt.m10031D(companion2, fL, z3, (Function1) objMo14909L8, this.f14091j, RangesKt.m151901b(((Number) this.f14088g.getStart()).floatValue(), fL2), iFloor);
        boolean z4 = this.f14095n;
        boolean zMo14935p5 = composer.mo14935p(this.f14092k) | composer.mo14939t(fL);
        final State state4 = this.f14092k;
        Object objMo14909L9 = composer.mo14909L();
        if (zMo14935p5 || objMo14909L9 == companion.m14946a()) {
            objMo14909L9 = new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$RangeSlider$2$endThumbSemantics$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10069b(float f3) {
                    ((Function1) state4.getValue()).invoke(RangesKt.m151901b(fL, f3));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m10069b(((Number) obj).floatValue());
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L9);
        }
        SliderKt.m10037c(this.f14095n, fM10059y, fM10059y2, this.f14090i, this.f14097p, floatRef.f175966b - floatRef2.f175966b, this.f14093l, this.f14094m, modifierM10028A, modifierM10031D, SliderKt.m10031D(companion2, fL2, z4, (Function1) objMo14909L9, this.f14091j, RangesKt.m151901b(fL, ((Number) this.f14088g.getEndInclusive()).floatValue()), iFloor2), composer, 14155776, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m10066f((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
