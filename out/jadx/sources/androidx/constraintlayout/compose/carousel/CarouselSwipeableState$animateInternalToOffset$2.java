package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragScope;
import com.google.android.gms.ads.RequestConfiguration;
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
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/DragScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateInternalToOffset$2", m151441f = "CarouselSwipeable.kt", m151442l = {209}, m151443m = "invokeSuspend")
final class CarouselSwipeableState$animateInternalToOffset$2 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f31734l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f31735m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CarouselSwipeableState f31736n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f31737o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnimationSpec f31738p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarouselSwipeableState$animateInternalToOffset$2(CarouselSwipeableState carouselSwipeableState, float f3, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.f31736n = carouselSwipeableState;
        this.f31737o = f3;
        this.f31738p = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CarouselSwipeableState$animateInternalToOffset$2 carouselSwipeableState$animateInternalToOffset$2 = new CarouselSwipeableState$animateInternalToOffset$2(this.f31736n, this.f31737o, this.f31738p, continuation);
        carouselSwipeableState$animateInternalToOffset$2.f31735m = obj;
        return carouselSwipeableState$animateInternalToOffset$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(DragScope dragScope, Continuation continuation) {
        return ((CarouselSwipeableState$animateInternalToOffset$2) create(dragScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f31734l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final DragScope dragScope = (DragScope) this.f31735m;
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.f175966b = this.f31736n.absoluteOffset.mo15227c();
                this.f31736n.animationTarget.setValue(Boxing.m151436d(this.f31737o));
                this.f31736n.m24307C(true);
                Animatable animatableM3200b = AnimatableKt.m3200b(floatRef.f175966b, 0.0f, 2, null);
                Float fM151436d = Boxing.m151436d(this.f31737o);
                AnimationSpec animationSpec = this.f31738p;
                Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateInternalToOffset$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24347b(Animatable animatable) {
                        dragScope.mo4554a(((Number) animatable.m3192m()).floatValue() - floatRef.f175966b);
                        floatRef.f175966b = ((Number) animatable.m3192m()).floatValue();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m24347b((Animatable) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f31734l = 1;
                if (Animatable.m3181f(animatableM3200b, fM151436d, animationSpec, null, function1, this, 4, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f31736n.animationTarget.setValue(null);
            this.f31736n.m24307C(false);
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f31736n.animationTarget.setValue(null);
            this.f31736n.m24307C(false);
            throw th;
        }
    }
}
