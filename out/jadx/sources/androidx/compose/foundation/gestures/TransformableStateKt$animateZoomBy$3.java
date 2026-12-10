package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SuspendAnimationKt;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", m151441f = "TransformableState.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "invokeSuspend")
final class TransformableStateKt$animateZoomBy$3 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f7063l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f7064m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.FloatRef f7065n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f7066o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnimationSpec f7067p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformableStateKt$animateZoomBy$3(Ref.FloatRef floatRef, float f3, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.f7065n = floatRef;
        this.f7066o = f3;
        this.f7067p = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$animateZoomBy$3 transformableStateKt$animateZoomBy$3 = new TransformableStateKt$animateZoomBy$3(this.f7065n, this.f7066o, this.f7067p, continuation);
        transformableStateKt$animateZoomBy$3.f7064m = obj;
        return transformableStateKt$animateZoomBy$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(TransformScope transformScope, Continuation continuation) {
        return ((TransformableStateKt$animateZoomBy$3) create(transformScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f7063l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final TransformScope transformScope = (TransformScope) this.f7064m;
            AnimationState animationStateM3272c = AnimationStateKt.m3272c(this.f7065n.f175966b, 0.0f, 0L, 0L, false, 30, null);
            Float fM151436d = Boxing.m151436d(this.f7066o);
            AnimationSpec animationSpec = this.f7067p;
            final Ref.FloatRef floatRef = this.f7065n;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4854b(AnimationScope animationScope) {
                    AbstractC0653f.m4883a(transformScope, floatRef.f175966b == 0.0f ? 1.0f : ((Number) animationScope.m3235e()).floatValue() / floatRef.f175966b, 0L, 0.0f, 6, null);
                    floatRef.f175966b = ((Number) animationScope.m3235e()).floatValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4854b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
            this.f7063l = 1;
            if (SuspendAnimationKt.m3556k(animationStateM3272c, fM151436d, animationSpec, false, function1, this, 4, null) == objF) {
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
