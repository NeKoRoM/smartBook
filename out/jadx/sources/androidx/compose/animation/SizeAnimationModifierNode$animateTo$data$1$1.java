package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationEndReason;
import androidx.compose.animation.core.AnimationResult;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.p005ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", m151441f = "AnimationModifier.kt", m151442l = {227}, m151443m = "invokeSuspend")
final class SizeAnimationModifierNode$animateTo$data$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f4725l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SizeAnimationModifierNode.AnimData f4726m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f4727n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SizeAnimationModifierNode f4728o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SizeAnimationModifierNode$animateTo$data$1$1(SizeAnimationModifierNode.AnimData animData, long j3, SizeAnimationModifierNode sizeAnimationModifierNode, Continuation continuation) {
        super(2, continuation);
        this.f4726m = animData;
        this.f4727n = j3;
        this.f4728o = sizeAnimationModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SizeAnimationModifierNode$animateTo$data$1$1(this.f4726m, this.f4727n, this.f4728o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SizeAnimationModifierNode$animateTo$data$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function2 function2M3137v2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f4725l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Animatable animatableM3142a = this.f4726m.getAnim();
            IntSize intSizeM23632b = IntSize.m23632b(this.f4727n);
            AnimationSpec animationSpecM3136u2 = this.f4728o.getAnimationSpec();
            this.f4725l = 1;
            obj = Animatable.m3181f(animatableM3142a, intSizeM23632b, animationSpecM3136u2, null, null, this, 12, null);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        AnimationResult animationResult = (AnimationResult) obj;
        if (animationResult.getEndReason() == AnimationEndReason.Finished && (function2M3137v2 = this.f4728o.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String()) != null) {
            function2M3137v2.invoke(IntSize.m23632b(this.f4726m.getStartSize()), animationResult.getEndState().getValue());
        }
        return Unit.f175455a;
    }
}
