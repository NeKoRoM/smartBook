package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", m151441f = "TransformableState.kt", m151442l = {182}, m151443m = "invokeSuspend")
final class TransformableStateKt$animatePanBy$2 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f7049l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f7050m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.LongRef f7051n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f7052o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnimationSpec f7053p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformableStateKt$animatePanBy$2(Ref.LongRef longRef, long j3, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.f7051n = longRef;
        this.f7052o = j3;
        this.f7053p = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$animatePanBy$2 transformableStateKt$animatePanBy$2 = new TransformableStateKt$animatePanBy$2(this.f7051n, this.f7052o, this.f7053p, continuation);
        transformableStateKt$animatePanBy$2.f7050m = obj;
        return transformableStateKt$animatePanBy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(TransformScope transformScope, Continuation continuation) {
        return ((TransformableStateKt$animatePanBy$2) create(transformScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f7049l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final TransformScope transformScope = (TransformScope) this.f7050m;
            AnimationState animationState = new AnimationState(VectorConvertersKt.m3689b(Offset.INSTANCE), Offset.m17453d(this.f7051n.f175968b), null, 0L, 0L, false, 60, null);
            Offset offsetM17453d = Offset.m17453d(this.f7052o);
            AnimationSpec animationSpec = this.f7053p;
            final Ref.LongRef longRef = this.f7051n;
            Function1<AnimationScope<Offset, AnimationVector2D>, Unit> function1 = new Function1<AnimationScope<Offset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4850b(AnimationScope animationScope) {
                    AbstractC0653f.m4883a(transformScope, 0.0f, Offset.m17466q(((Offset) animationScope.m3235e()).getPackedValue(), longRef.f175968b), 0.0f, 5, null);
                    longRef.f175968b = ((Offset) animationScope.m3235e()).getPackedValue();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4850b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
            this.f7049l = 1;
            if (SuspendAnimationKt.m3556k(animationState, offsetM17453d, animationSpec, false, function1, this, 4, null) == objF) {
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
