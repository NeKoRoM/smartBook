package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class HelperReference extends ConstraintReference implements Facade {

    /* JADX INFO: renamed from: m0 */
    protected final State f32724m0;

    /* JADX INFO: renamed from: n0 */
    final State.Helper f32725n0;

    /* JADX INFO: renamed from: o0 */
    protected ArrayList f32726o0;

    /* JADX INFO: renamed from: p0 */
    private HelperWidget f32727p0;

    public HelperReference(State state, State.Helper helper) {
        super(state);
        this.f32726o0 = new ArrayList();
        this.f32724m0 = state;
        this.f32725n0 = helper;
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: a */
    public ConstraintWidget mo24836a() {
        return mo24943u0();
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
    }

    /* JADX INFO: renamed from: s0 */
    public HelperReference m24941s0(Object... objArr) {
        Collections.addAll(this.f32726o0, objArr);
        return this;
    }

    /* JADX INFO: renamed from: t0 */
    public void m24942t0() {
        super.apply();
    }

    /* JADX INFO: renamed from: u0 */
    public HelperWidget mo24943u0() {
        return this.f32727p0;
    }

    /* JADX INFO: renamed from: v0 */
    public State.Helper m24944v0() {
        return this.f32725n0;
    }
}
