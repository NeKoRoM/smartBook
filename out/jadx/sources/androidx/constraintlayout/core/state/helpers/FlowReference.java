package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class FlowReference extends HelperReference {

    /* JADX INFO: renamed from: A0 */
    protected int f32888A0;

    /* JADX INFO: renamed from: B0 */
    protected int f32889B0;

    /* JADX INFO: renamed from: C0 */
    protected int f32890C0;

    /* JADX INFO: renamed from: D0 */
    protected int f32891D0;

    /* JADX INFO: renamed from: E0 */
    protected int f32892E0;

    /* JADX INFO: renamed from: F0 */
    protected int f32893F0;

    /* JADX INFO: renamed from: G0 */
    protected int f32894G0;

    /* JADX INFO: renamed from: H0 */
    protected int f32895H0;

    /* JADX INFO: renamed from: I0 */
    protected int f32896I0;

    /* JADX INFO: renamed from: J0 */
    protected int f32897J0;

    /* JADX INFO: renamed from: K0 */
    protected int f32898K0;

    /* JADX INFO: renamed from: L0 */
    protected float f32899L0;

    /* JADX INFO: renamed from: M0 */
    protected float f32900M0;

    /* JADX INFO: renamed from: N0 */
    protected float f32901N0;

    /* JADX INFO: renamed from: O0 */
    protected float f32902O0;

    /* JADX INFO: renamed from: q0 */
    protected Flow f32903q0;

    /* JADX INFO: renamed from: r0 */
    protected HashMap f32904r0;

    /* JADX INFO: renamed from: s0 */
    protected HashMap f32905s0;

    /* JADX INFO: renamed from: t0 */
    protected HashMap f32906t0;

    /* JADX INFO: renamed from: u0 */
    protected int f32907u0;

    /* JADX INFO: renamed from: v0 */
    protected int f32908v0;

    /* JADX INFO: renamed from: w0 */
    protected int f32909w0;

    /* JADX INFO: renamed from: x0 */
    protected int f32910x0;

    /* JADX INFO: renamed from: y0 */
    protected int f32911y0;

    /* JADX INFO: renamed from: z0 */
    protected int f32912z0;

    public FlowReference(State state, State.Helper helper) {
        super(state, helper);
        this.f32907u0 = 0;
        this.f32908v0 = -1;
        this.f32909w0 = -1;
        this.f32910x0 = -1;
        this.f32911y0 = -1;
        this.f32912z0 = -1;
        this.f32888A0 = -1;
        this.f32889B0 = 2;
        this.f32890C0 = 2;
        this.f32891D0 = 0;
        this.f32892E0 = 0;
        this.f32893F0 = 0;
        this.f32894G0 = 0;
        this.f32895H0 = 0;
        this.f32896I0 = 0;
        this.f32897J0 = -1;
        this.f32898K0 = 0;
        this.f32899L0 = 0.5f;
        this.f32900M0 = 0.5f;
        this.f32901N0 = 0.5f;
        this.f32902O0 = 0.5f;
        if (helper == State.Helper.VERTICAL_FLOW) {
            this.f32898K0 = 1;
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void m25093A0(int i3) {
        this.f32909w0 = i3;
    }

    /* JADX INFO: renamed from: B0 */
    public void m25094B0(int i3) {
        this.f32890C0 = i3;
    }

    /* JADX INFO: renamed from: C0 */
    public void m25095C0(int i3) {
        this.f32892E0 = i3;
    }

    /* JADX INFO: renamed from: D0 */
    public void m25096D0(int i3) {
        this.f32911y0 = i3;
    }

    /* JADX INFO: renamed from: E0 */
    public void m25097E0(float f3) {
        this.f32902O0 = f3;
    }

    /* JADX INFO: renamed from: F0 */
    public void m25098F0(int i3) {
        this.f32888A0 = i3;
    }

    /* JADX INFO: renamed from: G0 */
    public void m25099G0(float f3) {
        this.f32900M0 = f3;
    }

    /* JADX INFO: renamed from: H0 */
    public void m25100H0(int i3) {
        this.f32910x0 = i3;
    }

    /* JADX INFO: renamed from: I0 */
    public void m25101I0(int i3) {
        this.f32897J0 = i3;
    }

    /* JADX INFO: renamed from: J0 */
    public void m25102J0(int i3) {
        this.f32898K0 = i3;
    }

    /* JADX INFO: renamed from: K0 */
    public void m25103K0(int i3) {
        this.f32896I0 = i3;
    }

    /* JADX INFO: renamed from: L0 */
    public void m25104L0(int i3) {
        this.f32893F0 = i3;
    }

    /* JADX INFO: renamed from: M0 */
    public void m25105M0(int i3) {
        this.f32894G0 = i3;
    }

    /* JADX INFO: renamed from: N0 */
    public void m25106N0(int i3) {
        this.f32895H0 = i3;
    }

    /* JADX INFO: renamed from: O0 */
    public void m25107O0(int i3) {
        this.f32889B0 = i3;
    }

    /* JADX INFO: renamed from: P0 */
    public void m25108P0(int i3) {
        this.f32891D0 = i3;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m25109Q0(int i3) {
        this.f32908v0 = i3;
    }

    /* JADX INFO: renamed from: R0 */
    public void m25110R0(int i3) {
        this.f32907u0 = i3;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        mo24943u0();
        mo24838b(this.f32903q0);
        this.f32903q0.m25404K2(this.f32898K0);
        this.f32903q0.m25409P2(this.f32907u0);
        int i3 = this.f32897J0;
        if (i3 != -1) {
            this.f32903q0.m25403J2(i3);
        }
        int i4 = this.f32893F0;
        if (i4 != 0) {
            this.f32903q0.m25457S1(i4);
        }
        int i5 = this.f32895H0;
        if (i5 != 0) {
            this.f32903q0.m25460V1(i5);
        }
        int i6 = this.f32894G0;
        if (i6 != 0) {
            this.f32903q0.m25458T1(i6);
        }
        int i7 = this.f32896I0;
        if (i7 != 0) {
            this.f32903q0.m25455Q1(i7);
        }
        int i8 = this.f32892E0;
        if (i8 != 0) {
            this.f32903q0.m25397D2(i8);
        }
        int i9 = this.f32891D0;
        if (i9 != 0) {
            this.f32903q0.m25407N2(i9);
        }
        float f3 = this.f32657i;
        if (f3 != 0.5f) {
            this.f32903q0.m25396C2(f3);
        }
        float f4 = this.f32901N0;
        if (f4 != 0.5f) {
            this.f32903q0.m25410x2(f4);
        }
        float f5 = this.f32902O0;
        if (f5 != 0.5f) {
            this.f32903q0.m25399F2(f5);
        }
        float f6 = this.f32659j;
        if (f6 != 0.5f) {
            this.f32903q0.m25406M2(f6);
        }
        float f7 = this.f32899L0;
        if (f7 != 0.5f) {
            this.f32903q0.m25412z2(f7);
        }
        float f8 = this.f32900M0;
        if (f8 != 0.5f) {
            this.f32903q0.m25401H2(f8);
        }
        int i10 = this.f32890C0;
        if (i10 != 2) {
            this.f32903q0.m25395B2(i10);
        }
        int i11 = this.f32889B0;
        if (i11 != 2) {
            this.f32903q0.m25405L2(i11);
        }
        int i12 = this.f32908v0;
        if (i12 != -1) {
            this.f32903q0.m25408O2(i12);
        }
        int i13 = this.f32909w0;
        if (i13 != -1) {
            this.f32903q0.m25394A2(i13);
        }
        int i14 = this.f32910x0;
        if (i14 != -1) {
            this.f32903q0.m25402I2(i14);
        }
        int i15 = this.f32911y0;
        if (i15 != -1) {
            this.f32903q0.m25398E2(i15);
        }
        int i16 = this.f32912z0;
        if (i16 != -1) {
            this.f32903q0.m25411y2(i16);
        }
        int i17 = this.f32888A0;
        if (i17 != -1) {
            this.f32903q0.m25400G2(i17);
        }
        m24942t0();
    }

    @Override // androidx.constraintlayout.core.state.HelperReference
    /* JADX INFO: renamed from: u0 */
    public HelperWidget mo24943u0() {
        if (this.f32903q0 == null) {
            this.f32903q0 = new Flow();
        }
        return this.f32903q0;
    }

    /* JADX INFO: renamed from: w0 */
    public void m25111w0(String str, float f3, float f4, float f5) {
        super.m24941s0(str);
        if (!Float.isNaN(f3)) {
            if (this.f32904r0 == null) {
                this.f32904r0 = new HashMap();
            }
            this.f32904r0.put(str, Float.valueOf(f3));
        }
        if (!Float.isNaN(f4)) {
            if (this.f32905s0 == null) {
                this.f32905s0 = new HashMap();
            }
            this.f32905s0.put(str, Float.valueOf(f4));
        }
        if (Float.isNaN(f5)) {
            return;
        }
        if (this.f32906t0 == null) {
            this.f32906t0 = new HashMap();
        }
        this.f32906t0.put(str, Float.valueOf(f5));
    }

    /* JADX INFO: renamed from: x0 */
    public void m25112x0(float f3) {
        this.f32901N0 = f3;
    }

    /* JADX INFO: renamed from: y0 */
    public void m25113y0(int i3) {
        this.f32912z0 = i3;
    }

    /* JADX INFO: renamed from: z0 */
    public void m25114z0(float f3) {
        this.f32899L0 = f3;
    }
}
