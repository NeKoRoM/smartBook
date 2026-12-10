package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.material3.internal.ElevationKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.C1840Dp;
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
@DebugMetadata(m151440c = "androidx.compose.material3.CardElevation$animateElevation$2$1", m151441f = "Card.kt", m151442l = {731, 741}, m151443m = "invokeSuspend")
final class CardElevation$animateElevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f16470l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f16471m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f16472n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f16473o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CardElevation f16474p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Interaction f16475q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CardElevation$animateElevation$2$1(Animatable animatable, float f3, boolean z2, CardElevation cardElevation, Interaction interaction, Continuation continuation) {
        super(2, continuation);
        this.f16471m = animatable;
        this.f16472n = f3;
        this.f16473o = z2;
        this.f16474p = cardElevation;
        this.f16475q = interaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardElevation$animateElevation$2$1(this.f16471m, this.f16472n, this.f16473o, this.f16474p, this.f16475q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CardElevation$animateElevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f16470l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (!C1840Dp.m23555j(((C1840Dp) this.f16471m.m3190k()).getValue(), this.f16472n)) {
                if (this.f16473o) {
                    float value = ((C1840Dp) this.f16471m.m3190k()).getValue();
                    Interaction start = null;
                    if (C1840Dp.m23555j(value, this.f16474p.pressedElevation)) {
                        start = new PressInteraction.Press(Offset.INSTANCE.m17474c(), null);
                    } else if (C1840Dp.m23555j(value, this.f16474p.hoveredElevation)) {
                        start = new HoverInteraction.Enter();
                    } else if (C1840Dp.m23555j(value, this.f16474p.focusedElevation)) {
                        start = new FocusInteraction.Focus();
                    } else if (C1840Dp.m23555j(value, this.f16474p.draggedElevation)) {
                        start = new DragInteraction.Start();
                    }
                    Animatable animatable = this.f16471m;
                    float f3 = this.f16472n;
                    Interaction interaction = this.f16475q;
                    this.f16470l = 2;
                    if (ElevationKt.m13796d(animatable, f3, start, interaction, this) == objF) {
                        return objF;
                    }
                } else {
                    Animatable animatable2 = this.f16471m;
                    C1840Dp c1840DpM23551d = C1840Dp.m23551d(this.f16472n);
                    this.f16470l = 1;
                    if (animatable2.m3196t(c1840DpM23551d, this) == objF) {
                        return objF;
                    }
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
