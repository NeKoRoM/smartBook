package androidx.constraintlayout.compose;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.CorePixelDp;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m150671d2 = {"Landroidx/constraintlayout/compose/State;", "Landroidx/constraintlayout/core/state/State;", "Landroidx/constraintlayout/compose/SolverState;", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "value", "", "e", "(Ljava/lang/Object;)I", "l", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Constraints;", "m", "J", "H", "()J", "I", "(J)V", "rootIncomingConstraints", "Landroidx/compose/ui/unit/LayoutDirection;", C13832nb.f102296q, "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "getLayoutDirection$annotations", "()V", "layoutDirection", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class State extends androidx.constraintlayout.core.state.State {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long rootIncomingConstraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    public State(Density density) {
        this.density = density;
        m24974x(new CorePixelDp() { // from class: androidx.constraintlayout.compose.f
            @Override // androidx.constraintlayout.core.state.CorePixelDp
            /* JADX INFO: renamed from: a */
            public final float mo24362a(float f3) {
                return State.m24257G(this.f31787a, f3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final float m24257G(State state, float f3) {
        return state.density.getDensity() * f3;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final long getRootIncomingConstraints() {
        return this.rootIncomingConstraints;
    }

    /* JADX INFO: renamed from: I */
    public final void m24259I(long j3) {
        this.rootIncomingConstraints = j3;
    }

    @Override // androidx.constraintlayout.core.state.State
    /* JADX INFO: renamed from: e */
    public int mo24260e(Object value) {
        return value instanceof C1840Dp ? this.density.mo4391b1(((C1840Dp) value).getValue()) : super.mo24260e(value);
    }
}
