package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", m151441f = "Button.kt", m151442l = {556, 564}, m151443m = "invokeSuspend")
final class DefaultButtonElevation$elevation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f12847l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f12848m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f12849n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f12850o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DefaultButtonElevation f12851p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Interaction f12852q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultButtonElevation$elevation$2$1(Animatable animatable, float f3, boolean z2, DefaultButtonElevation defaultButtonElevation, Interaction interaction, Continuation continuation) {
        super(2, continuation);
        this.f12848m = animatable;
        this.f12849n = f3;
        this.f12850o = z2;
        this.f12851p = defaultButtonElevation;
        this.f12852q = interaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultButtonElevation$elevation$2$1(this.f12848m, this.f12849n, this.f12850o, this.f12851p, this.f12852q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultButtonElevation$elevation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f12847l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (!C1840Dp.m23555j(((C1840Dp) this.f12848m.m3190k()).getValue(), this.f12849n)) {
                if (this.f12850o) {
                    float value = ((C1840Dp) this.f12848m.m3190k()).getValue();
                    Interaction focus = null;
                    if (C1840Dp.m23555j(value, this.f12851p.pressedElevation)) {
                        focus = new PressInteraction.Press(Offset.INSTANCE.m17474c(), null);
                    } else if (C1840Dp.m23555j(value, this.f12851p.hoveredElevation)) {
                        focus = new HoverInteraction.Enter();
                    } else if (C1840Dp.m23555j(value, this.f12851p.focusedElevation)) {
                        focus = new FocusInteraction.Focus();
                    }
                    Animatable animatable = this.f12848m;
                    float f3 = this.f12849n;
                    Interaction interaction = this.f12852q;
                    this.f12847l = 2;
                    if (ElevationKt.m9634d(animatable, f3, focus, interaction, this) == objF) {
                        return objF;
                    }
                } else {
                    Animatable animatable2 = this.f12848m;
                    C1840Dp c1840DpM23551d = C1840Dp.m23551d(this.f12849n);
                    this.f12847l = 1;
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
