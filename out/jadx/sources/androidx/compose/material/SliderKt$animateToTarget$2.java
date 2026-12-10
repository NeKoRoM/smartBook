package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.gestures.DragScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/DragScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SliderKt$animateToTarget$2", m151441f = "Slider.kt", m151442l = {964}, m151443m = "invokeSuspend")
final class SliderKt$animateToTarget$2 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14249l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f14250m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f14251n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f14252o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ float f14253p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$animateToTarget$2(float f3, float f4, float f5, Continuation continuation) {
        super(2, continuation);
        this.f14251n = f3;
        this.f14252o = f4;
        this.f14253p = f5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SliderKt$animateToTarget$2 sliderKt$animateToTarget$2 = new SliderKt$animateToTarget$2(this.f14251n, this.f14252o, this.f14253p, continuation);
        sliderKt$animateToTarget$2.f14250m = obj;
        return sliderKt$animateToTarget$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(DragScope dragScope, Continuation continuation) {
        return ((SliderKt$animateToTarget$2) create(dragScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f14249l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final DragScope dragScope = (DragScope) this.f14250m;
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            float f3 = this.f14251n;
            floatRef.f175966b = f3;
            Animatable animatableM3200b = AnimatableKt.m3200b(f3, 0.0f, 2, null);
            Float fM151436d = Boxing.m151436d(this.f14252o);
            TweenSpec tweenSpec = SliderKt.f14076i;
            Float fM151436d2 = Boxing.m151436d(this.f14253p);
            Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.material.SliderKt$animateToTarget$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m10094b(Animatable animatable) {
                    dragScope.mo4554a(((Number) animatable.m3192m()).floatValue() - floatRef.f175966b);
                    floatRef.f175966b = ((Number) animatable.m3192m()).floatValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m10094b((Animatable) obj2);
                    return Unit.f175455a;
                }
            };
            this.f14249l = 1;
            if (animatableM3200b.m3187e(fM151436d, tweenSpec, fM151436d2, function1, this) == objF) {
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
