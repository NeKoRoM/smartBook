package androidx.compose.material;

import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "", "f", "(Landroidx/compose/foundation/layout/BoxWithConstraintsScope;Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SliderKt$Slider$2 extends Lambda implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ClosedFloatingPointRange f14167g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f14168h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ List f14169i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f14170j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ MutableInteractionSource f14171k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ boolean f14172l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SliderColors f14173m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ State f14174n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$Slider$2(ClosedFloatingPointRange closedFloatingPointRange, float f3, List list, Function0 function0, MutableInteractionSource mutableInteractionSource, boolean z2, SliderColors sliderColors, State state) {
        super(3);
        this.f14167g = closedFloatingPointRange;
        this.f14168h = f3;
        this.f14169i = list;
        this.f14170j = function0;
        this.f14171k = mutableInteractionSource;
        this.f14172l = z2;
        this.f14173m = sliderColors;
        this.f14174n = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m10080g(ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f3) {
        return SliderKt.m10029B(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f3, floatRef.f175966b, floatRef2.f175966b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final float m10081i(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange closedFloatingPointRange, float f3) {
        return SliderKt.m10029B(floatRef.f175966b, floatRef2.f175966b, f3, ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: renamed from: f */
    public final void m10082f(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, int i3) {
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
            ComposerKt.m15078S(2085116814, i4, -1, "androidx.compose.material.Slider.<anonymous> (Slider.kt:181)");
        }
        boolean z2 = composer.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
        float fM23518l = Constraints.m23518l(boxWithConstraintsScope.mo5097d());
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        floatRef.f175966b = Math.max(fM23518l - density.mo4383D1(SliderKt.m10060z()), 0.0f);
        floatRef2.f175966b = Math.min(density.mo4383D1(SliderKt.m10060z()), floatRef.f175966b);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer));
            composer.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L = compositionScopedCoroutineScopeCanceller;
        }
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
        float f3 = this.f14168h;
        ClosedFloatingPointRange closedFloatingPointRange = this.f14167g;
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = PrimitiveSnapshotStateKt.m15370a(m10080g(closedFloatingPointRange, floatRef2, floatRef, f3));
            composer.mo14902E(objMo14909L2);
        }
        final MutableFloatState mutableFloatState = (MutableFloatState) objMo14909L2;
        Object objMo14909L3 = composer.mo14909L();
        if (objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = PrimitiveSnapshotStateKt.m15370a(0.0f);
            composer.mo14902E(objMo14909L3);
        }
        final MutableFloatState mutableFloatState2 = (MutableFloatState) objMo14909L3;
        boolean zMo14939t = composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b) | composer.mo14935p(this.f14167g);
        final State state = this.f14174n;
        final ClosedFloatingPointRange closedFloatingPointRange2 = this.f14167g;
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14939t || objMo14909L4 == companion.m14946a()) {
            Object sliderDraggableState = new SliderDraggableState(new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$2$draggableState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10085b(float f4) {
                    MutableFloatState mutableFloatState3 = mutableFloatState;
                    mutableFloatState3.mo15325o(mutableFloatState3.mo15227c() + f4 + mutableFloatState2.mo15227c());
                    mutableFloatState2.mo15325o(0.0f);
                    ((Function1) state.getValue()).invoke(Float.valueOf(SliderKt$Slider$2.m10081i(floatRef2, floatRef, closedFloatingPointRange2, RangesKt.m151911l(mutableFloatState.mo15227c(), floatRef2.f175966b, floatRef.f175966b))));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m10085b(((Number) obj).floatValue());
                    return Unit.f175455a;
                }
            });
            composer.mo14902E(sliderDraggableState);
            objMo14909L4 = sliderDraggableState;
        }
        final SliderDraggableState sliderDraggableState2 = (SliderDraggableState) objMo14909L4;
        boolean zMo14935p = composer.mo14935p(this.f14167g) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b);
        ClosedFloatingPointRange closedFloatingPointRange3 = this.f14167g;
        Object objMo14909L5 = composer.mo14909L();
        if (zMo14935p || objMo14909L5 == companion.m14946a()) {
            objMo14909L5 = new SliderKt$Slider$2$2$1(closedFloatingPointRange3, floatRef2, floatRef);
            composer.mo14902E(objMo14909L5);
        }
        SliderKt.m10035a((Function1) ((KFunction) objMo14909L5), this.f14167g, RangesKt.m151901b(floatRef2.f175966b, floatRef.f175966b), mutableFloatState, this.f14168h, composer, 3072);
        boolean zMo14911N = composer.mo14911N(this.f14169i) | composer.mo14939t(floatRef2.f175966b) | composer.mo14939t(floatRef.f175966b) | composer.mo14911N(coroutineScope) | composer.mo14911N(sliderDraggableState2) | composer.mo14935p(this.f14170j);
        final List list = this.f14169i;
        final Function0 function0 = this.f14170j;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N || objMo14909L6 == companion.m14946a()) {
            objMo14909L6 = new Function1<Float, Unit>() { // from class: androidx.compose.material.SliderKt$Slider$2$gestureEndAction$1$1

                /* JADX INFO: renamed from: androidx.compose.material.SliderKt$Slider$2$gestureEndAction$1$1$1 */
                /* JADX INFO: loaded from: classes13.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SliderKt$Slider$2$gestureEndAction$1$1$1", m151441f = "Slider.kt", m151442l = {218}, m151443m = "invokeSuspend")
                static final class C10921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f14194l;

                    /* JADX INFO: renamed from: m */
                    final /* synthetic */ SliderDraggableState f14195m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ float f14196n;

                    /* JADX INFO: renamed from: o */
                    final /* synthetic */ float f14197o;

                    /* JADX INFO: renamed from: p */
                    final /* synthetic */ float f14198p;

                    /* JADX INFO: renamed from: q */
                    final /* synthetic */ Function0 f14199q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C10921(SliderDraggableState sliderDraggableState, float f3, float f4, float f5, Function0 function0, Continuation continuation) {
                        super(2, continuation);
                        this.f14195m = sliderDraggableState;
                        this.f14196n = f3;
                        this.f14197o = f4;
                        this.f14198p = f5;
                        this.f14199q = function0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C10921(this.f14195m, this.f14196n, this.f14197o, this.f14198p, this.f14199q, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((C10921) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f14194l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            SliderDraggableState sliderDraggableState = this.f14195m;
                            float f3 = this.f14196n;
                            float f4 = this.f14197o;
                            float f5 = this.f14198p;
                            this.f14194l = 1;
                            if (SliderKt.m10057w(sliderDraggableState, f3, f4, f5, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                        Function0 function0 = this.f14199q;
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
                public final void m10086b(float f4) {
                    Function0 function1;
                    float fMo15227c = mutableFloatState.mo15227c();
                    float fM10033F = SliderKt.m10033F(fMo15227c, list, floatRef2.f175966b, floatRef.f175966b);
                    if (fMo15227c != fM10033F) {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10921(sliderDraggableState2, fMo15227c, fM10033F, f4, function0, null), 3, null);
                    } else {
                        if (sliderDraggableState2.m10027g() || (function1 = function0) == null) {
                            return;
                        }
                        function1.invoke();
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m10086b(((Number) obj).floatValue());
                    return Unit.f175455a;
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        State stateM15832o = SnapshotStateKt.m15832o((Function1) objMo14909L6, composer, 0);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM10032E = SliderKt.m10032E(companion2, sliderDraggableState2, this.f14171k, fM23518l, z2, mutableFloatState, stateM15832o, mutableFloatState2, this.f14172l);
        Orientation orientation = Orientation.Horizontal;
        boolean zM10027g = sliderDraggableState2.m10027g();
        boolean z3 = this.f14172l;
        MutableInteractionSource mutableInteractionSource = this.f14171k;
        boolean zMo14935p2 = composer.mo14935p(stateM15832o);
        Object objMo14909L7 = composer.mo14909L();
        if (zMo14935p2 || objMo14909L7 == companion.m14946a()) {
            objMo14909L7 = new SliderKt$Slider$2$drag$1$1(stateM15832o, null);
            composer.mo14902E(objMo14909L7);
        }
        SliderKt.m10039e(this.f14172l, SliderKt.m10059y(((Number) this.f14167g.getStart()).floatValue(), ((Number) this.f14167g.getEndInclusive()).floatValue(), RangesKt.m151911l(this.f14168h, ((Number) this.f14167g.getStart()).floatValue(), ((Number) this.f14167g.getEndInclusive()).floatValue())), this.f14169i, this.f14173m, floatRef.f175966b - floatRef2.f175966b, this.f14171k, modifierM10032E.mo2732j0(DraggableKt.m4678g(companion2, sliderDraggableState2, orientation, (32 & 4) != 0 ? true : z3, (32 & 8) != 0 ? null : mutableInteractionSource, (32 & 16) != 0 ? false : zM10027g, (32 & 32) != 0 ? DraggableKt.f6700a : null, (32 & 64) != 0 ? DraggableKt.f6701b : (Function3) objMo14909L7, (32 & 128) != 0 ? false : z2)), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m10082f((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
