package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.material3.internal.ElevationKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.ChipElevation$animateElevation$2$1", m151441f = "Chip.kt", m151442l = {2241, 2243}, m151443m = "invokeSuspend")
final class ChipElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f16614l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f16615m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f16616n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f16617o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Interaction f16618p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutableState f16619q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChipElevation$animateElevation$2$1(Animatable animatable, float f3, boolean z2, Interaction interaction, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.f16615m = animatable;
        this.f16616n = f3;
        this.f16617o = z2;
        this.f16618p = interaction;
        this.f16619q = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChipElevation$animateElevation$2$1(this.f16615m, this.f16616n, this.f16617o, this.f16618p, this.f16619q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChipElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f16614l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (!C1840Dp.m23555j(((C1840Dp) this.f16615m.m3190k()).getValue(), this.f16616n)) {
                if (this.f16617o) {
                    Interaction interactionM11064d = ChipElevation.m11064d(this.f16619q);
                    Animatable animatable = this.f16615m;
                    float f3 = this.f16616n;
                    Interaction interaction = this.f16618p;
                    this.f16614l = 2;
                    if (ElevationKt.m13796d(animatable, f3, interactionM11064d, interaction, this) == objF) {
                        return objF;
                    }
                } else {
                    Animatable animatable2 = this.f16615m;
                    C1840Dp c1840DpM23551d = C1840Dp.m23551d(this.f16616n);
                    this.f16614l = 1;
                    if (animatable2.m3196t(c1840DpM23551d, this) == objF) {
                        return objF;
                    }
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1 && i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ChipElevation.m11065e(this.f16619q, this.f16618p);
        return Unit.f175455a;
    }
}
