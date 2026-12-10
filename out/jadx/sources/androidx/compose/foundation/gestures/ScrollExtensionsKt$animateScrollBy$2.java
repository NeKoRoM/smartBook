package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", m151441f = "ScrollExtensions.kt", m151442l = {41}, m151443m = "invokeSuspend")
final class ScrollExtensionsKt$animateScrollBy$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6761l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6762m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f6763n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AnimationSpec f6764o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Ref.FloatRef f6765p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollExtensionsKt$animateScrollBy$2(float f3, AnimationSpec animationSpec, Ref.FloatRef floatRef, Continuation continuation) {
        super(2, continuation);
        this.f6763n = f3;
        this.f6764o = animationSpec;
        this.f6765p = floatRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollExtensionsKt$animateScrollBy$2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(this.f6763n, this.f6764o, this.f6765p, continuation);
        scrollExtensionsKt$animateScrollBy$2.f6762m = obj;
        return scrollExtensionsKt$animateScrollBy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ScrollScope scrollScope, Continuation continuation) {
        return ((ScrollExtensionsKt$animateScrollBy$2) create(scrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6761l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ScrollScope scrollScope = (ScrollScope) this.f6762m;
            float f3 = this.f6763n;
            AnimationSpec animationSpec = this.f6764o;
            final Ref.FloatRef floatRef = this.f6765p;
            Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4717b(float f4, float f5) {
                    Ref.FloatRef floatRef2 = floatRef;
                    float f6 = floatRef2.f175966b;
                    floatRef2.f175966b = f6 + scrollScope.mo4568a(f4 - f6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m4717b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                    return Unit.f175455a;
                }
            };
            this.f6761l = 1;
            if (SuspendAnimationKt.m3550e(0.0f, f3, 0.0f, animationSpec, function2, this, 4, null) == objF) {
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
