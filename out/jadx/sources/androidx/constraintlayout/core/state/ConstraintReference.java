package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintReference implements Reference {

    /* JADX INFO: renamed from: a */
    private Object f32641a;

    /* JADX INFO: renamed from: b */
    final State f32643b;

    /* JADX INFO: renamed from: c0 */
    private float f32646c0;

    /* JADX INFO: renamed from: d0 */
    private float f32648d0;

    /* JADX INFO: renamed from: f0 */
    Dimension f32652f0;

    /* JADX INFO: renamed from: g0 */
    Dimension f32654g0;

    /* JADX INFO: renamed from: h0 */
    private Object f32656h0;

    /* JADX INFO: renamed from: i0 */
    private ConstraintWidget f32658i0;

    /* JADX INFO: renamed from: j0 */
    private HashMap f32660j0;

    /* JADX INFO: renamed from: k0 */
    private HashMap f32662k0;

    /* JADX INFO: renamed from: l0 */
    TypedBundle f32664l0;

    /* JADX INFO: renamed from: c */
    String f32645c = null;

    /* JADX INFO: renamed from: d */
    Facade f32647d = null;

    /* JADX INFO: renamed from: e */
    int f32649e = 0;

    /* JADX INFO: renamed from: f */
    int f32651f = 0;

    /* JADX INFO: renamed from: g */
    float f32653g = -1.0f;

    /* JADX INFO: renamed from: h */
    float f32655h = -1.0f;

    /* JADX INFO: renamed from: i */
    protected float f32657i = 0.5f;

    /* JADX INFO: renamed from: j */
    protected float f32659j = 0.5f;

    /* JADX INFO: renamed from: k */
    protected int f32661k = 0;

    /* JADX INFO: renamed from: l */
    protected int f32663l = 0;

    /* JADX INFO: renamed from: m */
    protected int f32665m = 0;

    /* JADX INFO: renamed from: n */
    protected int f32666n = 0;

    /* JADX INFO: renamed from: o */
    protected int f32667o = 0;

    /* JADX INFO: renamed from: p */
    protected int f32668p = 0;

    /* JADX INFO: renamed from: q */
    protected int f32669q = 0;

    /* JADX INFO: renamed from: r */
    protected int f32670r = 0;

    /* JADX INFO: renamed from: s */
    protected int f32671s = 0;

    /* JADX INFO: renamed from: t */
    protected int f32672t = 0;

    /* JADX INFO: renamed from: u */
    protected int f32673u = 0;

    /* JADX INFO: renamed from: v */
    protected int f32674v = 0;

    /* JADX INFO: renamed from: w */
    int f32675w = 0;

    /* JADX INFO: renamed from: x */
    int f32676x = 0;

    /* JADX INFO: renamed from: y */
    float f32677y = Float.NaN;

    /* JADX INFO: renamed from: z */
    float f32678z = Float.NaN;

    /* JADX INFO: renamed from: A */
    float f32615A = Float.NaN;

    /* JADX INFO: renamed from: B */
    float f32616B = Float.NaN;

    /* JADX INFO: renamed from: C */
    float f32617C = Float.NaN;

    /* JADX INFO: renamed from: D */
    float f32618D = Float.NaN;

    /* JADX INFO: renamed from: E */
    float f32619E = Float.NaN;

    /* JADX INFO: renamed from: F */
    float f32620F = Float.NaN;

    /* JADX INFO: renamed from: G */
    float f32621G = Float.NaN;

    /* JADX INFO: renamed from: H */
    float f32622H = Float.NaN;

    /* JADX INFO: renamed from: I */
    float f32623I = Float.NaN;

    /* JADX INFO: renamed from: J */
    int f32624J = 0;

    /* JADX INFO: renamed from: K */
    protected Object f32625K = null;

    /* JADX INFO: renamed from: L */
    protected Object f32626L = null;

    /* JADX INFO: renamed from: M */
    protected Object f32627M = null;

    /* JADX INFO: renamed from: N */
    protected Object f32628N = null;

    /* JADX INFO: renamed from: O */
    protected Object f32629O = null;

    /* JADX INFO: renamed from: P */
    protected Object f32630P = null;

    /* JADX INFO: renamed from: Q */
    protected Object f32631Q = null;

    /* JADX INFO: renamed from: R */
    protected Object f32632R = null;

    /* JADX INFO: renamed from: S */
    protected Object f32633S = null;

    /* JADX INFO: renamed from: T */
    protected Object f32634T = null;

    /* JADX INFO: renamed from: U */
    Object f32635U = null;

    /* JADX INFO: renamed from: V */
    protected Object f32636V = null;

    /* JADX INFO: renamed from: W */
    protected Object f32637W = null;

    /* JADX INFO: renamed from: X */
    Object f32638X = null;

    /* JADX INFO: renamed from: Y */
    Object f32639Y = null;

    /* JADX INFO: renamed from: Z */
    Object f32640Z = null;

    /* JADX INFO: renamed from: a0 */
    Object f32642a0 = null;

    /* JADX INFO: renamed from: b0 */
    Object f32644b0 = null;

    /* JADX INFO: renamed from: e0 */
    State.Constraint f32650e0 = null;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.ConstraintReference$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C19041 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32679a;

        static {
            int[] iArr = new int[State.Constraint.values().length];
            f32679a = iArr;
            try {
                iArr[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32679a[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32679a[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32679a[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32679a[State.Constraint.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32679a[State.Constraint.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32679a[State.Constraint.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f32679a[State.Constraint.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32679a[State.Constraint.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f32679a[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f32679a[State.Constraint.TOP_TO_BASELINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f32679a[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f32679a[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f32679a[State.Constraint.BOTTOM_TO_BASELINE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f32679a[State.Constraint.BASELINE_TO_BOTTOM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f32679a[State.Constraint.BASELINE_TO_TOP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f32679a[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f32679a[State.Constraint.CIRCULAR_CONSTRAINT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f32679a[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f32679a[State.Constraint.CENTER_VERTICALLY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface ConstraintReferenceFactory {
    }

    /* JADX INFO: loaded from: classes.dex */
    static class IncorrectConstraintException extends Exception {

        /* JADX INFO: renamed from: b */
        private final ArrayList f32680b;

        @Override // java.lang.Throwable
        public String getMessage() {
            return toString();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.f32680b.toString();
        }
    }

    public ConstraintReference(State state) {
        Object obj = Dimension.f32706j;
        this.f32652f0 = Dimension.m24921c(obj);
        this.f32654g0 = Dimension.m24921c(obj);
        this.f32660j0 = new HashMap();
        this.f32662k0 = new HashMap();
        this.f32664l0 = null;
        this.f32643b = state;
    }

    /* JADX INFO: renamed from: B */
    private Object m24808B(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof ConstraintReference) ? this.f32643b.m24970t(obj) : obj;
    }

    /* JADX INFO: renamed from: D */
    private ConstraintWidget m24809D(Object obj) {
        if (obj instanceof Reference) {
            return ((Reference) obj).mo24836a();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private void m24810h(ConstraintWidget constraintWidget, Object obj, State.Constraint constraint) {
        ConstraintWidget constraintWidgetM24809D = m24809D(obj);
        if (constraintWidgetM24809D == null) {
        }
        int[] iArr = C19041.f32679a;
        int i3 = iArr[constraint.ordinal()];
        switch (iArr[constraint.ordinal()]) {
            case 1:
                ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                constraintWidget.mo25306q(type).m25191b(constraintWidgetM24809D.mo25306q(type), this.f32661k, this.f32669q, false);
                break;
            case 2:
                constraintWidget.mo25306q(ConstraintAnchor.Type.LEFT).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.RIGHT), this.f32661k, this.f32669q, false);
                break;
            case 3:
                constraintWidget.mo25306q(ConstraintAnchor.Type.RIGHT).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.LEFT), this.f32663l, this.f32670r, false);
                break;
            case 4:
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.mo25306q(type2).m25191b(constraintWidgetM24809D.mo25306q(type2), this.f32663l, this.f32670r, false);
                break;
            case 5:
                ConstraintAnchor.Type type3 = ConstraintAnchor.Type.LEFT;
                constraintWidget.mo25306q(type3).m25191b(constraintWidgetM24809D.mo25306q(type3), this.f32665m, this.f32671s, false);
                break;
            case 6:
                constraintWidget.mo25306q(ConstraintAnchor.Type.LEFT).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.RIGHT), this.f32665m, this.f32671s, false);
                break;
            case 7:
                constraintWidget.mo25306q(ConstraintAnchor.Type.RIGHT).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.LEFT), this.f32666n, this.f32672t, false);
                break;
            case 8:
                ConstraintAnchor.Type type4 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.mo25306q(type4).m25191b(constraintWidgetM24809D.mo25306q(type4), this.f32666n, this.f32672t, false);
                break;
            case 9:
                ConstraintAnchor.Type type5 = ConstraintAnchor.Type.TOP;
                constraintWidget.mo25306q(type5).m25191b(constraintWidgetM24809D.mo25306q(type5), this.f32667o, this.f32673u, false);
                break;
            case 10:
                constraintWidget.mo25306q(ConstraintAnchor.Type.TOP).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.BOTTOM), this.f32667o, this.f32673u, false);
                break;
            case 11:
                constraintWidget.m25285i0(ConstraintAnchor.Type.TOP, constraintWidgetM24809D, ConstraintAnchor.Type.BASELINE, this.f32667o, this.f32673u);
                break;
            case 12:
                constraintWidget.mo25306q(ConstraintAnchor.Type.BOTTOM).m25191b(constraintWidgetM24809D.mo25306q(ConstraintAnchor.Type.TOP), this.f32668p, this.f32674v, false);
                break;
            case 13:
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.BOTTOM;
                constraintWidget.mo25306q(type6).m25191b(constraintWidgetM24809D.mo25306q(type6), this.f32668p, this.f32674v, false);
                break;
            case 14:
                constraintWidget.m25285i0(ConstraintAnchor.Type.BOTTOM, constraintWidgetM24809D, ConstraintAnchor.Type.BASELINE, this.f32668p, this.f32674v);
                break;
            case 15:
                constraintWidget.m25285i0(ConstraintAnchor.Type.BASELINE, constraintWidgetM24809D, ConstraintAnchor.Type.BOTTOM, this.f32675w, this.f32676x);
                break;
            case 16:
                constraintWidget.m25285i0(ConstraintAnchor.Type.BASELINE, constraintWidgetM24809D, ConstraintAnchor.Type.TOP, this.f32675w, this.f32676x);
                break;
            case 17:
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.BASELINE;
                constraintWidget.m25285i0(type7, constraintWidgetM24809D, type7, this.f32675w, this.f32676x);
                break;
            case 18:
                constraintWidget.m25295m(constraintWidgetM24809D, this.f32646c0, (int) this.f32648d0);
                break;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m24811x() {
        this.f32625K = m24808B(this.f32625K);
        this.f32626L = m24808B(this.f32626L);
        this.f32627M = m24808B(this.f32627M);
        this.f32628N = m24808B(this.f32628N);
        this.f32629O = m24808B(this.f32629O);
        this.f32630P = m24808B(this.f32630P);
        this.f32631Q = m24808B(this.f32631Q);
        this.f32632R = m24808B(this.f32632R);
        this.f32633S = m24808B(this.f32633S);
        this.f32634T = m24808B(this.f32634T);
        this.f32636V = m24808B(this.f32636V);
        this.f32637W = m24808B(this.f32637W);
        this.f32639Y = m24808B(this.f32639Y);
        this.f32640Z = m24808B(this.f32640Z);
        this.f32642a0 = m24808B(this.f32642a0);
    }

    /* JADX INFO: renamed from: A */
    public ConstraintReference m24812A(Object obj) {
        this.f32650e0 = State.Constraint.END_TO_START;
        this.f32631Q = obj;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public Dimension m24813C() {
        return this.f32654g0;
    }

    /* JADX INFO: renamed from: E */
    public Dimension m24814E() {
        return this.f32652f0;
    }

    /* JADX INFO: renamed from: F */
    public ConstraintReference m24815F(float f3) {
        this.f32657i = f3;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public ConstraintReference m24816G() {
        if (this.f32625K != null) {
            this.f32650e0 = State.Constraint.LEFT_TO_LEFT;
        } else {
            this.f32650e0 = State.Constraint.LEFT_TO_RIGHT;
        }
        return this;
    }

    /* JADX INFO: renamed from: H */
    public ConstraintReference m24817H(Object obj) {
        this.f32650e0 = State.Constraint.LEFT_TO_LEFT;
        this.f32625K = obj;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public ConstraintReference m24818I(Object obj) {
        this.f32650e0 = State.Constraint.LEFT_TO_RIGHT;
        this.f32626L = obj;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: J */
    public ConstraintReference mo24819J(int i3) {
        State.Constraint constraint = this.f32650e0;
        if (constraint != null) {
            switch (C19041.f32679a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.f32661k = i3;
                    break;
                case 3:
                case 4:
                    this.f32663l = i3;
                    break;
                case 5:
                case 6:
                    this.f32665m = i3;
                    break;
                case 7:
                case 8:
                    this.f32666n = i3;
                    break;
                case 9:
                case 10:
                case 11:
                    this.f32667o = i3;
                    break;
                case 12:
                case 13:
                case 14:
                    this.f32668p = i3;
                    break;
                case 15:
                case 16:
                case 17:
                    this.f32675w = i3;
                    break;
                case 18:
                    this.f32648d0 = i3;
                    break;
            }
        } else {
            this.f32661k = i3;
            this.f32663l = i3;
            this.f32665m = i3;
            this.f32666n = i3;
            this.f32667o = i3;
            this.f32668p = i3;
        }
        return this;
    }

    /* JADX INFO: renamed from: K */
    public ConstraintReference mo24820K(Object obj) {
        return mo24819J(this.f32643b.mo24260e(obj));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: L */
    public ConstraintReference m24821L(int i3) {
        State.Constraint constraint = this.f32650e0;
        if (constraint != null) {
            switch (C19041.f32679a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.f32669q = i3;
                    break;
                case 3:
                case 4:
                    this.f32670r = i3;
                    break;
                case 5:
                case 6:
                    this.f32671s = i3;
                    break;
                case 7:
                case 8:
                    this.f32672t = i3;
                    break;
                case 9:
                case 10:
                case 11:
                    this.f32673u = i3;
                    break;
                case 12:
                case 13:
                case 14:
                    this.f32674v = i3;
                    break;
                case 15:
                case 16:
                case 17:
                    this.f32676x = i3;
                    break;
            }
        } else {
            this.f32669q = i3;
            this.f32670r = i3;
            this.f32671s = i3;
            this.f32672t = i3;
            this.f32673u = i3;
            this.f32674v = i3;
        }
        return this;
    }

    /* JADX INFO: renamed from: M */
    public ConstraintReference m24822M(Object obj) {
        return m24821L(this.f32643b.mo24260e(obj));
    }

    /* JADX INFO: renamed from: N */
    public ConstraintReference m24823N(float f3) {
        this.f32677y = f3;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public ConstraintReference m24824O(float f3) {
        this.f32678z = f3;
        return this;
    }

    /* JADX INFO: renamed from: P */
    public ConstraintReference m24825P() {
        if (this.f32627M != null) {
            this.f32650e0 = State.Constraint.RIGHT_TO_LEFT;
        } else {
            this.f32650e0 = State.Constraint.RIGHT_TO_RIGHT;
        }
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public ConstraintReference m24826Q(Object obj) {
        this.f32650e0 = State.Constraint.RIGHT_TO_LEFT;
        this.f32627M = obj;
        return this;
    }

    /* JADX INFO: renamed from: R */
    public ConstraintReference m24827R(Object obj) {
        this.f32650e0 = State.Constraint.RIGHT_TO_RIGHT;
        this.f32628N = obj;
        return this;
    }

    /* JADX INFO: renamed from: S */
    public ConstraintReference m24828S(float f3) {
        this.f32615A = f3;
        return this;
    }

    /* JADX INFO: renamed from: T */
    public ConstraintReference m24829T(float f3) {
        this.f32616B = f3;
        return this;
    }

    /* JADX INFO: renamed from: U */
    public ConstraintReference m24830U(float f3) {
        this.f32617C = f3;
        return this;
    }

    /* JADX INFO: renamed from: V */
    public ConstraintReference m24831V(float f3) {
        this.f32622H = f3;
        return this;
    }

    /* JADX INFO: renamed from: W */
    public ConstraintReference m24832W(float f3) {
        this.f32623I = f3;
        return this;
    }

    /* JADX INFO: renamed from: X */
    public void m24833X(Facade facade) {
        this.f32647d = facade;
        if (facade != null) {
            mo24838b(facade.mo24836a());
        }
    }

    /* JADX INFO: renamed from: Y */
    public ConstraintReference m24834Y(Dimension dimension) {
        this.f32654g0 = dimension;
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public void m24835Z(int i3) {
        this.f32649e = i3;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: a */
    public ConstraintWidget mo24836a() {
        if (this.f32658i0 == null) {
            ConstraintWidget constraintWidgetM24875w = m24875w();
            this.f32658i0 = constraintWidgetM24875w;
            constraintWidgetM24875w.m25234I0(this.f32656h0);
        }
        return this.f32658i0;
    }

    /* JADX INFO: renamed from: a0 */
    public void m24837a0(float f3) {
        this.f32653g = f3;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void apply() {
        if (this.f32658i0 == null) {
            return;
        }
        Facade facade = this.f32647d;
        if (facade != null) {
            facade.apply();
        }
        this.f32652f0.m24927a(this.f32643b, this.f32658i0, 0);
        this.f32654g0.m24927a(this.f32643b, this.f32658i0, 1);
        m24811x();
        m24851i();
        int i3 = this.f32649e;
        if (i3 != 0) {
            this.f32658i0.m25256U0(i3);
        }
        int i4 = this.f32651f;
        if (i4 != 0) {
            this.f32658i0.m25294l1(i4);
        }
        float f3 = this.f32653g;
        if (f3 != -1.0f) {
            this.f32658i0.m25264Y0(f3);
        }
        float f4 = this.f32655h;
        if (f4 != -1.0f) {
            this.f32658i0.m25305p1(f4);
        }
        this.f32658i0.m25254T0(this.f32657i);
        this.f32658i0.m25291k1(this.f32659j);
        ConstraintWidget constraintWidget = this.f32658i0;
        WidgetFrame widgetFrame = constraintWidget.f33076n;
        widgetFrame.f32859f = this.f32677y;
        widgetFrame.f32860g = this.f32678z;
        widgetFrame.f32861h = this.f32615A;
        widgetFrame.f32862i = this.f32616B;
        widgetFrame.f32863j = this.f32617C;
        widgetFrame.f32864k = this.f32618D;
        widgetFrame.f32865l = this.f32619E;
        widgetFrame.f32866m = this.f32620F;
        widgetFrame.f32867n = this.f32622H;
        widgetFrame.f32868o = this.f32623I;
        widgetFrame.f32869p = this.f32621G;
        int i5 = this.f32624J;
        widgetFrame.f32871r = i5;
        constraintWidget.m25308q1(i5);
        this.f32658i0.f33076n.m25079u(this.f32664l0);
        HashMap map = this.f32660j0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.f32658i0.f33076n.m25077s(str, 902, ((Integer) this.f32660j0.get(str)).intValue());
            }
        }
        HashMap map2 = this.f32662k0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.f32658i0.f33076n.m25076r(str2, 901, ((Float) this.f32662k0.get(str2)).floatValue());
            }
        }
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: b */
    public void mo24838b(ConstraintWidget constraintWidget) {
        if (constraintWidget == null) {
            return;
        }
        this.f32658i0 = constraintWidget;
        constraintWidget.m25234I0(this.f32656h0);
    }

    /* JADX INFO: renamed from: b0 */
    public void m24839b0(String str) {
        this.f32645c = str;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: c */
    public void mo24840c(Object obj) {
        this.f32641a = obj;
    }

    /* JADX INFO: renamed from: c0 */
    public void m24841c0(int i3) {
        this.f32651f = i3;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: d */
    public Facade mo24842d() {
        return this.f32647d;
    }

    /* JADX INFO: renamed from: d0 */
    public void m24843d0(float f3) {
        this.f32655h = f3;
    }

    /* JADX INFO: renamed from: e */
    public void m24844e(String str, int i3) {
        this.f32660j0.put(str, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: e0 */
    public void m24845e0(Object obj) {
        this.f32656h0 = obj;
        ConstraintWidget constraintWidget = this.f32658i0;
        if (constraintWidget != null) {
            constraintWidget.m25234I0(obj);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m24846f(String str, float f3) {
        if (this.f32662k0 == null) {
            this.f32662k0 = new HashMap();
        }
        this.f32662k0.put(str, Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: f0 */
    public ConstraintReference m24847f0(Dimension dimension) {
        this.f32652f0 = dimension;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public ConstraintReference m24848g(float f3) {
        this.f32621G = f3;
        return this;
    }

    /* JADX INFO: renamed from: g0 */
    public ConstraintReference m24849g0() {
        if (this.f32629O != null) {
            this.f32650e0 = State.Constraint.START_TO_START;
        } else {
            this.f32650e0 = State.Constraint.START_TO_END;
        }
        return this;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Object getKey() {
        return this.f32641a;
    }

    /* JADX INFO: renamed from: h0 */
    public ConstraintReference m24850h0(Object obj) {
        this.f32650e0 = State.Constraint.START_TO_END;
        this.f32630P = obj;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public void m24851i() {
        m24810h(this.f32658i0, this.f32625K, State.Constraint.LEFT_TO_LEFT);
        m24810h(this.f32658i0, this.f32626L, State.Constraint.LEFT_TO_RIGHT);
        m24810h(this.f32658i0, this.f32627M, State.Constraint.RIGHT_TO_LEFT);
        m24810h(this.f32658i0, this.f32628N, State.Constraint.RIGHT_TO_RIGHT);
        m24810h(this.f32658i0, this.f32629O, State.Constraint.START_TO_START);
        m24810h(this.f32658i0, this.f32630P, State.Constraint.START_TO_END);
        m24810h(this.f32658i0, this.f32631Q, State.Constraint.END_TO_START);
        m24810h(this.f32658i0, this.f32632R, State.Constraint.END_TO_END);
        m24810h(this.f32658i0, this.f32633S, State.Constraint.TOP_TO_TOP);
        m24810h(this.f32658i0, this.f32634T, State.Constraint.TOP_TO_BOTTOM);
        m24810h(this.f32658i0, this.f32635U, State.Constraint.TOP_TO_BASELINE);
        m24810h(this.f32658i0, this.f32636V, State.Constraint.BOTTOM_TO_TOP);
        m24810h(this.f32658i0, this.f32637W, State.Constraint.BOTTOM_TO_BOTTOM);
        m24810h(this.f32658i0, this.f32638X, State.Constraint.BOTTOM_TO_BASELINE);
        m24810h(this.f32658i0, this.f32639Y, State.Constraint.BASELINE_TO_BASELINE);
        m24810h(this.f32658i0, this.f32640Z, State.Constraint.BASELINE_TO_TOP);
        m24810h(this.f32658i0, this.f32642a0, State.Constraint.BASELINE_TO_BOTTOM);
        m24810h(this.f32658i0, this.f32644b0, State.Constraint.CIRCULAR_CONSTRAINT);
    }

    /* JADX INFO: renamed from: i0 */
    public ConstraintReference m24852i0(Object obj) {
        this.f32650e0 = State.Constraint.START_TO_START;
        this.f32629O = obj;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public ConstraintReference m24853j() {
        this.f32650e0 = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    /* JADX INFO: renamed from: j0 */
    public ConstraintReference m24854j0() {
        if (this.f32633S != null) {
            this.f32650e0 = State.Constraint.TOP_TO_TOP;
        } else {
            this.f32650e0 = State.Constraint.TOP_TO_BOTTOM;
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public ConstraintReference m24855k(Object obj) {
        this.f32650e0 = State.Constraint.BASELINE_TO_BASELINE;
        this.f32639Y = obj;
        return this;
    }

    /* JADX INFO: renamed from: k0 */
    ConstraintReference m24856k0(Object obj) {
        this.f32650e0 = State.Constraint.TOP_TO_BASELINE;
        this.f32635U = obj;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public ConstraintReference m24857l(Object obj) {
        this.f32650e0 = State.Constraint.BASELINE_TO_BOTTOM;
        this.f32642a0 = obj;
        return this;
    }

    /* JADX INFO: renamed from: l0 */
    public ConstraintReference m24858l0(Object obj) {
        this.f32650e0 = State.Constraint.TOP_TO_BOTTOM;
        this.f32634T = obj;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public ConstraintReference m24859m(Object obj) {
        this.f32650e0 = State.Constraint.BASELINE_TO_TOP;
        this.f32640Z = obj;
        return this;
    }

    /* JADX INFO: renamed from: m0 */
    public ConstraintReference m24860m0(Object obj) {
        this.f32650e0 = State.Constraint.TOP_TO_TOP;
        this.f32633S = obj;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public ConstraintReference m24861n() {
        if (this.f32636V != null) {
            this.f32650e0 = State.Constraint.BOTTOM_TO_TOP;
        } else {
            this.f32650e0 = State.Constraint.BOTTOM_TO_BOTTOM;
        }
        return this;
    }

    /* JADX INFO: renamed from: n0 */
    public ConstraintReference m24862n0(float f3) {
        this.f32618D = f3;
        return this;
    }

    /* JADX INFO: renamed from: o */
    ConstraintReference m24863o(Object obj) {
        this.f32650e0 = State.Constraint.BOTTOM_TO_BASELINE;
        this.f32638X = obj;
        return this;
    }

    /* JADX INFO: renamed from: o0 */
    public ConstraintReference m24864o0(float f3) {
        this.f32619E = f3;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public ConstraintReference m24865p(Object obj) {
        this.f32650e0 = State.Constraint.BOTTOM_TO_BOTTOM;
        this.f32637W = obj;
        return this;
    }

    /* JADX INFO: renamed from: p0 */
    public ConstraintReference m24866p0(float f3) {
        this.f32620F = f3;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public ConstraintReference m24867q(Object obj) {
        this.f32650e0 = State.Constraint.BOTTOM_TO_TOP;
        this.f32636V = obj;
        return this;
    }

    /* JADX INFO: renamed from: q0 */
    public ConstraintReference m24868q0(float f3) {
        this.f32659j = f3;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public ConstraintReference m24869r(Object obj, float f3, float f4) {
        this.f32644b0 = m24808B(obj);
        this.f32646c0 = f3;
        this.f32648d0 = f4;
        this.f32650e0 = State.Constraint.CIRCULAR_CONSTRAINT;
        return this;
    }

    /* JADX INFO: renamed from: r0 */
    public ConstraintReference m24870r0(int i3) {
        this.f32624J = i3;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: s */
    public ConstraintReference m24871s() {
        State.Constraint constraint = this.f32650e0;
        if (constraint != null) {
            switch (C19041.f32679a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.f32625K = null;
                    this.f32626L = null;
                    this.f32661k = 0;
                    this.f32669q = 0;
                    break;
                case 3:
                case 4:
                    this.f32627M = null;
                    this.f32628N = null;
                    this.f32663l = 0;
                    this.f32670r = 0;
                    break;
                case 5:
                case 6:
                    this.f32629O = null;
                    this.f32630P = null;
                    this.f32665m = 0;
                    this.f32671s = 0;
                    break;
                case 7:
                case 8:
                    this.f32631Q = null;
                    this.f32632R = null;
                    this.f32666n = 0;
                    this.f32672t = 0;
                    break;
                case 9:
                case 10:
                case 11:
                    this.f32633S = null;
                    this.f32634T = null;
                    this.f32635U = null;
                    this.f32667o = 0;
                    this.f32673u = 0;
                    break;
                case 12:
                case 13:
                case 14:
                    this.f32636V = null;
                    this.f32637W = null;
                    this.f32638X = null;
                    this.f32668p = 0;
                    this.f32674v = 0;
                    break;
                case 17:
                    this.f32639Y = null;
                    break;
                case 18:
                    this.f32644b0 = null;
                    break;
            }
        } else {
            m24872t();
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public ConstraintReference m24872t() {
        this.f32625K = null;
        this.f32626L = null;
        this.f32661k = 0;
        this.f32627M = null;
        this.f32628N = null;
        this.f32663l = 0;
        this.f32629O = null;
        this.f32630P = null;
        this.f32665m = 0;
        this.f32631Q = null;
        this.f32632R = null;
        this.f32666n = 0;
        this.f32633S = null;
        this.f32634T = null;
        this.f32667o = 0;
        this.f32636V = null;
        this.f32637W = null;
        this.f32668p = 0;
        this.f32639Y = null;
        this.f32644b0 = null;
        this.f32657i = 0.5f;
        this.f32659j = 0.5f;
        this.f32669q = 0;
        this.f32670r = 0;
        this.f32671s = 0;
        this.f32672t = 0;
        this.f32673u = 0;
        this.f32674v = 0;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public ConstraintReference m24873u() {
        m24849g0().m24871s();
        m24876y().m24871s();
        m24816G().m24871s();
        m24825P().m24871s();
        return this;
    }

    /* JADX INFO: renamed from: v */
    public ConstraintReference m24874v() {
        m24854j0().m24871s();
        m24853j().m24871s();
        m24861n().m24871s();
        return this;
    }

    /* JADX INFO: renamed from: w */
    public ConstraintWidget m24875w() {
        return new ConstraintWidget(m24814E().m24931l(), m24813C().m24931l());
    }

    /* JADX INFO: renamed from: y */
    public ConstraintReference m24876y() {
        if (this.f32631Q != null) {
            this.f32650e0 = State.Constraint.END_TO_START;
        } else {
            this.f32650e0 = State.Constraint.END_TO_END;
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    public ConstraintReference m24877z(Object obj) {
        this.f32650e0 = State.Constraint.END_TO_END;
        this.f32632R = obj;
        return this;
    }
}
