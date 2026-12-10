package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public class ConstraintWidget {

    /* JADX INFO: renamed from: U0 */
    public static float f33003U0 = 0.5f;

    /* JADX INFO: renamed from: A */
    public int f33004A;

    /* JADX INFO: renamed from: A0 */
    int f33005A0;

    /* JADX INFO: renamed from: B */
    public float f33006B;

    /* JADX INFO: renamed from: B0 */
    int f33007B0;

    /* JADX INFO: renamed from: C */
    public int f33008C;

    /* JADX INFO: renamed from: C0 */
    boolean f33009C0;

    /* JADX INFO: renamed from: D */
    public int f33010D;

    /* JADX INFO: renamed from: D0 */
    boolean f33011D0;

    /* JADX INFO: renamed from: E */
    public float f33012E;

    /* JADX INFO: renamed from: E0 */
    boolean f33013E0;

    /* JADX INFO: renamed from: F */
    public boolean f33014F;

    /* JADX INFO: renamed from: F0 */
    boolean f33015F0;

    /* JADX INFO: renamed from: G */
    public boolean f33016G;

    /* JADX INFO: renamed from: G0 */
    boolean f33017G0;

    /* JADX INFO: renamed from: H */
    int f33018H;

    /* JADX INFO: renamed from: H0 */
    boolean f33019H0;

    /* JADX INFO: renamed from: I */
    float f33020I;

    /* JADX INFO: renamed from: I0 */
    boolean f33021I0;

    /* JADX INFO: renamed from: J */
    private int[] f33022J;

    /* JADX INFO: renamed from: J0 */
    int f33023J0;

    /* JADX INFO: renamed from: K */
    public float f33024K;

    /* JADX INFO: renamed from: K0 */
    int f33025K0;

    /* JADX INFO: renamed from: L */
    private boolean f33026L;

    /* JADX INFO: renamed from: L0 */
    boolean f33027L0;

    /* JADX INFO: renamed from: M */
    private boolean f33028M;

    /* JADX INFO: renamed from: M0 */
    boolean f33029M0;

    /* JADX INFO: renamed from: N */
    private boolean f33030N;

    /* JADX INFO: renamed from: N0 */
    public float[] f33031N0;

    /* JADX INFO: renamed from: O */
    private int f33032O;

    /* JADX INFO: renamed from: O0 */
    protected ConstraintWidget[] f33033O0;

    /* JADX INFO: renamed from: P */
    private int f33034P;

    /* JADX INFO: renamed from: P0 */
    protected ConstraintWidget[] f33035P0;

    /* JADX INFO: renamed from: Q */
    public ConstraintAnchor f33036Q;

    /* JADX INFO: renamed from: Q0 */
    ConstraintWidget f33037Q0;

    /* JADX INFO: renamed from: R */
    public ConstraintAnchor f33038R;

    /* JADX INFO: renamed from: R0 */
    ConstraintWidget f33039R0;

    /* JADX INFO: renamed from: S */
    public ConstraintAnchor f33040S;

    /* JADX INFO: renamed from: S0 */
    public int f33041S0;

    /* JADX INFO: renamed from: T */
    public ConstraintAnchor f33042T;

    /* JADX INFO: renamed from: T0 */
    public int f33043T0;

    /* JADX INFO: renamed from: U */
    public ConstraintAnchor f33044U;

    /* JADX INFO: renamed from: V */
    ConstraintAnchor f33045V;

    /* JADX INFO: renamed from: W */
    ConstraintAnchor f33046W;

    /* JADX INFO: renamed from: X */
    public ConstraintAnchor f33047X;

    /* JADX INFO: renamed from: Y */
    public ConstraintAnchor[] f33048Y;

    /* JADX INFO: renamed from: Z */
    protected ArrayList f33049Z;

    /* JADX INFO: renamed from: a */
    public boolean f33050a;

    /* JADX INFO: renamed from: a0 */
    private boolean[] f33051a0;

    /* JADX INFO: renamed from: b */
    public WidgetRun[] f33052b;

    /* JADX INFO: renamed from: b0 */
    public DimensionBehaviour[] f33053b0;

    /* JADX INFO: renamed from: c */
    public ChainRun f33054c;

    /* JADX INFO: renamed from: c0 */
    public ConstraintWidget f33055c0;

    /* JADX INFO: renamed from: d */
    public ChainRun f33056d;

    /* JADX INFO: renamed from: d0 */
    int f33057d0;

    /* JADX INFO: renamed from: e */
    public HorizontalWidgetRun f33058e;

    /* JADX INFO: renamed from: e0 */
    int f33059e0;

    /* JADX INFO: renamed from: f */
    public VerticalWidgetRun f33060f;

    /* JADX INFO: renamed from: f0 */
    public float f33061f0;

    /* JADX INFO: renamed from: g */
    public boolean[] f33062g;

    /* JADX INFO: renamed from: g0 */
    protected int f33063g0;

    /* JADX INFO: renamed from: h */
    boolean f33064h;

    /* JADX INFO: renamed from: h0 */
    protected int f33065h0;

    /* JADX INFO: renamed from: i */
    private boolean f33066i;

    /* JADX INFO: renamed from: i0 */
    protected int f33067i0;

    /* JADX INFO: renamed from: j */
    private boolean f33068j;

    /* JADX INFO: renamed from: j0 */
    int f33069j0;

    /* JADX INFO: renamed from: k */
    private boolean f33070k;

    /* JADX INFO: renamed from: k0 */
    int f33071k0;

    /* JADX INFO: renamed from: l */
    private int f33072l;

    /* JADX INFO: renamed from: l0 */
    protected int f33073l0;

    /* JADX INFO: renamed from: m */
    private int f33074m;

    /* JADX INFO: renamed from: m0 */
    protected int f33075m0;

    /* JADX INFO: renamed from: n */
    public WidgetFrame f33076n;

    /* JADX INFO: renamed from: n0 */
    int f33077n0;

    /* JADX INFO: renamed from: o */
    public String f33078o;

    /* JADX INFO: renamed from: o0 */
    protected int f33079o0;

    /* JADX INFO: renamed from: p */
    private boolean f33080p;

    /* JADX INFO: renamed from: p0 */
    protected int f33081p0;

    /* JADX INFO: renamed from: q */
    private boolean f33082q;

    /* JADX INFO: renamed from: q0 */
    float f33083q0;

    /* JADX INFO: renamed from: r */
    private boolean f33084r;

    /* JADX INFO: renamed from: r0 */
    float f33085r0;

    /* JADX INFO: renamed from: s */
    private boolean f33086s;

    /* JADX INFO: renamed from: s0 */
    private Object f33087s0;

    /* JADX INFO: renamed from: t */
    public int f33088t;

    /* JADX INFO: renamed from: t0 */
    private int f33089t0;

    /* JADX INFO: renamed from: u */
    public int f33090u;

    /* JADX INFO: renamed from: u0 */
    private int f33091u0;

    /* JADX INFO: renamed from: v */
    private int f33092v;

    /* JADX INFO: renamed from: v0 */
    private boolean f33093v0;

    /* JADX INFO: renamed from: w */
    public int f33094w;

    /* JADX INFO: renamed from: w0 */
    private String f33095w0;

    /* JADX INFO: renamed from: x */
    public int f33096x;

    /* JADX INFO: renamed from: x0 */
    private String f33097x0;

    /* JADX INFO: renamed from: y */
    public int[] f33098y;

    /* JADX INFO: renamed from: y0 */
    int f33099y0;

    /* JADX INFO: renamed from: z */
    public int f33100z;

    /* JADX INFO: renamed from: z0 */
    int f33101z0;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C19081 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33102a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f33102a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33102a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33102a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33102a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33102a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33102a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33102a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33102a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33102a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        this.f33050a = false;
        this.f33052b = new WidgetRun[2];
        this.f33058e = null;
        this.f33060f = null;
        this.f33062g = new boolean[]{true, true};
        this.f33064h = false;
        this.f33066i = true;
        this.f33068j = false;
        this.f33070k = true;
        this.f33072l = -1;
        this.f33074m = -1;
        this.f33076n = new WidgetFrame(this);
        this.f33080p = false;
        this.f33082q = false;
        this.f33084r = false;
        this.f33086s = false;
        this.f33088t = -1;
        this.f33090u = -1;
        this.f33092v = 0;
        this.f33094w = 0;
        this.f33096x = 0;
        this.f33098y = new int[2];
        this.f33100z = 0;
        this.f33004A = 0;
        this.f33006B = 1.0f;
        this.f33008C = 0;
        this.f33010D = 0;
        this.f33012E = 1.0f;
        this.f33018H = -1;
        this.f33020I = 1.0f;
        this.f33022J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f33024K = Float.NaN;
        this.f33026L = false;
        this.f33030N = false;
        this.f33032O = 0;
        this.f33034P = 0;
        this.f33036Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f33038R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f33040S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f33042T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f33044U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f33045V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f33046W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f33047X = constraintAnchor;
        this.f33048Y = new ConstraintAnchor[]{this.f33036Q, this.f33040S, this.f33038R, this.f33042T, this.f33044U, constraintAnchor};
        this.f33049Z = new ArrayList();
        this.f33051a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f33053b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f33055c0 = null;
        this.f33057d0 = 0;
        this.f33059e0 = 0;
        this.f33061f0 = 0.0f;
        this.f33063g0 = -1;
        this.f33065h0 = 0;
        this.f33067i0 = 0;
        this.f33069j0 = 0;
        this.f33071k0 = 0;
        this.f33073l0 = 0;
        this.f33075m0 = 0;
        this.f33077n0 = 0;
        float f3 = f33003U0;
        this.f33083q0 = f3;
        this.f33085r0 = f3;
        this.f33089t0 = 0;
        this.f33091u0 = 0;
        this.f33093v0 = false;
        this.f33095w0 = null;
        this.f33097x0 = null;
        this.f33021I0 = false;
        this.f33023J0 = 0;
        this.f33025K0 = 0;
        this.f33031N0 = new float[]{-1.0f, -1.0f};
        this.f33033O0 = new ConstraintWidget[]{null, null};
        this.f33035P0 = new ConstraintWidget[]{null, null};
        this.f33037Q0 = null;
        this.f33039R0 = null;
        this.f33041S0 = -1;
        this.f33043T0 = -1;
        m25218d();
    }

    public ConstraintWidget(int i3, int i4) {
        this(0, 0, i3, i4);
    }

    public ConstraintWidget(int i3, int i4, int i5, int i6) {
        this.f33050a = false;
        this.f33052b = new WidgetRun[2];
        this.f33058e = null;
        this.f33060f = null;
        this.f33062g = new boolean[]{true, true};
        this.f33064h = false;
        this.f33066i = true;
        this.f33068j = false;
        this.f33070k = true;
        this.f33072l = -1;
        this.f33074m = -1;
        this.f33076n = new WidgetFrame(this);
        this.f33080p = false;
        this.f33082q = false;
        this.f33084r = false;
        this.f33086s = false;
        this.f33088t = -1;
        this.f33090u = -1;
        this.f33092v = 0;
        this.f33094w = 0;
        this.f33096x = 0;
        this.f33098y = new int[2];
        this.f33100z = 0;
        this.f33004A = 0;
        this.f33006B = 1.0f;
        this.f33008C = 0;
        this.f33010D = 0;
        this.f33012E = 1.0f;
        this.f33018H = -1;
        this.f33020I = 1.0f;
        this.f33022J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f33024K = Float.NaN;
        this.f33026L = false;
        this.f33030N = false;
        this.f33032O = 0;
        this.f33034P = 0;
        this.f33036Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f33038R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f33040S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f33042T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f33044U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f33045V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f33046W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f33047X = constraintAnchor;
        this.f33048Y = new ConstraintAnchor[]{this.f33036Q, this.f33040S, this.f33038R, this.f33042T, this.f33044U, constraintAnchor};
        this.f33049Z = new ArrayList();
        this.f33051a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f33053b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f33055c0 = null;
        this.f33061f0 = 0.0f;
        this.f33063g0 = -1;
        this.f33069j0 = 0;
        this.f33071k0 = 0;
        this.f33073l0 = 0;
        this.f33075m0 = 0;
        this.f33077n0 = 0;
        float f3 = f33003U0;
        this.f33083q0 = f3;
        this.f33085r0 = f3;
        this.f33089t0 = 0;
        this.f33091u0 = 0;
        this.f33093v0 = false;
        this.f33095w0 = null;
        this.f33097x0 = null;
        this.f33021I0 = false;
        this.f33023J0 = 0;
        this.f33025K0 = 0;
        this.f33031N0 = new float[]{-1.0f, -1.0f};
        this.f33033O0 = new ConstraintWidget[]{null, null};
        this.f33035P0 = new ConstraintWidget[]{null, null};
        this.f33037Q0 = null;
        this.f33039R0 = null;
        this.f33041S0 = -1;
        this.f33043T0 = -1;
        this.f33065h0 = i3;
        this.f33067i0 = i4;
        this.f33057d0 = i5;
        this.f33059e0 = i6;
        m25218d();
    }

    /* JADX INFO: renamed from: C0 */
    private void m25212C0(StringBuilder sb, String str, float f3, float f4) {
        if (f3 == f4) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: D0 */
    private void m25213D0(StringBuilder sb, String str, int i3, int i4) {
        if (i3 == i4) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: E0 */
    private void m25214E0(StringBuilder sb, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(str2);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: F0 */
    private void m25215F0(StringBuilder sb, String str, float f3, int i3) {
        if (f3 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f3);
        sb.append(StringUtils.COMMA);
        sb.append(i3);
        sb.append("");
        sb.append("],\n");
    }

    /* JADX INFO: renamed from: S */
    private void m25216S(StringBuilder sb, String str, int i3, int i4, int i5, int i6, int i7, int i8, float f3, DimensionBehaviour dimensionBehaviour, float f4) {
        sb.append(str);
        sb.append(" :  {\n");
        m25214E0(sb, "      behavior", dimensionBehaviour.toString(), DimensionBehaviour.FIXED.toString());
        m25213D0(sb, "      size", i3, 0);
        m25213D0(sb, "      min", i4, 0);
        m25213D0(sb, "      max", i5, Integer.MAX_VALUE);
        m25213D0(sb, "      matchMin", i7, 0);
        m25213D0(sb, "      matchDef", i8, 0);
        m25212C0(sb, "      matchPercent", f3, 1.0f);
        sb.append("    },\n");
    }

    /* JADX INFO: renamed from: T */
    private void m25217T(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f32989f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.f32989f);
        sb.append("'");
        if (constraintAnchor.f32991h != Integer.MIN_VALUE || constraintAnchor.f32990g != 0) {
            sb.append(StringUtils.COMMA);
            sb.append(constraintAnchor.f32990g);
            if (constraintAnchor.f32991h != Integer.MIN_VALUE) {
                sb.append(StringUtils.COMMA);
                sb.append(constraintAnchor.f32991h);
                sb.append(StringUtils.COMMA);
            }
        }
        sb.append(" ] ,\n");
    }

    /* JADX INFO: renamed from: d */
    private void m25218d() {
        this.f33049Z.add(this.f33036Q);
        this.f33049Z.add(this.f33038R);
        this.f33049Z.add(this.f33040S);
        this.f33049Z.add(this.f33042T);
        this.f33049Z.add(this.f33045V);
        this.f33049Z.add(this.f33046W);
        this.f33049Z.add(this.f33047X);
        this.f33049Z.add(this.f33044U);
    }

    /* JADX WARN: Code duplicated, block: B:237:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:239:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:245:0x03da  */
    /* JADX WARN: Code duplicated, block: B:247:0x0409  */
    /* JADX WARN: Code duplicated, block: B:254:0x0422  */
    /* JADX WARN: Code duplicated, block: B:263:0x0443  */
    /* JADX WARN: Code duplicated, block: B:273:0x045a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0460  */
    /* JADX WARN: Code duplicated, block: B:277:0x0462 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x0468 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x0471  */
    /* JADX WARN: Code duplicated, block: B:287:0x0475  */
    /* JADX WARN: Code duplicated, block: B:290:0x047b  */
    /* JADX WARN: Code duplicated, block: B:292:0x047f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0483  */
    /* JADX WARN: Code duplicated, block: B:295:0x0485  */
    /* JADX WARN: Code duplicated, block: B:298:0x048d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0493 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x049b  */
    /* JADX WARN: Code duplicated, block: B:307:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:309:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:310:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:312:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:314:0x04bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:322:0x04da  */
    /* JADX WARN: Code duplicated, block: B:366:0x0550  */
    /* JADX INFO: renamed from: i */
    private void m25219i(LinearSystem linearSystem, boolean z2, boolean z3, boolean z4, boolean z5, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z6, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i3, int i4, int i5, int i6, float f3, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i7, int i8, int i9, int i10, float f4, boolean z12) {
        boolean z13;
        boolean z14;
        boolean z15;
        int iMin;
        int i11;
        int i12;
        int i13;
        boolean z16;
        boolean z17;
        SolverVariable solverVariableM24431q;
        SolverVariable solverVariableM24431q2;
        boolean z18;
        ConstraintAnchor constraintAnchor3;
        int i14;
        int i15;
        int i16;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        ConstraintWidget constraintWidget;
        boolean z23;
        ConstraintWidget constraintWidget2;
        int iMax;
        int iM25195f;
        int iM25195f2;
        int iMin2;
        int i17;
        int i18;
        boolean z24;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z25;
        boolean z26;
        ConstraintWidget constraintWidget3;
        int i23;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableM24431q3 = linearSystem.m24431q(constraintAnchor);
        SolverVariable solverVariableM24431q4 = linearSystem.m24431q(constraintAnchor2);
        SolverVariable solverVariableM24431q5 = linearSystem.m24431q(constraintAnchor.m25199j());
        SolverVariable solverVariableM24431q6 = linearSystem.m24431q(constraintAnchor2.m25199j());
        if (LinearSystem.m24413x() != null) {
            LinearSystem.m24413x().f31869x++;
        }
        boolean zM25204o = constraintAnchor.m25204o();
        boolean zM25204o2 = constraintAnchor2.m25204o();
        boolean zM25204o3 = this.f33047X.m25204o();
        int i24 = zM25204o2 ? (zM25204o ? 1 : 0) + 1 : zM25204o ? 1 : 0;
        if (zM25204o3) {
            i24++;
        }
        int i25 = z7 ? 3 : i7;
        int iOrdinal = dimensionBehaviour.ordinal();
        boolean z27 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i25 == 4) ? false : true;
        int i26 = this.f33072l;
        if (i26 == -1 || !z2) {
            i26 = i4;
            z13 = z27;
        } else {
            this.f33072l = -1;
            z13 = false;
        }
        int i27 = this.f33074m;
        if (i27 == -1 || z2) {
            z14 = z13;
        } else {
            this.f33074m = -1;
            i26 = i27;
            z14 = false;
        }
        int i28 = i26;
        if (this.f33091u0 == 8) {
            iMin = 0;
            z15 = false;
        } else {
            z15 = z14;
            iMin = i28;
        }
        if (z12) {
            if (!zM25204o && !zM25204o2 && !zM25204o3) {
                linearSystem.m24422f(solverVariableM24431q3, i3);
            } else if (zM25204o && !zM25204o2) {
                linearSystem.m24421e(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), 8);
            }
        }
        if (!z15) {
            if (z6) {
                linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, 0, 3);
                if (i5 > 0) {
                    linearSystem.m24424h(solverVariableM24431q4, solverVariableM24431q3, i5, 8);
                }
                if (i6 < Integer.MAX_VALUE) {
                    linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q3, i6, 8);
                }
            } else {
                linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, iMin, 8);
            }
            z17 = z5;
            i13 = i9;
            i11 = i10;
            i12 = i24;
            z16 = z15;
        } else if (i24 == 2 || z7 || !(i25 == 1 || i25 == 0)) {
            int i29 = i9 == -2 ? iMin : i9;
            i11 = i10 == -2 ? iMin : i10;
            if (iMin > 0 && i25 != 1) {
                iMin = 0;
            }
            if (i29 > 0) {
                linearSystem.m24424h(solverVariableM24431q4, solverVariableM24431q3, i29, 8);
                iMin = Math.max(iMin, i29);
            }
            if (i11 > 0) {
                if (!z3 || i25 != 1) {
                    linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q3, i11, 8);
                }
                iMin = Math.min(iMin, i11);
            }
            if (i25 == 1) {
                if (z3) {
                    linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, iMin, 8);
                } else if (z9) {
                    linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, iMin, 5);
                    linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q3, iMin, 8);
                } else {
                    linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, iMin, 5);
                    linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q3, iMin, 8);
                }
                z17 = z5;
                i12 = i24;
                z16 = z15;
                i13 = i29;
            } else if (i25 == 2) {
                ConstraintAnchor.Type typeM25200k = constraintAnchor.m25200k();
                ConstraintAnchor.Type type = ConstraintAnchor.Type.TOP;
                if (typeM25200k == type || constraintAnchor.m25200k() == ConstraintAnchor.Type.BOTTOM) {
                    solverVariableM24431q = linearSystem.m24431q(this.f33055c0.mo25306q(type));
                    solverVariableM24431q2 = linearSystem.m24431q(this.f33055c0.mo25306q(ConstraintAnchor.Type.BOTTOM));
                } else {
                    solverVariableM24431q = linearSystem.m24431q(this.f33055c0.mo25306q(ConstraintAnchor.Type.LEFT));
                    solverVariableM24431q2 = linearSystem.m24431q(this.f33055c0.mo25306q(ConstraintAnchor.Type.RIGHT));
                }
                SolverVariable solverVariable3 = solverVariableM24431q;
                SolverVariable solverVariable4 = solverVariableM24431q2;
                ArrayRow arrayRowM24432r = linearSystem.m24432r();
                boolean z28 = z15;
                int i30 = i29;
                i12 = i24 == true ? 1 : 0;
                linearSystem.m24420d(arrayRowM24432r.m24391k(solverVariableM24431q4, solverVariableM24431q3, solverVariable4, solverVariable3, f4));
                if (z3) {
                    z28 = false;
                }
                i13 = i30;
                z16 = z28;
                z17 = z5;
            } else {
                i12 = i24;
                i13 = i29;
                z16 = z15;
                z17 = true;
            }
        } else {
            int iMax2 = Math.max(i9, iMin);
            if (i10 > 0) {
                iMax2 = Math.min(i10, iMax2);
            }
            linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q3, iMax2, 8);
            z17 = z5;
            i13 = i9;
            i11 = i10;
            i12 = i24;
            z16 = false;
        }
        if (!z12 || z9) {
            int i31 = 0;
            char c3 = 2;
            if (i12 < c3 && z3 && z17) {
                linearSystem.m24424h(solverVariableM24431q3, solverVariable, i31, 8);
                boolean z29 = z2 || this.f33044U.f32989f == null;
                if (z2 || (constraintAnchor3 = this.f33044U.f32989f) == null) {
                    z18 = z29;
                } else {
                    ConstraintWidget constraintWidget5 = constraintAnchor3.f32987d;
                    if (constraintWidget5.f33061f0 != 0.0f) {
                        DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.f33053b0;
                        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[i31];
                        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[1] == dimensionBehaviour3) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                    } else {
                        z18 = false;
                    }
                }
                if (z18) {
                    linearSystem.m24424h(solverVariable2, solverVariableM24431q4, i31, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (!zM25204o && !zM25204o2 && !zM25204o3) {
            iM25195f = 0;
            z23 = z3;
            i23 = 5;
        } else if (zM25204o && zM25204o2 == 0) {
            i23 = (z3 && (constraintAnchor.f32989f.f32987d instanceof Barrier)) ? 8 : 5;
            z23 = z3;
            solverVariableM24431q4 = solverVariableM24431q4;
            iM25195f = 0;
        } else {
            if (zM25204o || zM25204o2 == 0) {
                if (zM25204o && zM25204o2 != 0) {
                    ConstraintWidget constraintWidget6 = constraintAnchor.f32989f.f32987d;
                    ConstraintWidget constraintWidget7 = constraintAnchor2.f32989f.f32987d;
                    ConstraintWidget constraintWidgetM25243N = m25243N();
                    int i32 = 6;
                    if (z16) {
                        if (i25 == 0) {
                            if (i11 != 0 || i13 != 0) {
                                i20 = 5;
                                i22 = 5;
                                z25 = true;
                                z26 = false;
                                z19 = true;
                            } else if (solverVariableM24431q5.f31891i && solverVariableM24431q6.f31891i) {
                                linearSystem.m24421e(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), 8);
                                linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), 8);
                                return;
                            } else {
                                i20 = 8;
                                i22 = 8;
                                z25 = false;
                                z26 = true;
                                z19 = false;
                            }
                            if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                solverVariable2 = solverVariable2;
                                i25 = i25;
                                z21 = z26;
                                i14 = i20;
                                z20 = z25;
                                i15 = 6;
                                i16 = 4;
                            } else {
                                z21 = z26;
                                z20 = z25;
                                i16 = i22;
                                i25 = i25;
                                i14 = i20;
                                i15 = 6;
                            }
                        } else if (i25 == 2) {
                            if (!(constraintWidget6 instanceof Barrier) && !(constraintWidget7 instanceof Barrier)) {
                                solverVariable2 = solverVariable2;
                                i25 = i25;
                                i15 = 6;
                                i14 = 5;
                                i16 = 5;
                            }
                            z20 = true;
                            z19 = true;
                            z21 = false;
                        } else if (i25 == 1) {
                            solverVariable2 = solverVariable2;
                            i25 = i25;
                            i15 = 6;
                            i14 = 8;
                            i16 = 4;
                            z20 = true;
                            z19 = true;
                            z21 = false;
                        } else if (i25 == 3) {
                            i25 = i25;
                            if (this.f33018H == -1) {
                                if (z10) {
                                    solverVariable2 = solverVariable2;
                                    i15 = z3 ? 5 : 4;
                                } else {
                                    solverVariable2 = solverVariable2;
                                    i15 = 8;
                                }
                                i14 = 8;
                            } else if (z7) {
                                if (i8 == 2 || i8 == 1) {
                                    i20 = 5;
                                    i21 = 4;
                                } else {
                                    i20 = 8;
                                    i21 = 5;
                                }
                                i16 = i21;
                                z20 = true;
                                z19 = true;
                                z21 = true;
                                i14 = i20;
                                i15 = 6;
                            } else {
                                if (i11 > 0) {
                                    solverVariable2 = solverVariable2;
                                    i15 = 6;
                                    i14 = 5;
                                } else {
                                    if (i11 != 0 || i13 != 0) {
                                        i15 = 6;
                                        i14 = 5;
                                    } else if (z10) {
                                        i14 = (constraintWidget6 == constraintWidgetM25243N || constraintWidget7 == constraintWidgetM25243N) ? 5 : 4;
                                        i15 = 6;
                                    } else {
                                        solverVariable2 = solverVariable2;
                                        i15 = 6;
                                        i14 = 5;
                                        i16 = 8;
                                    }
                                    i16 = 4;
                                }
                                z20 = true;
                                z19 = true;
                                z21 = true;
                            }
                            i16 = 5;
                            z20 = true;
                            z19 = true;
                            z21 = true;
                        } else {
                            i25 = i25;
                            solverVariable2 = solverVariable2;
                            i15 = 6;
                            i14 = 5;
                            i16 = 4;
                            z20 = false;
                            z19 = false;
                            z21 = false;
                        }
                        if (z19 || solverVariableM24431q5 != solverVariableM24431q6 || constraintWidget6 == constraintWidgetM25243N) {
                            z22 = true;
                        } else {
                            z19 = false;
                            z22 = false;
                        }
                        if (z20) {
                            if (z16 && !z8 && !z10 && solverVariableM24431q5 == solverVariable && solverVariableM24431q6 == solverVariable2) {
                                z23 = false;
                                i19 = 8;
                                i18 = 8;
                                z24 = false;
                            } else {
                                z23 = z3;
                                i18 = i15;
                                z24 = z22;
                                i19 = i14;
                            }
                            constraintWidget = constraintWidgetM25243N;
                            linearSystem.m24419c(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), f3, solverVariableM24431q6, solverVariableM24431q4, constraintAnchor2.m25195f(), i18);
                            i14 = i19;
                            z22 = z24;
                        } else {
                            constraintWidget = constraintWidgetM25243N;
                            z23 = z3;
                        }
                        if (this.f33091u0 != 8 && !constraintAnchor2.m25202m()) {
                            return;
                        }
                        if (z19) {
                            if (z23 && solverVariableM24431q5 != solverVariableM24431q6 && !z16 && ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier))) {
                                i14 = 6;
                            }
                            linearSystem.m24424h(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), i14);
                            solverVariableM24431q4 = solverVariableM24431q4;
                            linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), i14);
                        } else {
                            solverVariableM24431q4 = solverVariableM24431q4;
                        }
                        if (z23 || !z11 || (constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                            constraintWidget2 = constraintWidget;
                        } else {
                            constraintWidget2 = constraintWidget;
                            if (constraintWidget7 != constraintWidget2) {
                                i14 = 6;
                                iMax = 6;
                                z22 = true;
                            }
                            if (z22) {
                                if (z21 && (!z10 || z4)) {
                                    if (constraintWidget6 != constraintWidget2 && constraintWidget7 != constraintWidget2) {
                                        i32 = iMax;
                                    }
                                    if ((constraintWidget6 instanceof Guideline) || (constraintWidget7 instanceof Guideline)) {
                                        i32 = 5;
                                    }
                                    if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                        i32 = 5;
                                    }
                                    if (z10) {
                                        i17 = 5;
                                    } else {
                                        i17 = i32;
                                    }
                                    iMax = Math.max(i17, iMax);
                                }
                                if (z23) {
                                    iMin2 = Math.min(i14, iMax);
                                    if (z7 || z10 || !(constraintWidget6 == constraintWidget2 || constraintWidget7 == constraintWidget2)) {
                                        iMax = iMin2;
                                    } else {
                                        iMax = 4;
                                    }
                                }
                                linearSystem.m24421e(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), iMax);
                                linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), iMax);
                            }
                            if (z23) {
                                if (solverVariable == solverVariableM24431q5) {
                                    iM25195f2 = constraintAnchor.m25195f();
                                } else {
                                    iM25195f2 = 0;
                                }
                                if (solverVariableM24431q5 != solverVariable) {
                                    linearSystem.m24424h(solverVariableM24431q3, solverVariable, iM25195f2, 5);
                                }
                            }
                            if (z23 || !z16 || i5 != 0 || i13 != 0) {
                                iM25195f = 0;
                            } else if (z16 && i25 == 3) {
                                iM25195f = 0;
                                linearSystem.m24424h(solverVariableM24431q4, solverVariableM24431q3, 0, 8);
                            } else {
                                iM25195f = 0;
                                linearSystem.m24424h(solverVariableM24431q4, solverVariableM24431q3, 0, 5);
                            }
                        }
                        iMax = i16;
                        if (z22) {
                            if (z21) {
                                if (constraintWidget6 != constraintWidget2) {
                                    i32 = iMax;
                                }
                                if (constraintWidget6 instanceof Guideline) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (constraintWidget6 instanceof Barrier) {
                                    i32 = 5;
                                } else {
                                    i32 = 5;
                                }
                                if (z10) {
                                    i17 = 5;
                                } else {
                                    i17 = i32;
                                }
                                iMax = Math.max(i17, iMax);
                            }
                            if (z23) {
                                iMin2 = Math.min(i14, iMax);
                                if (z7) {
                                    iMax = iMin2;
                                } else {
                                    iMax = iMin2;
                                }
                            }
                            linearSystem.m24421e(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), iMax);
                            linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), iMax);
                        }
                        if (z23) {
                            if (solverVariable == solverVariableM24431q5) {
                                iM25195f2 = constraintAnchor.m25195f();
                            } else {
                                iM25195f2 = 0;
                            }
                            if (solverVariableM24431q5 != solverVariable) {
                                linearSystem.m24424h(solverVariableM24431q3, solverVariable, iM25195f2, 5);
                            }
                        }
                        if (z23) {
                            iM25195f = 0;
                        } else {
                            iM25195f = 0;
                        }
                    } else if (solverVariableM24431q5.f31891i && solverVariableM24431q6.f31891i) {
                        linearSystem.m24419c(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), f3, solverVariableM24431q6, solverVariableM24431q4, constraintAnchor2.m25195f(), 8);
                        if (z3 && z17) {
                            int iM25195f3 = constraintAnchor2.f32989f != null ? constraintAnchor2.m25195f() : 0;
                            if (solverVariableM24431q6 != solverVariable2) {
                                linearSystem.m24424h(solverVariable2, solverVariableM24431q4, iM25195f3, 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i15 = 6;
                    i14 = 5;
                    i16 = 4;
                    z20 = true;
                    z19 = true;
                    z21 = false;
                    if (z19) {
                        z22 = true;
                    } else {
                        z22 = true;
                    }
                    if (z20) {
                        if (z16) {
                            z23 = z3;
                            i18 = i15;
                            z24 = z22;
                            i19 = i14;
                        } else {
                            z23 = z3;
                            i18 = i15;
                            z24 = z22;
                            i19 = i14;
                        }
                        constraintWidget = constraintWidgetM25243N;
                        linearSystem.m24419c(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), f3, solverVariableM24431q6, solverVariableM24431q4, constraintAnchor2.m25195f(), i18);
                        i14 = i19;
                        z22 = z24;
                    } else {
                        constraintWidget = constraintWidgetM25243N;
                        z23 = z3;
                    }
                    if (this.f33091u0 != 8) {
                    }
                    if (z19) {
                        if (z23) {
                            i14 = 6;
                        }
                        linearSystem.m24424h(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), i14);
                        solverVariableM24431q4 = solverVariableM24431q4;
                        linearSystem.m24426j(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), i14);
                    } else {
                        solverVariableM24431q4 = solverVariableM24431q4;
                    }
                    if (z23) {
                        constraintWidget2 = constraintWidget;
                        iMax = i16;
                    } else {
                        constraintWidget2 = constraintWidget;
                        iMax = i16;
                    }
                    if (z22) {
                        if (z21) {
                            if (constraintWidget6 != constraintWidget2) {
                                i32 = iMax;
                            }
                            if (constraintWidget6 instanceof Guideline) {
                                i32 = 5;
                            } else {
                                i32 = 5;
                            }
                            if (constraintWidget6 instanceof Barrier) {
                                i32 = 5;
                            } else {
                                i32 = 5;
                            }
                            if (z10) {
                                i17 = 5;
                            } else {
                                i17 = i32;
                            }
                            iMax = Math.max(i17, iMax);
                        }
                        if (z23) {
                            iMin2 = Math.min(i14, iMax);
                            if (z7) {
                                iMax = iMin2;
                            } else {
                                iMax = iMin2;
                            }
                        }
                        linearSystem.m24421e(solverVariableM24431q3, solverVariableM24431q5, constraintAnchor.m25195f(), iMax);
                        linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), iMax);
                    }
                    if (z23) {
                        if (solverVariable == solverVariableM24431q5) {
                            iM25195f2 = constraintAnchor.m25195f();
                        } else {
                            iM25195f2 = 0;
                        }
                        if (solverVariableM24431q5 != solverVariable) {
                            linearSystem.m24424h(solverVariableM24431q3, solverVariable, iM25195f2, 5);
                        }
                    }
                    if (z23) {
                        iM25195f = 0;
                    } else {
                        iM25195f = 0;
                    }
                }
                i23 = 5;
            } else {
                linearSystem.m24421e(solverVariableM24431q4, solverVariableM24431q6, -constraintAnchor2.m25195f(), 8);
                if (z3) {
                    if (this.f33068j && solverVariableM24431q3.f31891i && (constraintWidget3 = this.f33055c0) != null) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget3;
                        if (z2) {
                            constraintWidgetContainer.m25343H1(constraintAnchor);
                        } else {
                            constraintWidgetContainer.m25345M1(constraintAnchor);
                        }
                    } else {
                        linearSystem.m24424h(solverVariableM24431q3, solverVariable, 0, 5);
                    }
                }
                iM25195f = 0;
                z23 = z3;
                i23 = 5;
            }
            iM25195f = 0;
            z23 = z3;
            i23 = 5;
        }
        if (z23 && z17) {
            if (constraintAnchor2.f32989f != null) {
                iM25195f = constraintAnchor2.m25195f();
            }
            if (solverVariableM24431q6 != solverVariable2) {
                if (!this.f33068j || !solverVariableM24431q4.f31891i || (constraintWidget4 = this.f33055c0) == null) {
                    linearSystem.m24424h(solverVariable2, solverVariableM24431q4, iM25195f, i23);
                    return;
                }
                ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget4;
                if (z2) {
                    constraintWidgetContainer2.m25342G1(constraintAnchor2);
                } else {
                    constraintWidgetContainer2.m25344L1(constraintAnchor2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m25220j0(int i3) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i4 = i3 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f33048Y;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i4];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
        return (constraintAnchor4 == null || constraintAnchor4.f32989f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i4 + 1]).f32989f) == null || constraintAnchor2.f32989f != constraintAnchor) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public float m25221A() {
        return this.f33083q0;
    }

    /* JADX INFO: renamed from: A0 */
    public void m25222A0() {
        this.f33080p = false;
        this.f33082q = false;
        this.f33084r = false;
        this.f33086s = false;
        int size = this.f33049Z.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintAnchor) this.f33049Z.get(i3)).m25207r();
        }
    }

    /* JADX INFO: renamed from: B */
    public int m25223B() {
        return this.f33023J0;
    }

    /* JADX INFO: renamed from: B0 */
    public void mo25224B0(Cache cache) {
        this.f33036Q.m25208s(cache);
        this.f33038R.m25208s(cache);
        this.f33040S.m25208s(cache);
        this.f33042T.m25208s(cache);
        this.f33044U.m25208s(cache);
        this.f33047X.m25208s(cache);
        this.f33045V.m25208s(cache);
        this.f33046W.m25208s(cache);
    }

    /* JADX INFO: renamed from: C */
    public DimensionBehaviour m25225C() {
        return this.f33053b0[0];
    }

    /* JADX INFO: renamed from: D */
    public int m25226D() {
        ConstraintAnchor constraintAnchor = this.f33036Q;
        int i3 = constraintAnchor != null ? constraintAnchor.f32990g : 0;
        ConstraintAnchor constraintAnchor2 = this.f33040S;
        return constraintAnchor2 != null ? i3 + constraintAnchor2.f32990g : i3;
    }

    /* JADX INFO: renamed from: E */
    public int m25227E() {
        return this.f33032O;
    }

    /* JADX INFO: renamed from: F */
    public int m25228F() {
        return this.f33034P;
    }

    /* JADX INFO: renamed from: G */
    public int m25229G() {
        return m25269b0();
    }

    /* JADX INFO: renamed from: G0 */
    public void m25230G0(boolean z2) {
        this.f33093v0 = z2;
    }

    /* JADX INFO: renamed from: H */
    public int m25231H(int i3) {
        if (i3 == 0) {
            return m25267a0();
        }
        if (i3 == 1) {
            return m25330z();
        }
        return 0;
    }

    /* JADX INFO: renamed from: H0 */
    public void m25232H0(int i3) {
        this.f33077n0 = i3;
        this.f33026L = i3 > 0;
    }

    /* JADX INFO: renamed from: I */
    public int m25233I() {
        return this.f33022J[1];
    }

    /* JADX INFO: renamed from: I0 */
    public void m25234I0(Object obj) {
        this.f33087s0 = obj;
    }

    /* JADX INFO: renamed from: J */
    public int m25235J() {
        return this.f33022J[0];
    }

    /* JADX INFO: renamed from: J0 */
    public void m25236J0(String str) {
        this.f33095w0 = str;
    }

    /* JADX INFO: renamed from: K */
    public int m25237K() {
        return this.f33081p0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0087 A[PHI: r0
      0x0087: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:39:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0087 -> B:41:0x0088). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: K0 */
    public void m25238K0(String str) {
        float fAbs;
        int i3 = 0;
        if (str == null || str.length() == 0) {
            this.f33061f0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i4 = 0;
        int i5 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i4 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i5 = i4;
            i4 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i4);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = 0.0f;
                }
            } else {
                String strSubstring3 = str.substring(i4, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = 0.0f;
                } else {
                    float f3 = Float.parseFloat(strSubstring3);
                    float f4 = Float.parseFloat(strSubstring4);
                    if (f3 <= 0.0f || f4 <= 0.0f) {
                        fAbs = 0.0f;
                    } else {
                        fAbs = i5 == 1 ? Math.abs(f4 / f3) : Math.abs(f3 / f4);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i3 = (fAbs > i3 ? 1 : (fAbs == i3 ? 0 : -1));
        if (i3 > 0) {
            this.f33061f0 = fAbs;
            this.f33063g0 = i5;
        }
    }

    /* JADX INFO: renamed from: L */
    public int m25239L() {
        return this.f33079o0;
    }

    /* JADX INFO: renamed from: L0 */
    public void m25240L0(int i3) {
        if (this.f33026L) {
            int i4 = i3 - this.f33077n0;
            int i5 = this.f33059e0 + i4;
            this.f33067i0 = i4;
            this.f33038R.m25209t(i4);
            this.f33042T.m25209t(i5);
            this.f33044U.m25209t(i3);
            this.f33082q = true;
        }
    }

    /* JADX INFO: renamed from: M */
    public ConstraintWidget m25241M(int i3) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i3 != 0) {
            if (i3 == 1 && (constraintAnchor2 = (constraintAnchor = this.f33042T).f32989f) != null && constraintAnchor2.f32989f == constraintAnchor) {
                return constraintAnchor2.f32987d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f33040S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
        if (constraintAnchor4 == null || constraintAnchor4.f32989f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f32987d;
    }

    /* JADX INFO: renamed from: M0 */
    public void m25242M0(int i3, int i4) {
        if (this.f33080p) {
            return;
        }
        this.f33036Q.m25209t(i3);
        this.f33040S.m25209t(i4);
        this.f33065h0 = i3;
        this.f33057d0 = i4 - i3;
        this.f33080p = true;
    }

    /* JADX INFO: renamed from: N */
    public ConstraintWidget m25243N() {
        return this.f33055c0;
    }

    /* JADX INFO: renamed from: N0 */
    public void m25244N0(int i3) {
        this.f33036Q.m25209t(i3);
        this.f33065h0 = i3;
    }

    /* JADX INFO: renamed from: O */
    public ConstraintWidget m25245O(int i3) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i3 != 0) {
            if (i3 == 1 && (constraintAnchor2 = (constraintAnchor = this.f33038R).f32989f) != null && constraintAnchor2.f32989f == constraintAnchor) {
                return constraintAnchor2.f32987d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f33036Q;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
        if (constraintAnchor4 == null || constraintAnchor4.f32989f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f32987d;
    }

    /* JADX INFO: renamed from: O0 */
    public void m25246O0(int i3) {
        this.f33038R.m25209t(i3);
        this.f33067i0 = i3;
    }

    /* JADX INFO: renamed from: P */
    public int m25247P() {
        return m25269b0() + this.f33057d0;
    }

    /* JADX INFO: renamed from: P0 */
    public void m25248P0(int i3, int i4) {
        if (this.f33082q) {
            return;
        }
        this.f33038R.m25209t(i3);
        this.f33042T.m25209t(i4);
        this.f33067i0 = i3;
        this.f33059e0 = i4 - i3;
        if (this.f33026L) {
            this.f33044U.m25209t(i3 + this.f33077n0);
        }
        this.f33082q = true;
    }

    /* JADX INFO: renamed from: Q */
    public WidgetRun m25249Q(int i3) {
        if (i3 == 0) {
            return this.f33058e;
        }
        if (i3 == 1) {
            return this.f33060f;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m25250Q0(int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9 = i5 - i3;
        int i10 = i6 - i4;
        this.f33065h0 = i3;
        this.f33067i0 = i4;
        if (this.f33091u0 == 8) {
            this.f33057d0 = 0;
            this.f33059e0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f33053b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i9 < (i8 = this.f33057d0)) {
            i9 = i8;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i10 < (i7 = this.f33059e0)) {
            i10 = i7;
        }
        this.f33057d0 = i9;
        this.f33059e0 = i10;
        int i11 = this.f33081p0;
        if (i10 < i11) {
            this.f33059e0 = i11;
        }
        int i12 = this.f33079o0;
        if (i9 < i12) {
            this.f33057d0 = i12;
        }
        int i13 = this.f33004A;
        if (i13 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f33057d0 = Math.min(this.f33057d0, i13);
        }
        int i14 = this.f33010D;
        if (i14 > 0 && this.f33053b0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f33059e0 = Math.min(this.f33059e0, i14);
        }
        int i15 = this.f33057d0;
        if (i9 != i15) {
            this.f33072l = i15;
        }
        int i16 = this.f33059e0;
        if (i10 != i16) {
            this.f33074m = i16;
        }
    }

    /* JADX INFO: renamed from: R */
    public void mo25251R(StringBuilder sb) {
        sb.append("  " + this.f33078o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f33057d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f33059e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f33065h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f33067i0);
        sb.append("\n");
        m25217T(sb, TtmlNode.LEFT, this.f33036Q);
        m25217T(sb, "top", this.f33038R);
        m25217T(sb, TtmlNode.RIGHT, this.f33040S);
        m25217T(sb, "bottom", this.f33042T);
        m25217T(sb, "baseline", this.f33044U);
        m25217T(sb, "centerX", this.f33045V);
        m25217T(sb, "centerY", this.f33046W);
        m25216S(sb, "    width", this.f33057d0, this.f33079o0, this.f33022J[0], this.f33072l, this.f33100z, this.f33094w, this.f33006B, this.f33053b0[0], this.f33031N0[0]);
        m25216S(sb, "    height", this.f33059e0, this.f33081p0, this.f33022J[1], this.f33074m, this.f33008C, this.f33096x, this.f33012E, this.f33053b0[1], this.f33031N0[1]);
        m25215F0(sb, "    dimensionRatio", this.f33061f0, this.f33063g0);
        m25212C0(sb, "    horizontalBias", this.f33083q0, f33003U0);
        m25212C0(sb, "    verticalBias", this.f33085r0, f33003U0);
        m25213D0(sb, "    horizontalChainStyle", this.f33023J0, 0);
        m25213D0(sb, "    verticalChainStyle", this.f33025K0, 0);
        sb.append("  }");
    }

    /* JADX INFO: renamed from: R0 */
    public void m25252R0(boolean z2) {
        this.f33026L = z2;
    }

    /* JADX INFO: renamed from: S0 */
    public void m25253S0(int i3) {
        this.f33059e0 = i3;
        int i4 = this.f33081p0;
        if (i3 < i4) {
            this.f33059e0 = i4;
        }
    }

    /* JADX INFO: renamed from: T0 */
    public void m25254T0(float f3) {
        this.f33083q0 = f3;
    }

    /* JADX INFO: renamed from: U */
    public int m25255U() {
        return m25271c0();
    }

    /* JADX INFO: renamed from: U0 */
    public void m25256U0(int i3) {
        this.f33023J0 = i3;
    }

    /* JADX INFO: renamed from: V */
    public float m25257V() {
        return this.f33085r0;
    }

    /* JADX INFO: renamed from: V0 */
    public void m25258V0(int i3, int i4) {
        this.f33065h0 = i3;
        int i5 = i4 - i3;
        this.f33057d0 = i5;
        int i6 = this.f33079o0;
        if (i5 < i6) {
            this.f33057d0 = i6;
        }
    }

    /* JADX INFO: renamed from: W */
    public int m25259W() {
        return this.f33025K0;
    }

    /* JADX INFO: renamed from: W0 */
    public void m25260W0(DimensionBehaviour dimensionBehaviour) {
        this.f33053b0[0] = dimensionBehaviour;
    }

    /* JADX INFO: renamed from: X */
    public DimensionBehaviour m25261X() {
        return this.f33053b0[1];
    }

    /* JADX INFO: renamed from: X0 */
    public void m25262X0(int i3, int i4, int i5, float f3) {
        this.f33094w = i3;
        this.f33100z = i4;
        if (i5 == Integer.MAX_VALUE) {
            i5 = 0;
        }
        this.f33004A = i5;
        this.f33006B = f3;
        if (f3 <= 0.0f || f3 >= 1.0f || i3 != 0) {
            return;
        }
        this.f33094w = 2;
    }

    /* JADX INFO: renamed from: Y */
    public int m25263Y() {
        int i3 = this.f33036Q != null ? this.f33038R.f32990g : 0;
        return this.f33040S != null ? i3 + this.f33042T.f32990g : i3;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m25264Y0(float f3) {
        this.f33031N0[0] = f3;
    }

    /* JADX INFO: renamed from: Z */
    public int m25265Z() {
        return this.f33091u0;
    }

    /* JADX INFO: renamed from: Z0 */
    protected void m25266Z0(int i3, boolean z2) {
        this.f33051a0[i3] = z2;
    }

    /* JADX INFO: renamed from: a0 */
    public int m25267a0() {
        if (this.f33091u0 == 8) {
            return 0;
        }
        return this.f33057d0;
    }

    /* JADX INFO: renamed from: a1 */
    public void m25268a1(boolean z2) {
        this.f33028M = z2;
    }

    /* JADX INFO: renamed from: b0 */
    public int m25269b0() {
        ConstraintWidget constraintWidget = this.f33055c0;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f33065h0 : ((ConstraintWidgetContainer) constraintWidget).f33116d1 + this.f33065h0;
    }

    /* JADX INFO: renamed from: b1 */
    public void m25270b1(boolean z2) {
        this.f33030N = z2;
    }

    /* JADX INFO: renamed from: c0 */
    public int m25271c0() {
        ConstraintWidget constraintWidget = this.f33055c0;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f33067i0 : ((ConstraintWidgetContainer) constraintWidget).f33117e1 + this.f33067i0;
    }

    /* JADX INFO: renamed from: c1 */
    public void m25272c1(int i3, int i4) {
        this.f33032O = i3;
        this.f33034P = i4;
        m25280f1(false);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m25273d0() {
        return this.f33026L;
    }

    /* JADX INFO: renamed from: d1 */
    public void m25274d1(int i3) {
        this.f33022J[1] = i3;
    }

    /* JADX INFO: renamed from: e */
    public void m25275e(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet hashSet, int i3, boolean z2) {
        if (z2) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.m25438a(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            mo25165g(linearSystem, constraintWidgetContainer.m25360c2(64));
        }
        if (i3 == 0) {
            HashSet hashSetM25193d = this.f33036Q.m25193d();
            if (hashSetM25193d != null) {
                Iterator it = hashSetM25193d.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).f32987d.m25275e(constraintWidgetContainer, linearSystem, hashSet, i3, true);
                }
            }
            HashSet hashSetM25193d2 = this.f33040S.m25193d();
            if (hashSetM25193d2 != null) {
                Iterator it2 = hashSetM25193d2.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).f32987d.m25275e(constraintWidgetContainer, linearSystem, hashSet, i3, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetM25193d3 = this.f33038R.m25193d();
        if (hashSetM25193d3 != null) {
            Iterator it3 = hashSetM25193d3.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).f32987d.m25275e(constraintWidgetContainer, linearSystem, hashSet, i3, true);
            }
        }
        HashSet hashSetM25193d4 = this.f33042T.m25193d();
        if (hashSetM25193d4 != null) {
            Iterator it4 = hashSetM25193d4.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).f32987d.m25275e(constraintWidgetContainer, linearSystem, hashSet, i3, true);
            }
        }
        HashSet hashSetM25193d5 = this.f33044U.m25193d();
        if (hashSetM25193d5 != null) {
            Iterator it5 = hashSetM25193d5.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).f32987d.m25275e(constraintWidgetContainer, linearSystem, hashSet, i3, true);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m25276e0(int i3) {
        if (i3 == 0) {
            return (this.f33036Q.f32989f != null ? 1 : 0) + (this.f33040S.f32989f != null ? 1 : 0) < 2;
        }
        return ((this.f33038R.f32989f != null ? 1 : 0) + (this.f33042T.f32989f != null ? 1 : 0)) + (this.f33044U.f32989f != null ? 1 : 0) < 2;
    }

    /* JADX INFO: renamed from: e1 */
    public void m25277e1(int i3) {
        this.f33022J[0] = i3;
    }

    /* JADX INFO: renamed from: f */
    boolean m25278f() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m25279f0() {
        int size = this.f33049Z.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((ConstraintAnchor) this.f33049Z.get(i3)).m25202m()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f1 */
    public void m25280f1(boolean z2) {
        this.f33066i = z2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:207:0x0302  */
    /* JADX WARN: Code duplicated, block: B:209:0x0305  */
    /* JADX WARN: Code duplicated, block: B:210:0x0308  */
    /* JADX WARN: Code duplicated, block: B:222:0x0337  */
    /* JADX WARN: Code duplicated, block: B:234:0x038f  */
    /* JADX WARN: Code duplicated, block: B:237:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:241:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:245:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:246:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:266:0x049f  */
    /* JADX WARN: Code duplicated, block: B:269:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:270:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:310:0x0595  */
    /* JADX WARN: Code duplicated, block: B:313:0x059d  */
    /* JADX WARN: Code duplicated, block: B:315:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:316:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:319:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:321:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:324:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        boolean z3;
        boolean z4;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z5;
        boolean z6;
        int i3;
        int i4;
        boolean z7;
        int i5;
        boolean z8;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z9;
        int i6;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        LinearSystem linearSystem2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        int i7;
        int i8;
        char c3;
        boolean z10;
        boolean z11;
        Metrics metrics;
        boolean z12;
        VerticalWidgetRun verticalWidgetRun;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariableM24431q;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableM24431q2;
        DimensionBehaviour[] dimensionBehaviourArr;
        boolean z13;
        HorizontalWidgetRun horizontalWidgetRun;
        int i9;
        int i10;
        boolean zM25296m0;
        boolean zM25301o0;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        SolverVariable solverVariableM24431q3 = linearSystem.m24431q(this.f33036Q);
        SolverVariable solverVariableM24431q4 = linearSystem.m24431q(this.f33040S);
        SolverVariable solverVariableM24431q5 = linearSystem.m24431q(this.f33038R);
        SolverVariable solverVariableM24431q6 = linearSystem.m24431q(this.f33042T);
        SolverVariable solverVariableM24431q7 = linearSystem.m24431q(this.f33044U);
        ConstraintWidget constraintWidget5 = this.f33055c0;
        if (constraintWidget5 == null) {
            z3 = false;
            z4 = false;
        } else {
            boolean z14 = constraintWidget5 != null && constraintWidget5.f33053b0[0] == DimensionBehaviour.WRAP_CONTENT;
            boolean z15 = constraintWidget5 != null && constraintWidget5.f33053b0[1] == DimensionBehaviour.WRAP_CONTENT;
            int i11 = this.f33092v;
            if (i11 == 1) {
                z3 = z14;
                z4 = false;
            } else if (i11 == 2) {
                z4 = z15;
                z3 = false;
            } else if (i11 != 3) {
                z4 = z15;
                z3 = z14;
            } else {
                z3 = false;
                z4 = false;
            }
        }
        if (this.f33091u0 == 8 && !this.f33093v0 && !m25279f0()) {
            boolean[] zArr = this.f33051a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z16 = this.f33080p;
        if (z16 || this.f33082q) {
            if (z16) {
                linearSystem.m24422f(solverVariableM24431q3, this.f33065h0);
                linearSystem.m24422f(solverVariableM24431q4, this.f33065h0 + this.f33057d0);
                if (z3 && (constraintWidget2 = this.f33055c0) != null) {
                    if (this.f33070k) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.m25343H1(this.f33036Q);
                        constraintWidgetContainer.m25342G1(this.f33040S);
                    } else {
                        linearSystem.m24424h(linearSystem.m24431q(constraintWidget2.f33040S), solverVariableM24431q4, 0, 5);
                    }
                }
            }
            if (this.f33082q) {
                linearSystem.m24422f(solverVariableM24431q5, this.f33067i0);
                linearSystem.m24422f(solverVariableM24431q6, this.f33067i0 + this.f33059e0);
                if (this.f33044U.m25202m()) {
                    linearSystem.m24422f(solverVariableM24431q7, this.f33067i0 + this.f33077n0);
                }
                if (z4 && (constraintWidget = this.f33055c0) != null) {
                    if (this.f33070k) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.m25345M1(this.f33038R);
                        constraintWidgetContainer2.m25344L1(this.f33042T);
                    } else {
                        linearSystem.m24424h(linearSystem.m24431q(constraintWidget.f33042T), solverVariableM24431q6, 0, 5);
                    }
                }
            }
            if (this.f33080p && this.f33082q) {
                this.f33080p = false;
                this.f33082q = false;
                return;
            }
        }
        Metrics metrics2 = LinearSystem.f31815x;
        if (metrics2 != null) {
            metrics2.f31871z++;
        }
        if (z2 && (horizontalWidgetRun2 = this.f33058e) != null && (verticalWidgetRun2 = this.f33060f) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun2.f33294h;
            if (dependencyNode.f33244j && horizontalWidgetRun2.f33295i.f33244j && verticalWidgetRun2.f33294h.f33244j && verticalWidgetRun2.f33295i.f33244j) {
                if (metrics2 != null) {
                    metrics2.f31864s++;
                }
                linearSystem.m24422f(solverVariableM24431q3, dependencyNode.f33241g);
                linearSystem.m24422f(solverVariableM24431q4, this.f33058e.f33295i.f33241g);
                linearSystem.m24422f(solverVariableM24431q5, this.f33060f.f33294h.f33241g);
                linearSystem.m24422f(solverVariableM24431q6, this.f33060f.f33295i.f33241g);
                linearSystem.m24422f(solverVariableM24431q7, this.f33060f.f33270k.f33241g);
                if (this.f33055c0 != null) {
                    if (z3 && this.f33062g[0] && !m25296m0()) {
                        linearSystem.m24424h(linearSystem.m24431q(this.f33055c0.f33040S), solverVariableM24431q4, 0, 8);
                    }
                    if (z4 && this.f33062g[1] && !m25301o0()) {
                        linearSystem.m24424h(linearSystem.m24431q(this.f33055c0.f33042T), solverVariableM24431q6, 0, 8);
                    }
                }
                this.f33080p = false;
                this.f33082q = false;
                return;
            }
        }
        if (metrics2 != null) {
            metrics2.f31865t++;
        }
        if (this.f33055c0 != null) {
            if (m25220j0(0)) {
                ((ConstraintWidgetContainer) this.f33055c0).m25340D1(this, 0);
                zM25296m0 = true;
            } else {
                zM25296m0 = m25296m0();
            }
            if (m25220j0(1)) {
                ((ConstraintWidgetContainer) this.f33055c0).m25340D1(this, 1);
                zM25301o0 = true;
            } else {
                zM25301o0 = m25301o0();
            }
            if (!zM25296m0 && z3 && this.f33091u0 != 8 && this.f33036Q.f32989f == null && this.f33040S.f32989f == null) {
                linearSystem.m24424h(linearSystem.m24431q(this.f33055c0.f33040S), solverVariableM24431q4, 0, 1);
            }
            if (!zM25301o0 && z4 && this.f33091u0 != 8 && this.f33038R.f32989f == null && this.f33042T.f32989f == null && this.f33044U == null) {
                linearSystem.m24424h(linearSystem.m24431q(this.f33055c0.f33042T), solverVariableM24431q6, 0, 1);
            }
            z6 = zM25296m0;
            z5 = zM25301o0;
        } else {
            z5 = false;
            z6 = false;
        }
        int i12 = this.f33057d0;
        int i13 = this.f33079o0;
        if (i12 >= i13) {
            i13 = i12;
        }
        int i14 = this.f33059e0;
        int i15 = this.f33081p0;
        if (i14 >= i15) {
            i15 = i14;
        }
        DimensionBehaviour[] dimensionBehaviourArr2 = this.f33053b0;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr2[0];
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        int i16 = i13;
        boolean z17 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr2[1];
        int i17 = i15;
        boolean z18 = dimensionBehaviour5 != dimensionBehaviour4;
        int i18 = this.f33063g0;
        this.f33018H = i18;
        float f3 = this.f33061f0;
        this.f33020I = f3;
        int i19 = this.f33094w;
        int i20 = this.f33096x;
        if (f3 <= 0.0f || this.f33091u0 == 8) {
            i19 = i19;
            i20 = i20;
            i3 = i16;
            i4 = i17;
            z7 = false;
        } else {
            if (dimensionBehaviour3 == dimensionBehaviour4 && i19 == 0) {
                i19 = 3;
            }
            if (dimensionBehaviour5 == dimensionBehaviour4 && i20 == 0) {
                i20 = 3;
            }
            if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4) {
                i10 = 3;
                if (i19 == 3 && i20 == 3) {
                    m25321v1(z3, z4, z17, z18);
                }
                i3 = i16;
                i4 = i17;
                z7 = true;
            } else {
                i10 = 3;
            }
            if (dimensionBehaviour3 == dimensionBehaviour4 && i19 == i10) {
                this.f33018H = 0;
                i3 = (int) (f3 * i14);
                if (dimensionBehaviour5 != dimensionBehaviour4) {
                    i20 = i20;
                    i4 = i17;
                    z7 = false;
                    i19 = 4;
                } else {
                    i4 = i17;
                    z7 = true;
                }
            } else if (dimensionBehaviour5 == dimensionBehaviour4 && i20 == i10) {
                this.f33018H = 1;
                if (i18 == -1) {
                    this.f33020I = 1.0f / f3;
                }
                i4 = (int) (this.f33020I * i12);
                i19 = i19;
                if (dimensionBehaviour3 != dimensionBehaviour4) {
                    i3 = i16;
                    z7 = false;
                    i20 = 4;
                } else {
                    i20 = i20;
                    i3 = i16;
                    z7 = true;
                }
            } else {
                i3 = i16;
                i4 = i17;
                z7 = true;
            }
        }
        int[] iArr = this.f33098y;
        iArr[0] = i19;
        iArr[1] = i20;
        this.f33064h = z7;
        if (z7) {
            int i21 = this.f33018H;
            i5 = -1;
            boolean z19 = i21 == 0 || i21 == -1;
            if (z7 || !((i9 = this.f33018H) == 1 || i9 == i5)) {
                z8 = false;
            } else {
                z8 = true;
            }
            dimensionBehaviour = this.f33053b0[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9) {
                i6 = 0;
            } else {
                i6 = i3;
            }
            boolean z20 = !this.f33047X.m25204o();
            boolean[] zArr2 = this.f33051a0;
            boolean z21 = zArr2[0];
            boolean z22 = zArr2[1];
            if (this.f33088t != 2 || this.f33080p) {
                solverVariable = solverVariableM24431q4;
                solverVariable2 = solverVariableM24431q3;
            } else if (!z2 || (horizontalWidgetRun = this.f33058e) == null) {
                constraintWidget3 = this.f33055c0;
                if (constraintWidget3 != null) {
                    solverVariableM24431q = linearSystem.m24431q(constraintWidget3.f33040S);
                } else {
                    solverVariableM24431q = null;
                }
                constraintWidget4 = this.f33055c0;
                if (constraintWidget4 != null) {
                    solverVariableM24431q2 = linearSystem.m24431q(constraintWidget4.f33036Q);
                } else {
                    solverVariableM24431q2 = null;
                }
                boolean z23 = this.f33062g[0];
                dimensionBehaviourArr = this.f33053b0;
                DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[0];
                ConstraintAnchor constraintAnchor = this.f33036Q;
                ConstraintAnchor constraintAnchor2 = this.f33040S;
                int i22 = this.f33065h0;
                int i23 = this.f33079o0;
                int i24 = this.f33022J[0];
                float f4 = this.f33083q0;
                if (dimensionBehaviourArr[1] == dimensionBehaviour4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                solverVariable = solverVariableM24431q4;
                solverVariable2 = solverVariableM24431q3;
                m25219i(linearSystem, true, z3, z4, z23, solverVariableM24431q2, solverVariableM24431q, dimensionBehaviour6, z9, constraintAnchor, constraintAnchor2, i22, i6, i23, i24, f4, z19, z13, z6, z5, z21, i19, i20, this.f33100z, this.f33004A, this.f33006B, z20);
            } else {
                DependencyNode dependencyNode2 = horizontalWidgetRun.f33294h;
                if (!dependencyNode2.f33244j || !horizontalWidgetRun.f33295i.f33244j) {
                    constraintWidget3 = this.f33055c0;
                    if (constraintWidget3 != null) {
                        solverVariableM24431q = linearSystem.m24431q(constraintWidget3.f33040S);
                    } else {
                        solverVariableM24431q = null;
                    }
                    constraintWidget4 = this.f33055c0;
                    if (constraintWidget4 != null) {
                        solverVariableM24431q2 = linearSystem.m24431q(constraintWidget4.f33036Q);
                    } else {
                        solverVariableM24431q2 = null;
                    }
                    boolean z24 = this.f33062g[0];
                    dimensionBehaviourArr = this.f33053b0;
                    DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[0];
                    ConstraintAnchor constraintAnchor3 = this.f33036Q;
                    ConstraintAnchor constraintAnchor4 = this.f33040S;
                    int i25 = this.f33065h0;
                    int i26 = this.f33079o0;
                    int i27 = this.f33022J[0];
                    float f5 = this.f33083q0;
                    if (dimensionBehaviourArr[1] == dimensionBehaviour4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    solverVariable = solverVariableM24431q4;
                    solverVariable2 = solverVariableM24431q3;
                    m25219i(linearSystem, true, z3, z4, z24, solverVariableM24431q2, solverVariableM24431q, dimensionBehaviour7, z9, constraintAnchor3, constraintAnchor4, i25, i6, i26, i27, f5, z19, z13, z6, z5, z21, i19, i20, this.f33100z, this.f33004A, this.f33006B, z20);
                } else if (z2) {
                    linearSystem.m24422f(solverVariableM24431q3, dependencyNode2.f33241g);
                    linearSystem.m24422f(solverVariableM24431q4, this.f33058e.f33295i.f33241g);
                    if (this.f33055c0 != null && z3 && this.f33062g[0] && !m25296m0()) {
                        linearSystem.m24424h(linearSystem.m24431q(this.f33055c0.f33040S), solverVariableM24431q4, 0, 8);
                    }
                    solverVariable = solverVariableM24431q4;
                    solverVariable2 = solverVariableM24431q3;
                } else {
                    solverVariable = solverVariableM24431q4;
                    solverVariable2 = solverVariableM24431q3;
                }
            }
            if (z2 || (verticalWidgetRun = this.f33060f) == null) {
                linearSystem2 = linearSystem;
                solverVariable3 = r27;
                solverVariable4 = r30;
                solverVariable5 = r31;
                i7 = 8;
                i8 = 0;
                c3 = 1;
                z10 = true;
            } else {
                DependencyNode dependencyNode3 = verticalWidgetRun.f33294h;
                if (dependencyNode3.f33244j && verticalWidgetRun.f33295i.f33244j) {
                    linearSystem2 = linearSystem;
                    solverVariable5 = solverVariableM24431q5;
                    linearSystem2.m24422f(solverVariable5, dependencyNode3.f33241g);
                    solverVariable4 = solverVariableM24431q6;
                    linearSystem2.m24422f(solverVariable4, this.f33060f.f33295i.f33241g);
                    solverVariable3 = solverVariableM24431q7;
                    linearSystem2.m24422f(solverVariable3, this.f33060f.f33270k.f33241g);
                    ConstraintWidget constraintWidget6 = this.f33055c0;
                    if (constraintWidget6 == null || z5 || !z4) {
                        i7 = 8;
                        i8 = 0;
                        c3 = 1;
                    } else {
                        c3 = 1;
                        if (this.f33062g[1]) {
                            i7 = 8;
                            i8 = 0;
                            linearSystem2.m24424h(linearSystem2.m24431q(constraintWidget6.f33042T), solverVariable4, 0, 8);
                        } else {
                            i7 = 8;
                            i8 = 0;
                        }
                    }
                    z10 = false;
                } else {
                    linearSystem2 = linearSystem;
                    solverVariable3 = r27;
                    solverVariable4 = r30;
                    solverVariable5 = r31;
                    i7 = 8;
                    i8 = 0;
                    c3 = 1;
                    z10 = true;
                }
            }
            if (this.f33090u == 2) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (!z11 && !this.f33082q) {
                boolean z25 = this.f33053b0[c3] == dimensionBehaviour2 && (this instanceof ConstraintWidgetContainer);
                if (z25) {
                    i4 = 0;
                }
                ConstraintWidget constraintWidget7 = this.f33055c0;
                SolverVariable solverVariableM24431q8 = constraintWidget7 != null ? linearSystem2.m24431q(constraintWidget7.f33042T) : null;
                ConstraintWidget constraintWidget8 = this.f33055c0;
                SolverVariable solverVariableM24431q9 = constraintWidget8 != null ? linearSystem2.m24431q(constraintWidget8.f33038R) : null;
                if (this.f33077n0 > 0 || this.f33091u0 == i7) {
                    ConstraintAnchor constraintAnchor5 = this.f33044U;
                    if (constraintAnchor5.f32989f != null) {
                        linearSystem2.m24421e(solverVariable3, solverVariable5, m25309r(), i7);
                        linearSystem2.m24421e(solverVariable3, linearSystem2.m24431q(this.f33044U.f32989f), this.f33044U.m25195f(), i7);
                        if (z4 != 0) {
                            linearSystem2.m24424h(solverVariableM24431q8, linearSystem2.m24431q(this.f33042T), i8, 5);
                        }
                        z12 = false;
                    } else {
                        if (this.f33091u0 == i7) {
                            linearSystem2.m24421e(solverVariable3, solverVariable5, constraintAnchor5.m25195f(), i7);
                        } else {
                            linearSystem2.m24421e(solverVariable3, solverVariable5, m25309r(), i7);
                        }
                        z12 = z20;
                    }
                } else {
                    z12 = z20;
                }
                boolean z26 = this.f33062g[c3];
                DimensionBehaviour[] dimensionBehaviourArr3 = this.f33053b0;
                m25219i(linearSystem, false, z4, z3, z26, solverVariableM24431q9, solverVariableM24431q8, dimensionBehaviourArr3[c3], z25, this.f33038R, this.f33042T, this.f33067i0, i4, this.f33081p0, this.f33022J[c3], this.f33085r0, z8, dimensionBehaviourArr3[0] == dimensionBehaviour4, z5, z6, z22, i20, i19, this.f33008C, this.f33010D, this.f33012E, z12);
            }
            if (z7) {
                if (this.f33018H == 1) {
                    linearSystem.m24427k(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.f33020I, 8);
                } else {
                    linearSystem.m24427k(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.f33020I, 8);
                }
            }
            if (this.f33047X.m25204o()) {
                linearSystem.m24418b(this, this.f33047X.m25199j().m25197h(), (float) Math.toRadians(this.f33024K + 90.0f), this.f33047X.m25195f());
            }
            this.f33080p = false;
            this.f33082q = false;
            metrics = LinearSystem.f31815x;
            if (metrics != null) {
                metrics.f31843H = linearSystem.m24436y();
                LinearSystem.f31815x.f31844I = linearSystem.m24437z();
            }
        }
        i5 = -1;
        if (z7) {
            z8 = false;
        } else {
            z8 = false;
        }
        dimensionBehaviour = this.f33053b0[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z9 = false;
        } else {
            z9 = false;
        }
        if (z9) {
            i6 = 0;
        } else {
            i6 = i3;
        }
        boolean z27 = !this.f33047X.m25204o();
        boolean[] zArr3 = this.f33051a0;
        boolean z28 = zArr3[0];
        boolean z29 = zArr3[1];
        if (this.f33088t != 2) {
            solverVariable = solverVariableM24431q4;
            solverVariable2 = solverVariableM24431q3;
        } else {
            solverVariable = solverVariableM24431q4;
            solverVariable2 = solverVariableM24431q3;
        }
        if (z2) {
            linearSystem2 = linearSystem;
            solverVariable3 = r27;
            solverVariable4 = r30;
            solverVariable5 = r31;
            i7 = 8;
            i8 = 0;
            c3 = 1;
            z10 = true;
        } else {
            linearSystem2 = linearSystem;
            solverVariable3 = r27;
            solverVariable4 = r30;
            solverVariable5 = r31;
            i7 = 8;
            i8 = 0;
            c3 = 1;
            z10 = true;
        }
        if (this.f33090u == 2) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if (!z11) {
        }
        if (z7) {
            if (this.f33018H == 1) {
                linearSystem.m24427k(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.f33020I, 8);
            } else {
                linearSystem.m24427k(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.f33020I, 8);
            }
        }
        if (this.f33047X.m25204o()) {
            linearSystem.m24418b(this, this.f33047X.m25199j().m25197h(), (float) Math.toRadians(this.f33024K + 90.0f), this.f33047X.m25195f());
        }
        this.f33080p = false;
        this.f33082q = false;
        metrics = LinearSystem.f31815x;
        if (metrics != null) {
            metrics.f31843H = linearSystem.m24436y();
            LinearSystem.f31815x.f31844I = linearSystem.m24437z();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m25281g0() {
        return (this.f33072l == -1 && this.f33074m == -1) ? false : true;
    }

    /* JADX INFO: renamed from: g1 */
    public void m25282g1(int i3) {
        if (i3 < 0) {
            this.f33081p0 = 0;
        } else {
            this.f33081p0 = i3;
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean mo25181h() {
        return this.f33091u0 != 8;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m25283h0(int i3, int i4) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i3 == 0) {
            ConstraintAnchor constraintAnchor3 = this.f33036Q.f32989f;
            return constraintAnchor3 != null && constraintAnchor3.m25203n() && (constraintAnchor2 = this.f33040S.f32989f) != null && constraintAnchor2.m25203n() && (this.f33040S.f32989f.m25194e() - this.f33040S.m25195f()) - (this.f33036Q.f32989f.m25194e() + this.f33036Q.m25195f()) >= i4;
        }
        ConstraintAnchor constraintAnchor4 = this.f33038R.f32989f;
        return constraintAnchor4 != null && constraintAnchor4.m25203n() && (constraintAnchor = this.f33042T.f32989f) != null && constraintAnchor.m25203n() && (this.f33042T.f32989f.m25194e() - this.f33042T.m25195f()) - (this.f33038R.f32989f.m25194e() + this.f33038R.m25195f()) >= i4;
        return false;
    }

    /* JADX INFO: renamed from: h1 */
    public void m25284h1(int i3) {
        if (i3 < 0) {
            this.f33079o0 = 0;
        } else {
            this.f33079o0 = i3;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m25285i0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i3, int i4) {
        mo25306q(type).m25191b(constraintWidget.mo25306q(type2), i3, i4, true);
    }

    /* JADX INFO: renamed from: i1 */
    public void m25286i1(int i3, int i4) {
        this.f33065h0 = i3;
        this.f33067i0 = i4;
    }

    /* JADX INFO: renamed from: j */
    public void m25287j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        m25289k(type, constraintWidget, type2, 0);
    }

    /* JADX INFO: renamed from: j1 */
    public void m25288j1(ConstraintWidget constraintWidget) {
        this.f33055c0 = constraintWidget;
    }

    /* JADX INFO: renamed from: k */
    public void m25289k(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i3) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z2;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    m25289k(type6, constraintWidget, type2, 0);
                    m25289k(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    mo25306q(type5).m25190a(constraintWidget.mo25306q(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    m25289k(type7, constraintWidget, type2, 0);
                    m25289k(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    mo25306q(type5).m25190a(constraintWidget.mo25306q(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorMo25306q = mo25306q(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorMo25306q2 = mo25306q(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorMo25306q3 = mo25306q(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorMo25306q4 = mo25306q(type11);
            boolean z3 = true;
            if ((constraintAnchorMo25306q == null || !constraintAnchorMo25306q.m25204o()) && (constraintAnchorMo25306q2 == null || !constraintAnchorMo25306q2.m25204o())) {
                m25289k(type8, constraintWidget, type8, 0);
                m25289k(type9, constraintWidget, type9, 0);
                z2 = true;
            } else {
                z2 = false;
            }
            if ((constraintAnchorMo25306q3 == null || !constraintAnchorMo25306q3.m25204o()) && (constraintAnchorMo25306q4 == null || !constraintAnchorMo25306q4.m25204o())) {
                m25289k(type10, constraintWidget, type10, 0);
                m25289k(type11, constraintWidget, type11, 0);
            } else {
                z3 = false;
            }
            if (z2 && z3) {
                mo25306q(type5).m25190a(constraintWidget.mo25306q(type5), 0);
                return;
            }
            if (z2) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                mo25306q(type12).m25190a(constraintWidget.mo25306q(type12), 0);
                return;
            } else {
                if (z3) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    mo25306q(type13).m25190a(constraintWidget.mo25306q(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorMo25306q5 = mo25306q(type4);
            ConstraintAnchor constraintAnchorMo25306q6 = constraintWidget.mo25306q(type2);
            ConstraintAnchor constraintAnchorMo25306q7 = mo25306q(ConstraintAnchor.Type.RIGHT);
            constraintAnchorMo25306q5.m25190a(constraintAnchorMo25306q6, 0);
            constraintAnchorMo25306q7.m25190a(constraintAnchorMo25306q6, 0);
            mo25306q(type14).m25190a(constraintAnchorMo25306q6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorMo25306q8 = constraintWidget.mo25306q(type2);
            mo25306q(type3).m25190a(constraintAnchorMo25306q8, 0);
            mo25306q(ConstraintAnchor.Type.BOTTOM).m25190a(constraintAnchorMo25306q8, 0);
            mo25306q(type15).m25190a(constraintAnchorMo25306q8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            mo25306q(type16).m25190a(constraintWidget.mo25306q(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            mo25306q(type17).m25190a(constraintWidget.mo25306q(type17), 0);
            mo25306q(type14).m25190a(constraintWidget.mo25306q(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            mo25306q(type18).m25190a(constraintWidget.mo25306q(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            mo25306q(type19).m25190a(constraintWidget.mo25306q(type19), 0);
            mo25306q(type15).m25190a(constraintWidget.mo25306q(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorMo25306q9 = mo25306q(type);
        ConstraintAnchor constraintAnchorMo25306q10 = constraintWidget.mo25306q(type2);
        if (constraintAnchorMo25306q9.m25205p(constraintAnchorMo25306q10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorMo25306q11 = mo25306q(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorMo25306q12 = mo25306q(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorMo25306q11 != null) {
                    constraintAnchorMo25306q11.m25206q();
                }
                if (constraintAnchorMo25306q12 != null) {
                    constraintAnchorMo25306q12.m25206q();
                }
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorMo25306q13 = mo25306q(type20);
                if (constraintAnchorMo25306q13 != null) {
                    constraintAnchorMo25306q13.m25206q();
                }
                ConstraintAnchor constraintAnchorMo25306q14 = mo25306q(type5);
                if (constraintAnchorMo25306q14.m25199j() != constraintAnchorMo25306q10) {
                    constraintAnchorMo25306q14.m25206q();
                }
                ConstraintAnchor constraintAnchorM25196g = mo25306q(type).m25196g();
                ConstraintAnchor constraintAnchorMo25306q15 = mo25306q(type15);
                if (constraintAnchorMo25306q15.m25204o()) {
                    constraintAnchorM25196g.m25206q();
                    constraintAnchorMo25306q15.m25206q();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorMo25306q16 = mo25306q(type5);
                if (constraintAnchorMo25306q16.m25199j() != constraintAnchorMo25306q10) {
                    constraintAnchorMo25306q16.m25206q();
                }
                ConstraintAnchor constraintAnchorM25196g2 = mo25306q(type).m25196g();
                ConstraintAnchor constraintAnchorMo25306q17 = mo25306q(type14);
                if (constraintAnchorMo25306q17.m25204o()) {
                    constraintAnchorM25196g2.m25206q();
                    constraintAnchorMo25306q17.m25206q();
                }
            }
            constraintAnchorMo25306q9.m25190a(constraintAnchorMo25306q10, i3);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m25290k0() {
        return this.f33084r;
    }

    /* JADX INFO: renamed from: k1 */
    public void m25291k1(float f3) {
        this.f33085r0 = f3;
    }

    /* JADX INFO: renamed from: l */
    public void m25292l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i3) {
        if (constraintAnchor.m25197h() == this) {
            m25289k(constraintAnchor.m25200k(), constraintAnchor2.m25197h(), constraintAnchor2.m25200k(), i3);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m25293l0(int i3) {
        return this.f33051a0[i3];
    }

    /* JADX INFO: renamed from: l1 */
    public void m25294l1(int i3) {
        this.f33025K0 = i3;
    }

    /* JADX INFO: renamed from: m */
    public void m25295m(ConstraintWidget constraintWidget, float f3, int i3) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        m25285i0(type, constraintWidget, type, i3, 0);
        this.f33024K = f3;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m25296m0() {
        ConstraintAnchor constraintAnchor = this.f33036Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
        if (constraintAnchor2 != null && constraintAnchor2.f32989f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f33040S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
        return constraintAnchor4 != null && constraintAnchor4.f32989f == constraintAnchor3;
    }

    /* JADX INFO: renamed from: m1 */
    public void m25297m1(int i3, int i4) {
        this.f33067i0 = i3;
        int i5 = i4 - i3;
        this.f33059e0 = i5;
        int i6 = this.f33081p0;
        if (i5 < i6) {
            this.f33059e0 = i6;
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo25182n(ConstraintWidget constraintWidget, HashMap map) {
        this.f33088t = constraintWidget.f33088t;
        this.f33090u = constraintWidget.f33090u;
        this.f33094w = constraintWidget.f33094w;
        this.f33096x = constraintWidget.f33096x;
        int[] iArr = this.f33098y;
        int[] iArr2 = constraintWidget.f33098y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f33100z = constraintWidget.f33100z;
        this.f33004A = constraintWidget.f33004A;
        this.f33008C = constraintWidget.f33008C;
        this.f33010D = constraintWidget.f33010D;
        this.f33012E = constraintWidget.f33012E;
        this.f33014F = constraintWidget.f33014F;
        this.f33016G = constraintWidget.f33016G;
        this.f33018H = constraintWidget.f33018H;
        this.f33020I = constraintWidget.f33020I;
        int[] iArr3 = constraintWidget.f33022J;
        this.f33022J = Arrays.copyOf(iArr3, iArr3.length);
        this.f33024K = constraintWidget.f33024K;
        this.f33026L = constraintWidget.f33026L;
        this.f33028M = constraintWidget.f33028M;
        this.f33036Q.m25206q();
        this.f33038R.m25206q();
        this.f33040S.m25206q();
        this.f33042T.m25206q();
        this.f33044U.m25206q();
        this.f33045V.m25206q();
        this.f33046W.m25206q();
        this.f33047X.m25206q();
        this.f33053b0 = (DimensionBehaviour[]) Arrays.copyOf(this.f33053b0, 2);
        this.f33055c0 = this.f33055c0 == null ? null : (ConstraintWidget) map.get(constraintWidget.f33055c0);
        this.f33057d0 = constraintWidget.f33057d0;
        this.f33059e0 = constraintWidget.f33059e0;
        this.f33061f0 = constraintWidget.f33061f0;
        this.f33063g0 = constraintWidget.f33063g0;
        this.f33065h0 = constraintWidget.f33065h0;
        this.f33067i0 = constraintWidget.f33067i0;
        this.f33069j0 = constraintWidget.f33069j0;
        this.f33071k0 = constraintWidget.f33071k0;
        this.f33073l0 = constraintWidget.f33073l0;
        this.f33075m0 = constraintWidget.f33075m0;
        this.f33077n0 = constraintWidget.f33077n0;
        this.f33079o0 = constraintWidget.f33079o0;
        this.f33081p0 = constraintWidget.f33081p0;
        this.f33083q0 = constraintWidget.f33083q0;
        this.f33085r0 = constraintWidget.f33085r0;
        this.f33087s0 = constraintWidget.f33087s0;
        this.f33089t0 = constraintWidget.f33089t0;
        this.f33091u0 = constraintWidget.f33091u0;
        this.f33093v0 = constraintWidget.f33093v0;
        this.f33095w0 = constraintWidget.f33095w0;
        this.f33097x0 = constraintWidget.f33097x0;
        this.f33099y0 = constraintWidget.f33099y0;
        this.f33101z0 = constraintWidget.f33101z0;
        this.f33005A0 = constraintWidget.f33005A0;
        this.f33007B0 = constraintWidget.f33007B0;
        this.f33009C0 = constraintWidget.f33009C0;
        this.f33011D0 = constraintWidget.f33011D0;
        this.f33013E0 = constraintWidget.f33013E0;
        this.f33015F0 = constraintWidget.f33015F0;
        this.f33017G0 = constraintWidget.f33017G0;
        this.f33019H0 = constraintWidget.f33019H0;
        this.f33023J0 = constraintWidget.f33023J0;
        this.f33025K0 = constraintWidget.f33025K0;
        this.f33027L0 = constraintWidget.f33027L0;
        this.f33029M0 = constraintWidget.f33029M0;
        float[] fArr = this.f33031N0;
        float[] fArr2 = constraintWidget.f33031N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f33033O0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f33033O0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f33035P0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f33035P0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.f33037Q0;
        this.f33037Q0 = constraintWidget2 == null ? null : (ConstraintWidget) map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.f33039R0;
        this.f33039R0 = constraintWidget3 != null ? (ConstraintWidget) map.get(constraintWidget3) : null;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m25298n0() {
        return this.f33028M;
    }

    /* JADX INFO: renamed from: n1 */
    public void m25299n1(DimensionBehaviour dimensionBehaviour) {
        this.f33053b0[1] = dimensionBehaviour;
    }

    /* JADX INFO: renamed from: o */
    public void m25300o(LinearSystem linearSystem) {
        linearSystem.m24431q(this.f33036Q);
        linearSystem.m24431q(this.f33038R);
        linearSystem.m24431q(this.f33040S);
        linearSystem.m24431q(this.f33042T);
        if (this.f33077n0 > 0) {
            linearSystem.m24431q(this.f33044U);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m25301o0() {
        ConstraintAnchor constraintAnchor = this.f33038R;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
        if (constraintAnchor2 != null && constraintAnchor2.f32989f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f33042T;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f32989f;
        return constraintAnchor4 != null && constraintAnchor4.f32989f == constraintAnchor3;
    }

    /* JADX INFO: renamed from: o1 */
    public void m25302o1(int i3, int i4, int i5, float f3) {
        this.f33096x = i3;
        this.f33008C = i4;
        if (i5 == Integer.MAX_VALUE) {
            i5 = 0;
        }
        this.f33010D = i5;
        this.f33012E = f3;
        if (f3 <= 0.0f || f3 >= 1.0f || i3 != 0) {
            return;
        }
        this.f33096x = 2;
    }

    /* JADX INFO: renamed from: p */
    public void m25303p() {
        if (this.f33058e == null) {
            this.f33058e = new HorizontalWidgetRun(this);
        }
        if (this.f33060f == null) {
            this.f33060f = new VerticalWidgetRun(this);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m25304p0() {
        return this.f33030N;
    }

    /* JADX INFO: renamed from: p1 */
    public void m25305p1(float f3) {
        this.f33031N0[1] = f3;
    }

    /* JADX INFO: renamed from: q */
    public ConstraintAnchor mo25306q(ConstraintAnchor.Type type) {
        switch (C19081.f33102a[type.ordinal()]) {
            case 1:
                return this.f33036Q;
            case 2:
                return this.f33038R;
            case 3:
                return this.f33040S;
            case 4:
                return this.f33042T;
            case 5:
                return this.f33044U;
            case 6:
                return this.f33047X;
            case 7:
                return this.f33045V;
            case 8:
                return this.f33046W;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m25307q0() {
        return this.f33066i && this.f33091u0 != 8;
    }

    /* JADX INFO: renamed from: q1 */
    public void m25308q1(int i3) {
        this.f33091u0 = i3;
    }

    /* JADX INFO: renamed from: r */
    public int m25309r() {
        return this.f33077n0;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean mo25183r0() {
        return this.f33080p || (this.f33036Q.m25203n() && this.f33040S.m25203n());
    }

    /* JADX INFO: renamed from: r1 */
    public void m25310r1(int i3) {
        this.f33057d0 = i3;
        int i4 = this.f33079o0;
        if (i3 < i4) {
            this.f33057d0 = i4;
        }
    }

    /* JADX INFO: renamed from: s */
    public float m25311s(int i3) {
        if (i3 == 0) {
            return this.f33083q0;
        }
        if (i3 == 1) {
            return this.f33085r0;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean mo25184s0() {
        return this.f33082q || (this.f33038R.m25203n() && this.f33042T.m25203n());
    }

    /* JADX INFO: renamed from: s1 */
    public void m25312s1(int i3) {
        if (i3 < 0 || i3 > 3) {
            return;
        }
        this.f33092v = i3;
    }

    /* JADX INFO: renamed from: t */
    public int m25313t() {
        return m25271c0() + this.f33059e0;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m25314t0() {
        return this.f33086s;
    }

    /* JADX INFO: renamed from: t1 */
    public void m25315t1(int i3) {
        this.f33065h0 = i3;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f33097x0 != null) {
            str = "type: " + this.f33097x0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f33095w0 != null) {
            str2 = "id: " + this.f33095w0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f33065h0);
        sb.append(", ");
        sb.append(this.f33067i0);
        sb.append(") - (");
        sb.append(this.f33057d0);
        sb.append(" x ");
        sb.append(this.f33059e0);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public Object m25316u() {
        return this.f33087s0;
    }

    /* JADX INFO: renamed from: u0 */
    public void m25317u0() {
        this.f33084r = true;
    }

    /* JADX INFO: renamed from: u1 */
    public void m25318u1(int i3) {
        this.f33067i0 = i3;
    }

    /* JADX INFO: renamed from: v */
    public String m25319v() {
        return this.f33095w0;
    }

    /* JADX INFO: renamed from: v0 */
    public void m25320v0() {
        this.f33086s = true;
    }

    /* JADX INFO: renamed from: v1 */
    public void m25321v1(boolean z2, boolean z3, boolean z4, boolean z5) {
        if (this.f33018H == -1) {
            if (z4 && !z5) {
                this.f33018H = 0;
            } else if (!z4 && z5) {
                this.f33018H = 1;
                if (this.f33063g0 == -1) {
                    this.f33020I = 1.0f / this.f33020I;
                }
            }
        }
        if (this.f33018H == 0 && (!this.f33038R.m25204o() || !this.f33042T.m25204o())) {
            this.f33018H = 1;
        } else if (this.f33018H == 1 && (!this.f33036Q.m25204o() || !this.f33040S.m25204o())) {
            this.f33018H = 0;
        }
        if (this.f33018H == -1 && (!this.f33038R.m25204o() || !this.f33042T.m25204o() || !this.f33036Q.m25204o() || !this.f33040S.m25204o())) {
            if (this.f33038R.m25204o() && this.f33042T.m25204o()) {
                this.f33018H = 0;
            } else if (this.f33036Q.m25204o() && this.f33040S.m25204o()) {
                this.f33020I = 1.0f / this.f33020I;
                this.f33018H = 1;
            }
        }
        if (this.f33018H == -1) {
            int i3 = this.f33100z;
            if (i3 > 0 && this.f33008C == 0) {
                this.f33018H = 0;
            } else {
                if (i3 != 0 || this.f33008C <= 0) {
                    return;
                }
                this.f33020I = 1.0f / this.f33020I;
                this.f33018H = 1;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public DimensionBehaviour m25322w(int i3) {
        if (i3 == 0) {
            return m25225C();
        }
        if (i3 == 1) {
            return m25261X();
        }
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m25323w0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f33053b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    /* JADX INFO: renamed from: w1 */
    public void mo25324w1(boolean z2, boolean z3) {
        int i3;
        int i4;
        boolean zM25536k = z2 & this.f33058e.m25536k();
        boolean zM25536k2 = z3 & this.f33060f.m25536k();
        HorizontalWidgetRun horizontalWidgetRun = this.f33058e;
        int i5 = horizontalWidgetRun.f33294h.f33241g;
        VerticalWidgetRun verticalWidgetRun = this.f33060f;
        int i6 = verticalWidgetRun.f33294h.f33241g;
        int i7 = horizontalWidgetRun.f33295i.f33241g;
        int i8 = verticalWidgetRun.f33295i.f33241g;
        int i9 = i8 - i6;
        if (i7 - i5 < 0 || i9 < 0 || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE) {
            i7 = 0;
            i5 = 0;
            i8 = 0;
            i6 = 0;
        }
        int i10 = i7 - i5;
        int i11 = i8 - i6;
        if (zM25536k) {
            this.f33065h0 = i5;
        }
        if (zM25536k2) {
            this.f33067i0 = i6;
        }
        if (this.f33091u0 == 8) {
            this.f33057d0 = 0;
            this.f33059e0 = 0;
            return;
        }
        if (zM25536k) {
            if (this.f33053b0[0] == DimensionBehaviour.FIXED && i10 < (i4 = this.f33057d0)) {
                i10 = i4;
            }
            this.f33057d0 = i10;
            int i12 = this.f33079o0;
            if (i10 < i12) {
                this.f33057d0 = i12;
            }
        }
        if (zM25536k2) {
            if (this.f33053b0[1] == DimensionBehaviour.FIXED && i11 < (i3 = this.f33059e0)) {
                i11 = i3;
            }
            this.f33059e0 = i11;
            int i13 = this.f33081p0;
            if (i11 < i13) {
                this.f33059e0 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public float m25325x() {
        return this.f33061f0;
    }

    /* JADX INFO: renamed from: x0 */
    public void mo25326x0() {
        this.f33036Q.m25206q();
        this.f33038R.m25206q();
        this.f33040S.m25206q();
        this.f33042T.m25206q();
        this.f33044U.m25206q();
        this.f33045V.m25206q();
        this.f33046W.m25206q();
        this.f33047X.m25206q();
        this.f33055c0 = null;
        this.f33024K = Float.NaN;
        this.f33057d0 = 0;
        this.f33059e0 = 0;
        this.f33061f0 = 0.0f;
        this.f33063g0 = -1;
        this.f33065h0 = 0;
        this.f33067i0 = 0;
        this.f33073l0 = 0;
        this.f33075m0 = 0;
        this.f33077n0 = 0;
        this.f33079o0 = 0;
        this.f33081p0 = 0;
        float f3 = f33003U0;
        this.f33083q0 = f3;
        this.f33085r0 = f3;
        DimensionBehaviour[] dimensionBehaviourArr = this.f33053b0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f33087s0 = null;
        this.f33089t0 = 0;
        this.f33091u0 = 0;
        this.f33097x0 = null;
        this.f33017G0 = false;
        this.f33019H0 = false;
        this.f33023J0 = 0;
        this.f33025K0 = 0;
        this.f33027L0 = false;
        this.f33029M0 = false;
        float[] fArr = this.f33031N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f33088t = -1;
        this.f33090u = -1;
        int[] iArr = this.f33022J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f33094w = 0;
        this.f33096x = 0;
        this.f33006B = 1.0f;
        this.f33012E = 1.0f;
        this.f33004A = Integer.MAX_VALUE;
        this.f33010D = Integer.MAX_VALUE;
        this.f33100z = 0;
        this.f33008C = 0;
        this.f33064h = false;
        this.f33018H = -1;
        this.f33020I = 1.0f;
        this.f33021I0 = false;
        boolean[] zArr = this.f33062g;
        zArr[0] = true;
        zArr[1] = true;
        this.f33030N = false;
        boolean[] zArr2 = this.f33051a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f33066i = true;
        int[] iArr2 = this.f33098y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f33072l = -1;
        this.f33074m = -1;
    }

    /* JADX INFO: renamed from: x1 */
    public void mo25327x1(LinearSystem linearSystem, boolean z2) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int iM24414A = linearSystem.m24414A(this.f33036Q);
        int iM24414A2 = linearSystem.m24414A(this.f33038R);
        int iM24414A3 = linearSystem.m24414A(this.f33040S);
        int iM24414A4 = linearSystem.m24414A(this.f33042T);
        if (z2 && (horizontalWidgetRun = this.f33058e) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.f33294h;
            if (dependencyNode.f33244j) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.f33295i;
                if (dependencyNode2.f33244j) {
                    iM24414A = dependencyNode.f33241g;
                    iM24414A3 = dependencyNode2.f33241g;
                }
            }
        }
        if (z2 && (verticalWidgetRun = this.f33060f) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.f33294h;
            if (dependencyNode3.f33244j) {
                DependencyNode dependencyNode4 = verticalWidgetRun.f33295i;
                if (dependencyNode4.f33244j) {
                    iM24414A2 = dependencyNode3.f33241g;
                    iM24414A4 = dependencyNode4.f33241g;
                }
            }
        }
        int i3 = iM24414A4 - iM24414A2;
        if (iM24414A3 - iM24414A < 0 || i3 < 0 || iM24414A == Integer.MIN_VALUE || iM24414A == Integer.MAX_VALUE || iM24414A2 == Integer.MIN_VALUE || iM24414A2 == Integer.MAX_VALUE || iM24414A3 == Integer.MIN_VALUE || iM24414A3 == Integer.MAX_VALUE || iM24414A4 == Integer.MIN_VALUE || iM24414A4 == Integer.MAX_VALUE) {
            iM24414A = 0;
            iM24414A4 = 0;
            iM24414A2 = 0;
            iM24414A3 = 0;
        }
        m25250Q0(iM24414A, iM24414A2, iM24414A3, iM24414A4);
    }

    /* JADX INFO: renamed from: y */
    public int m25328y() {
        return this.f33063g0;
    }

    /* JADX INFO: renamed from: y0 */
    public void m25329y0() {
        m25331z0();
        m25291k1(f33003U0);
        m25254T0(f33003U0);
    }

    /* JADX INFO: renamed from: z */
    public int m25330z() {
        if (this.f33091u0 == 8) {
            return 0;
        }
        return this.f33059e0;
    }

    /* JADX INFO: renamed from: z0 */
    public void m25331z0() {
        ConstraintWidget constraintWidgetM25243N = m25243N();
        if (constraintWidgetM25243N != null && (constraintWidgetM25243N instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) m25243N()).m25353U1()) {
            return;
        }
        int size = this.f33049Z.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintAnchor) this.f33049Z.get(i3)).m25206q();
        }
    }
}
