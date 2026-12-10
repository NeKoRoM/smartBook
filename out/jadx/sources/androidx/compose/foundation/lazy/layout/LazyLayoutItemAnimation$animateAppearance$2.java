package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", m151441f = "LazyLayoutItemAnimation.kt", m151442l = {195, 197}, m151443m = "invokeSuspend")
final class LazyLayoutItemAnimation$animateAppearance$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f8621l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f8622m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LazyLayoutItemAnimation f8623n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FiniteAnimationSpec f8624o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ GraphicsLayer f8625p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutItemAnimation$animateAppearance$2(boolean z2, LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
        super(2, continuation);
        this.f8622m = z2;
        this.f8623n = lazyLayoutItemAnimation;
        this.f8624o = finiteAnimationSpec;
        this.f8625p = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animateAppearance$2(this.f8622m, this.f8623n, this.f8624o, this.f8625p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LazyLayoutItemAnimation$animateAppearance$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f8621l;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f8623n.m6181z(false);
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            if (this.f8622m) {
                Animatable animatable = this.f8623n.visibilityAnimation;
                Float fM151436d = Boxing.m151436d(0.0f);
                this.f8621l = 1;
                if (animatable.m3196t(fM151436d, this) == objF) {
                    return objF;
                }
            }
            Animatable animatable2 = this.f8623n.visibilityAnimation;
            Float fM151436d2 = Boxing.m151436d(1.0f);
            FiniteAnimationSpec finiteAnimationSpec = this.f8624o;
            final GraphicsLayer graphicsLayer = this.f8625p;
            final LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f8623n;
            Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m6204b(Animatable animatable3) {
                    graphicsLayer.m18557G(((Number) animatable3.m3192m()).floatValue());
                    lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m6204b((Animatable) obj2);
                    return Unit.f175455a;
                }
            };
            this.f8621l = 2;
            if (Animatable.m3181f(animatable2, fM151436d2, finiteAnimationSpec, null, function1, this, 4, null) == objF) {
                return objF;
            }
            this.f8623n.m6181z(false);
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f8623n.m6181z(false);
            throw th;
        }
    }
}
