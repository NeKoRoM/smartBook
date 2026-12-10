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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", m151441f = "LazyLayoutItemAnimation.kt", m151442l = {216}, m151443m = "invokeSuspend")
final class LazyLayoutItemAnimation$animateDisappearance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f8628l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LazyLayoutItemAnimation f8629m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FiniteAnimationSpec f8630n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ GraphicsLayer f8631o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutItemAnimation$animateDisappearance$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
        super(2, continuation);
        this.f8629m = lazyLayoutItemAnimation;
        this.f8630n = finiteAnimationSpec;
        this.f8631o = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animateDisappearance$1(this.f8629m, this.f8630n, this.f8631o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LazyLayoutItemAnimation$animateDisappearance$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f8628l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f8629m.visibilityAnimation;
                Float fM151436d = Boxing.m151436d(0.0f);
                FiniteAnimationSpec finiteAnimationSpec = this.f8630n;
                final GraphicsLayer graphicsLayer = this.f8631o;
                final LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f8629m;
                Function1<Animatable<Float, AnimationVector1D>, Unit> function1 = new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m6205b(Animatable animatable2) {
                        graphicsLayer.m18557G(((Number) animatable2.m3192m()).floatValue());
                        lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m6205b((Animatable) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f8628l = 1;
                if (Animatable.m3181f(animatable, fM151436d, finiteAnimationSpec, null, function1, this, 4, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f8629m.m6167A(true);
            this.f8629m.m6168B(false);
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f8629m.m6168B(false);
            throw th;
        }
    }
}
