package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.material3.internal.ElevationKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\tH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086@ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u001c\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u001c\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/material3/FloatingActionButtonElevationAnimatable;", "", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/Interaction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/interaction/Interaction;)F", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "to", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/State;", "c", "()Landroidx/compose/runtime/State;", "a", "F", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "animatable", "Landroidx/compose/foundation/interaction/Interaction;", "lastTargetInteraction", "g", "targetInteraction", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class FloatingActionButtonElevationAnimatable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private float defaultElevation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private float pressedElevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float hoveredElevation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float focusedElevation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Animatable animatable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Interaction lastTargetInteraction;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Interaction targetInteraction;

    private FloatingActionButtonElevationAnimatable(float f3, float f4, float f5, float f6) {
        this.defaultElevation = f3;
        this.pressedElevation = f4;
        this.hoveredElevation = f5;
        this.focusedElevation = f6;
        this.animatable = new Animatable(C1840Dp.m23551d(this.defaultElevation), VectorConvertersKt.m3692e(C1840Dp.INSTANCE), null, null, 12, null);
    }

    public /* synthetic */ FloatingActionButtonElevationAnimatable(float f3, float f4, float f5, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: d */
    private final float m11807d(Interaction interaction) {
        if (interaction instanceof PressInteraction.Press) {
            return this.pressedElevation;
        }
        if (interaction instanceof HoverInteraction.Enter) {
            return this.hoveredElevation;
        }
        return interaction instanceof FocusInteraction.Focus ? this.focusedElevation : this.defaultElevation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m11808e(Continuation continuation) throws Throwable {
        FloatingActionButtonElevationAnimatable$snapElevation$1 floatingActionButtonElevationAnimatable$snapElevation$1;
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable;
        if (continuation instanceof FloatingActionButtonElevationAnimatable$snapElevation$1) {
            floatingActionButtonElevationAnimatable$snapElevation$1 = (FloatingActionButtonElevationAnimatable$snapElevation$1) continuation;
            int i3 = floatingActionButtonElevationAnimatable$snapElevation$1.f18091o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$snapElevation$1.f18091o = i3 - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuation);
            }
        } else {
            floatingActionButtonElevationAnimatable$snapElevation$1 = new FloatingActionButtonElevationAnimatable$snapElevation$1(this, continuation);
        }
        Object obj = floatingActionButtonElevationAnimatable$snapElevation$1.f18089m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = floatingActionButtonElevationAnimatable$snapElevation$1.f18091o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            float fM11807d = m11807d(this.targetInteraction);
            if (!C1840Dp.m23555j(((C1840Dp) this.animatable.m3190k()).getValue(), fM11807d)) {
                try {
                    Animatable animatable = this.animatable;
                    C1840Dp c1840DpM23551d = C1840Dp.m23551d(fM11807d);
                    floatingActionButtonElevationAnimatable$snapElevation$1.f18088l = this;
                    floatingActionButtonElevationAnimatable$snapElevation$1.f18091o = 1;
                    if (animatable.m3196t(c1840DpM23551d, floatingActionButtonElevationAnimatable$snapElevation$1) == objF) {
                        return objF;
                    }
                    floatingActionButtonElevationAnimatable = this;
                    floatingActionButtonElevationAnimatable.lastTargetInteraction = floatingActionButtonElevationAnimatable.targetInteraction;
                } catch (Throwable th) {
                    th = th;
                    floatingActionButtonElevationAnimatable = this;
                    floatingActionButtonElevationAnimatable.lastTargetInteraction = floatingActionButtonElevationAnimatable.targetInteraction;
                    throw th;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) floatingActionButtonElevationAnimatable$snapElevation$1.f18088l;
            try {
                ResultKt.m150695b(obj);
                floatingActionButtonElevationAnimatable.lastTargetInteraction = floatingActionButtonElevationAnimatable.targetInteraction;
            } catch (Throwable th2) {
                th = th2;
                floatingActionButtonElevationAnimatable.lastTargetInteraction = floatingActionButtonElevationAnimatable.targetInteraction;
                throw th;
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11809b(Interaction interaction, Continuation continuation) throws Throwable {
        FloatingActionButtonElevationAnimatable$animateElevation$1 floatingActionButtonElevationAnimatable$animateElevation$1;
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable;
        if (continuation instanceof FloatingActionButtonElevationAnimatable$animateElevation$1) {
            floatingActionButtonElevationAnimatable$animateElevation$1 = (FloatingActionButtonElevationAnimatable$animateElevation$1) continuation;
            int i3 = floatingActionButtonElevationAnimatable$animateElevation$1.f18087p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                floatingActionButtonElevationAnimatable$animateElevation$1.f18087p = i3 - Integer.MIN_VALUE;
            } else {
                floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuation);
            }
        } else {
            floatingActionButtonElevationAnimatable$animateElevation$1 = new FloatingActionButtonElevationAnimatable$animateElevation$1(this, continuation);
        }
        Object obj = floatingActionButtonElevationAnimatable$animateElevation$1.f18085n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = floatingActionButtonElevationAnimatable$animateElevation$1.f18087p;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interaction = (Interaction) floatingActionButtonElevationAnimatable$animateElevation$1.f18084m;
            floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) floatingActionButtonElevationAnimatable$animateElevation$1.f18083l;
            try {
                ResultKt.m150695b(obj);
                floatingActionButtonElevationAnimatable.lastTargetInteraction = interaction;
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                floatingActionButtonElevationAnimatable.lastTargetInteraction = interaction;
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        float fM11807d = m11807d(interaction);
        this.targetInteraction = interaction;
        try {
            if (!C1840Dp.m23555j(((C1840Dp) this.animatable.m3190k()).getValue(), fM11807d)) {
                Animatable animatable = this.animatable;
                Interaction interaction2 = this.lastTargetInteraction;
                floatingActionButtonElevationAnimatable$animateElevation$1.f18083l = this;
                floatingActionButtonElevationAnimatable$animateElevation$1.f18084m = interaction;
                floatingActionButtonElevationAnimatable$animateElevation$1.f18087p = 1;
                if (ElevationKt.m13796d(animatable, fM11807d, interaction2, interaction, floatingActionButtonElevationAnimatable$animateElevation$1) == objF) {
                    return objF;
                }
            }
            floatingActionButtonElevationAnimatable = this;
            floatingActionButtonElevationAnimatable.lastTargetInteraction = interaction;
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            floatingActionButtonElevationAnimatable = this;
            floatingActionButtonElevationAnimatable.lastTargetInteraction = interaction;
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final State m11810c() {
        return this.animatable.m3188g();
    }

    /* JADX INFO: renamed from: f */
    public final Object m11811f(float f3, float f4, float f5, float f6, Continuation continuation) throws Throwable {
        this.defaultElevation = f3;
        this.pressedElevation = f4;
        this.hoveredElevation = f5;
        this.focusedElevation = f6;
        Object objM11808e = m11808e(continuation);
        return objM11808e == IntrinsicsKt.m151432f() ? objM11808e : Unit.f175455a;
    }
}
