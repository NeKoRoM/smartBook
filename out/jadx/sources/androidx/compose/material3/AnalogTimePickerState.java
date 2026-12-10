package androidx.compose.material3;

import androidx.collection.IntList;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0017J\"\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\rR\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\rR\"\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00100\u001a\u00020\u00058\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010/R\u001c\u00101\u001a\u00020\u00058\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b \u0010\u0007\"\u0004\b\"\u0010/R\"\u00105\u001a\u0002028\u0016@\u0016X\u0096\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b*\u00103\"\u0004\b&\u00104R\u0011\u00108\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;R$\u0010@\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u00103\"\u0004\b?\u00104R$\u0010B\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u00103\"\u0004\bA\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006C"}, m150671d2 = {"Landroidx/compose/material3/AnalogTimePickerState;", "Landroidx/compose/material3/TimePickerState;", "state", "<init>", "(Landroidx/compose/material3/TimePickerState;)V", "", "x", "()Z", "", "new", "t", "(F)F", "", "F", "()V", "y", "", "D", "(F)I", "E", "angle", "z", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "animate", "B", "(FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/material3/TimePickerState;", "w", "()Landroidx/compose/material3/TimePickerState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "hourAngle", "c", "minuteAngle", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/animation/core/Animatable;", "anim", "Landroidx/compose/foundation/MutatorMutex;", "e", "Landroidx/compose/foundation/MutatorMutex;", "mutex", "i", "set24hour", "(Z)V", "is24hour", "isAfternoon", "Landroidx/compose/material3/TimePickerSelectionMode;", "()I", "(I)V", "selection", "v", "()F", "currentAngle", "Landroidx/collection/IntList;", "u", "()Landroidx/collection/IntList;", "clockFaceValues", "value", "h", "g", "minute", "f", "hour", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnalogTimePickerState implements TimePickerState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TimePickerState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private float hourAngle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float minuteAngle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Animatable anim;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutatorMutex mutex = new MutatorMutex();

    public AnalogTimePickerState(TimePickerState timePickerState) {
        this.state = timePickerState;
        this.hourAngle = ((timePickerState.mo10747a() % 12) * 0.5235988f) - 1.5707964f;
        this.minuteAngle = (timePickerState.mo10754h() * 0.10471976f) - 1.5707964f;
        this.anim = AnimatableKt.m3200b(this.hourAngle, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ Object m10728C(AnalogTimePickerState analogTimePickerState, float f3, boolean z2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return analogTimePickerState.m10746B(f3, z2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final int m10729D(float f3) {
        return ((int) ((((double) f3) + (((double) 0.2617994f) + 1.5707963267948966d)) / ((double) 0.5235988f))) % 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final int m10730E(float f3) {
        return ((int) ((((double) f3) + (((double) 0.05235988f) + 1.5707963267948966d)) / ((double) 0.10471976f))) % 60;
    }

    /* JADX INFO: renamed from: F */
    private final void m10731F() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            this.state.mo10753g(mo10754h());
            Unit unit = Unit.f175455a;
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final float m10741t(float f3) {
        float fFloatValue = ((Number) this.anim.m3192m()).floatValue() - f3;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return ((Number) this.anim.m3192m()).floatValue() - fFloatValue;
    }

    /* JADX INFO: renamed from: x */
    private final boolean m10742x() {
        int iMo10751e = mo10751e();
        TimePickerSelectionMode.Companion companion = TimePickerSelectionMode.INSTANCE;
        if (TimePickerSelectionMode.m13357f(iMo10751e, companion.m13361a()) && m10743y(((Number) this.anim.m3190k()).floatValue()) == m10743y(this.hourAngle)) {
            return false;
        }
        return (TimePickerSelectionMode.m13357f(mo10751e(), companion.m13362b()) && m10743y(((Number) this.anim.m3190k()).floatValue()) == m10743y(this.minuteAngle)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    private final float m10743y(float f3) {
        double d3 = ((double) f3) % 6.283185307179586d;
        if (d3 < 0.0d) {
            d3 += 6.283185307179586d;
        }
        return (float) d3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final float m10744z(float angle) {
        float f3 = angle + 1.5707964f;
        return f3 < 0.0f ? f3 + 6.2831855f : f3;
    }

    /* JADX INFO: renamed from: A */
    public final Object m10745A(Continuation continuation) {
        Object objM4177d = this.mutex.m4177d(MutatePriority.PreventUserInput, new AnalogTimePickerState$onGestureEnd$2(this, m10741t(TimePickerSelectionMode.m13357f(mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a()) ? this.hourAngle : this.minuteAngle), null), continuation);
        return objM4177d == IntrinsicsKt.m151432f() ? objM4177d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: B */
    public final Object m10746B(float f3, boolean z2, Continuation continuation) {
        Object objM4177d = this.mutex.m4177d(MutatePriority.UserInput, new AnalogTimePickerState$rotateTo$2(this, f3, z2, null), continuation);
        return objM4177d == IntrinsicsKt.m151432f() ? objM4177d : Unit.f175455a;
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: a */
    public int mo10747a() {
        return this.state.mo10747a();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: b */
    public boolean mo10748b() {
        return this.state.mo10748b();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: c */
    public void mo10749c(boolean z2) {
        this.state.mo10749c(z2);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: d */
    public void mo10750d(int i3) {
        this.state.mo10750d(i3);
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: e */
    public int mo10751e() {
        return this.state.mo10751e();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: f */
    public void mo10752f(int i3) {
        this.hourAngle = ((i3 % 12) * 0.5235988f) - 1.5707964f;
        this.state.mo10752f(i3);
        if (TimePickerSelectionMode.m13357f(mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a())) {
            this.anim = AnimatableKt.m3200b(this.hourAngle, 0.0f, 2, null);
        }
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: g */
    public void mo10753g(int i3) {
        this.minuteAngle = (i3 * 0.10471976f) - 1.5707964f;
        this.state.mo10753g(i3);
        if (TimePickerSelectionMode.m13357f(mo10751e(), TimePickerSelectionMode.INSTANCE.m13362b())) {
            this.anim = AnimatableKt.m3200b(this.minuteAngle, 0.0f, 2, null);
        }
        m10731F();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: h */
    public int mo10754h() {
        return this.state.mo10754h();
    }

    @Override // androidx.compose.material3.TimePickerState
    /* JADX INFO: renamed from: i */
    public boolean getIs24hour() {
        return this.state.getIs24hour();
    }

    /* JADX INFO: renamed from: s */
    public final Object m10756s(Continuation continuation) {
        if (!m10742x()) {
            return Unit.f175455a;
        }
        Object objM4177d = this.mutex.m4177d(MutatePriority.PreventUserInput, new AnalogTimePickerState$animateToCurrent$2(this, TimePickerSelectionMode.m13357f(mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a()) ? m10741t(this.hourAngle) : m10741t(this.minuteAngle), null), continuation);
        return objM4177d == IntrinsicsKt.m151432f() ? objM4177d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: u */
    public final IntList m10757u() {
        return TimePickerSelectionMode.m13357f(mo10751e(), TimePickerSelectionMode.INSTANCE.m13362b()) ? TimePickerKt.f21523j : TimePickerKt.f21524k;
    }

    /* JADX INFO: renamed from: v */
    public final float m10758v() {
        return ((Number) this.anim.m3192m()).floatValue();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final TimePickerState getState() {
        return this.state;
    }
}
