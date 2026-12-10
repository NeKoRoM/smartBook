package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.HelperWidget;

/* JADX INFO: loaded from: classes13.dex */
public class BarrierReference extends HelperReference {

    /* JADX INFO: renamed from: q0 */
    private State.Direction f32877q0;

    /* JADX INFO: renamed from: r0 */
    private int f32878r0;

    /* JADX INFO: renamed from: s0 */
    private Barrier f32879s0;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.helpers.BarrierReference$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C19051 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32880a;

        static {
            int[] iArr = new int[State.Direction.values().length];
            f32880a = iArr;
            try {
                iArr[State.Direction.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32880a[State.Direction.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32880a[State.Direction.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32880a[State.Direction.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32880a[State.Direction.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32880a[State.Direction.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public BarrierReference(State state) {
        super(state, State.Helper.BARRIER);
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference
    /* JADX INFO: renamed from: J */
    public ConstraintReference mo24819J(int i3) {
        this.f32878r0 = i3;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference
    /* JADX INFO: renamed from: K */
    public ConstraintReference mo24820K(Object obj) {
        mo24819J(this.f32724m0.mo24260e(obj));
        return this;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        mo24943u0();
        int i3 = C19051.f32880a[this.f32877q0.ordinal()];
        int i4 = 3;
        if (i3 == 3 || i3 == 4) {
            i4 = 1;
        } else if (i3 == 5) {
            i4 = 2;
        } else if (i3 != 6) {
            i4 = 0;
        }
        this.f32879s0.m25179H1(i4);
        this.f32879s0.m25180I1(this.f32878r0);
    }

    @Override // androidx.constraintlayout.core.state.HelperReference
    /* JADX INFO: renamed from: u0 */
    public HelperWidget mo24943u0() {
        if (this.f32879s0 == null) {
            this.f32879s0 = new Barrier();
        }
        return this.f32879s0;
    }

    /* JADX INFO: renamed from: w0 */
    public void m25084w0(State.Direction direction) {
        this.f32877q0 = direction;
    }
}
