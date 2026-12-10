package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.utils.GridCore;
import androidx.constraintlayout.core.widgets.HelperWidget;

/* JADX INFO: loaded from: classes.dex */
public class GridReference extends HelperReference {

    /* JADX INFO: renamed from: A0 */
    private String f32913A0;

    /* JADX INFO: renamed from: B0 */
    private String f32914B0;

    /* JADX INFO: renamed from: C0 */
    private String f32915C0;

    /* JADX INFO: renamed from: D0 */
    private String f32916D0;

    /* JADX INFO: renamed from: E0 */
    private int f32917E0;

    /* JADX INFO: renamed from: q0 */
    private GridCore f32918q0;

    /* JADX INFO: renamed from: r0 */
    private int f32919r0;

    /* JADX INFO: renamed from: s0 */
    private int f32920s0;

    /* JADX INFO: renamed from: t0 */
    private int f32921t0;

    /* JADX INFO: renamed from: u0 */
    private int f32922u0;

    /* JADX INFO: renamed from: v0 */
    private int f32923v0;

    /* JADX INFO: renamed from: w0 */
    private int f32924w0;

    /* JADX INFO: renamed from: x0 */
    private int f32925x0;

    /* JADX INFO: renamed from: y0 */
    private float f32926y0;

    /* JADX INFO: renamed from: z0 */
    private float f32927z0;

    public GridReference(State state, State.Helper helper) {
        super(state, helper);
        this.f32919r0 = 0;
        this.f32920s0 = 0;
        this.f32921t0 = 0;
        this.f32922u0 = 0;
        if (helper == State.Helper.ROW) {
            this.f32924w0 = 1;
        } else if (helper == State.Helper.COLUMN) {
            this.f32925x0 = 1;
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void m25115A0(float f3) {
        this.f32926y0 = f3;
    }

    /* JADX INFO: renamed from: B0 */
    public void m25116B0(int i3) {
        this.f32923v0 = i3;
    }

    /* JADX INFO: renamed from: C0 */
    public void m25117C0(int i3) {
        this.f32922u0 = i3;
    }

    /* JADX INFO: renamed from: D0 */
    public void m25118D0(int i3) {
        this.f32920s0 = i3;
    }

    /* JADX INFO: renamed from: E0 */
    public void m25119E0(int i3) {
        this.f32919r0 = i3;
    }

    /* JADX INFO: renamed from: F0 */
    public void m25120F0(int i3) {
        this.f32921t0 = i3;
    }

    /* JADX INFO: renamed from: G0 */
    public void m25121G0(String str) {
        this.f32913A0 = str;
    }

    /* JADX INFO: renamed from: H0 */
    public void m25122H0(int i3) {
        if (super.m24944v0() == State.Helper.COLUMN) {
            return;
        }
        this.f32924w0 = i3;
    }

    /* JADX INFO: renamed from: I0 */
    public void m25123I0(String str) {
        this.f32916D0 = str;
    }

    /* JADX INFO: renamed from: J0 */
    public void m25124J0(String str) {
        this.f32915C0 = str;
    }

    /* JADX INFO: renamed from: K0 */
    public void m25125K0(float f3) {
        this.f32927z0 = f3;
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        mo24943u0();
        this.f32918q0.m25170y2(this.f32923v0);
        int i3 = this.f32924w0;
        if (i3 != 0) {
            this.f32918q0.m25160A2(i3);
        }
        int i4 = this.f32925x0;
        if (i4 != 0) {
            this.f32918q0.m25167v2(i4);
        }
        float f3 = this.f32926y0;
        if (f3 != 0.0f) {
            this.f32918q0.m25169x2(f3);
        }
        float f4 = this.f32927z0;
        if (f4 != 0.0f) {
            this.f32918q0.m25163D2(f4);
        }
        String str = this.f32913A0;
        if (str != null && !str.isEmpty()) {
            this.f32918q0.m25171z2(this.f32913A0);
        }
        String str2 = this.f32914B0;
        if (str2 != null && !str2.isEmpty()) {
            this.f32918q0.m25166u2(this.f32914B0);
        }
        String str3 = this.f32915C0;
        if (str3 != null && !str3.isEmpty()) {
            this.f32918q0.m25162C2(this.f32915C0);
        }
        String str4 = this.f32916D0;
        if (str4 != null && !str4.isEmpty()) {
            this.f32918q0.m25161B2(this.f32916D0);
        }
        this.f32918q0.m25168w2(this.f32917E0);
        this.f32918q0.m25459U1(this.f32919r0);
        this.f32918q0.m25456R1(this.f32920s0);
        this.f32918q0.m25460V1(this.f32921t0);
        this.f32918q0.m25455Q1(this.f32922u0);
        m24942t0();
    }

    @Override // androidx.constraintlayout.core.state.HelperReference
    /* JADX INFO: renamed from: u0 */
    public HelperWidget mo24943u0() {
        if (this.f32918q0 == null) {
            this.f32918q0 = new GridCore();
        }
        return this.f32918q0;
    }

    /* JADX INFO: renamed from: w0 */
    public void m25126w0(String str) {
        this.f32914B0 = str;
    }

    /* JADX INFO: renamed from: x0 */
    public void m25127x0(int i3) {
        if (super.m24944v0() == State.Helper.ROW) {
            return;
        }
        this.f32925x0 = i3;
    }

    /* JADX INFO: renamed from: y0 */
    public void m25128y0(int i3) {
        this.f32917E0 = i3;
    }

    /* JADX INFO: renamed from: z0 */
    public void m25129z0(String str) {
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        this.f32917E0 = 0;
        for (String str2 : strArrSplit) {
            String lowerCase = str2.toLowerCase();
            lowerCase.hashCode();
            if (lowerCase.equals("subgridbycolrow")) {
                this.f32917E0 |= 1;
            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                this.f32917E0 |= 2;
            }
        }
    }
}
