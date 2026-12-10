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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", m151441f = "Chip.kt", m151442l = {2380, 2382}, m151443m = "invokeSuspend")
final class SelectableChipElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f20146l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f20147m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f20148n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f20149o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Interaction f20150p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutableState f20151q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectableChipElevation$animateElevation$2$1(Animatable animatable, float f3, boolean z2, Interaction interaction, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.f20147m = animatable;
        this.f20148n = f3;
        this.f20149o = z2;
        this.f20150p = interaction;
        this.f20151q = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectableChipElevation$animateElevation$2$1(this.f20147m, this.f20148n, this.f20149o, this.f20150p, this.f20151q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SelectableChipElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f20146l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (!C1840Dp.m23555j(((C1840Dp) this.f20147m.m3190k()).getValue(), this.f20148n)) {
                if (this.f20149o) {
                    Interaction interactionM12664d = SelectableChipElevation.m12664d(this.f20151q);
                    Animatable animatable = this.f20147m;
                    float f3 = this.f20148n;
                    Interaction interaction = this.f20150p;
                    this.f20146l = 2;
                    if (ElevationKt.m13796d(animatable, f3, interactionM12664d, interaction, this) == objF) {
                        return objF;
                    }
                } else {
                    Animatable animatable2 = this.f20147m;
                    C1840Dp c1840DpM23551d = C1840Dp.m23551d(this.f20148n);
                    this.f20146l = 1;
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
        SelectableChipElevation.m12665e(this.f20151q, this.f20150p);
        return Unit.f175455a;
    }
}
