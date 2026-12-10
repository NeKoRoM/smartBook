package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.Motion;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.key.MotionKeyAttributes;
import androidx.constraintlayout.core.motion.key.MotionKeyCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SpringStopEngine;
import androidx.constraintlayout.core.motion.utils.StopEngine;
import androidx.constraintlayout.core.motion.utils.StopLogicEngine;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class Transition implements TypedValues {

    /* JADX INFO: renamed from: a */
    private HashMap f32794a = new HashMap();

    /* JADX INFO: renamed from: b */
    private HashMap f32795b = new HashMap();

    /* JADX INFO: renamed from: c */
    private TypedBundle f32796c = new TypedBundle();

    /* JADX INFO: renamed from: d */
    private int f32797d = 0;

    /* JADX INFO: renamed from: e */
    private String f32798e = null;

    /* JADX INFO: renamed from: f */
    private Easing f32799f = null;

    /* JADX INFO: renamed from: g */
    private int f32800g = 0;

    /* JADX INFO: renamed from: h */
    private int f32801h = CommonGatewayClient.CODE_400;

    /* JADX INFO: renamed from: i */
    private float f32802i = 0.0f;

    /* JADX INFO: renamed from: j */
    private OnSwipe f32803j = null;

    /* JADX INFO: renamed from: k */
    final CorePixelDp f32804k;

    /* JADX INFO: renamed from: l */
    int f32805l;

    /* JADX INFO: renamed from: m */
    int f32806m;

    /* JADX INFO: renamed from: n */
    int f32807n;

    /* JADX INFO: renamed from: o */
    int f32808o;

    /* JADX INFO: renamed from: p */
    int f32809p;

    /* JADX INFO: renamed from: q */
    int f32810q;

    /* JADX INFO: renamed from: r */
    boolean f32811r;

    /* JADX INFO: loaded from: classes6.dex */
    static class KeyPosition {

        /* JADX INFO: renamed from: a */
        int f32812a;

        /* JADX INFO: renamed from: b */
        float f32813b;

        /* JADX INFO: renamed from: c */
        float f32814c;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class OnSwipe {

        /* JADX INFO: renamed from: a */
        String f32822a;

        /* JADX INFO: renamed from: b */
        private int f32823b;

        /* JADX INFO: renamed from: c */
        private StopEngine f32824c;

        /* JADX INFO: renamed from: d */
        private String f32825d;

        /* JADX INFO: renamed from: e */
        String f32826e;

        /* JADX INFO: renamed from: f */
        private boolean f32827f = true;

        /* JADX INFO: renamed from: g */
        private int f32828g = 0;

        /* JADX INFO: renamed from: h */
        private float f32829h = 1.0f;

        /* JADX INFO: renamed from: i */
        private float f32830i = 10.0f;

        /* JADX INFO: renamed from: j */
        private int f32831j = 0;

        /* JADX INFO: renamed from: k */
        private float f32832k = 4.0f;

        /* JADX INFO: renamed from: l */
        private float f32833l = 1.2f;

        /* JADX INFO: renamed from: m */
        private int f32834m = 0;

        /* JADX INFO: renamed from: n */
        private float f32835n = 1.0f;

        /* JADX INFO: renamed from: o */
        private float f32836o = 400.0f;

        /* JADX INFO: renamed from: p */
        private float f32837p = 10.0f;

        /* JADX INFO: renamed from: q */
        private float f32838q = 0.01f;

        /* JADX INFO: renamed from: r */
        private float f32839r = 0.0f;

        /* JADX INFO: renamed from: s */
        private int f32840s = 0;

        /* JADX INFO: renamed from: t */
        private long f32841t;

        /* JADX INFO: renamed from: u */
        public static final String[] f32816u = {"top", TtmlNode.LEFT, TtmlNode.RIGHT, "bottom", "middle", "start", TtmlNode.END};

        /* JADX INFO: renamed from: v */
        private static final float[][] f32817v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

        /* JADX INFO: renamed from: w */
        public static final String[] f32818w = {"up", "down", TtmlNode.LEFT, TtmlNode.RIGHT, "start", TtmlNode.END, "clockwise", "anticlockwise"};

        /* JADX INFO: renamed from: x */
        public static final String[] f32819x = {"velocity", "spring"};

        /* JADX INFO: renamed from: y */
        public static final String[] f32820y = {"autocomplete", "toStart", "toEnd", "stop", "decelerate", "decelerateComplete", "neverCompleteStart", "neverCompleteEnd"};

        /* JADX INFO: renamed from: z */
        public static final String[] f32821z = {"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};

        /* JADX INFO: renamed from: A */
        private static final float[][] f32815A = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

        OnSwipe() {
        }

        /* JADX INFO: renamed from: a */
        void m25019a(float f3, float f4, long j3, float f5) {
            SpringStopEngine springStopEngine;
            StopLogicEngine stopLogicEngine;
            StopLogicEngine.Decelerate decelerate;
            this.f32841t = j3;
            float fAbs = Math.abs(f4);
            float f6 = this.f32832k;
            if (fAbs > f6) {
                f4 = Math.signum(f4) * f6;
            }
            float f7 = f4;
            float fM25020b = m25020b(f3, f7, f5);
            this.f32839r = fM25020b;
            if (fM25020b == f3) {
                this.f32824c = null;
                return;
            }
            if (this.f32834m == 4 && this.f32831j == 0) {
                StopEngine stopEngine = this.f32824c;
                if (stopEngine instanceof StopLogicEngine.Decelerate) {
                    decelerate = (StopLogicEngine.Decelerate) stopEngine;
                } else {
                    decelerate = new StopLogicEngine.Decelerate();
                    this.f32824c = decelerate;
                }
                decelerate.m24717c(f3, this.f32839r, f7);
                return;
            }
            if (this.f32831j == 0) {
                StopEngine stopEngine2 = this.f32824c;
                if (stopEngine2 instanceof StopLogicEngine) {
                    stopLogicEngine = (StopLogicEngine) stopEngine2;
                } else {
                    stopLogicEngine = new StopLogicEngine();
                    this.f32824c = stopLogicEngine;
                }
                stopLogicEngine.m24715d(f3, this.f32839r, f7, f5, this.f32833l, this.f32832k);
                return;
            }
            StopEngine stopEngine3 = this.f32824c;
            if (stopEngine3 instanceof SpringStopEngine) {
                springStopEngine = (SpringStopEngine) stopEngine3;
            } else {
                springStopEngine = new SpringStopEngine();
                this.f32824c = springStopEngine;
            }
            springStopEngine.m24711d(f3, this.f32839r, f7, this.f32835n, this.f32836o, this.f32837p, this.f32838q, this.f32840s);
        }

        /* JADX INFO: renamed from: b */
        float m25020b(float f3, float f4, float f5) {
            float fAbs = (((Math.abs(f4) * 0.5f) * f4) / this.f32833l) + f3;
            switch (this.f32834m) {
                case 1:
                    return f3 >= 1.0f ? 1.0f : 0.0f;
                case 2:
                    return f3 <= 0.0f ? 0.0f : 1.0f;
                case 3:
                    return Float.NaN;
                case 4:
                    return Math.max(0.0f, Math.min(1.0f, fAbs));
                case 5:
                    if (fAbs <= 0.2f || fAbs >= 0.8f) {
                        return fAbs > 0.5f ? 1.0f : 0.0f;
                    }
                    return fAbs;
                case 6:
                    return 1.0f;
                case 7:
                    return 0.0f;
                default:
                    return ((double) fAbs) > 0.5d ? 1.0f : 0.0f;
            }
        }

        /* JADX INFO: renamed from: c */
        float[] m25021c() {
            return f32815A[this.f32828g];
        }

        /* JADX INFO: renamed from: d */
        float m25022d() {
            return this.f32829h;
        }

        /* JADX INFO: renamed from: e */
        float[] m25023e() {
            return f32817v[this.f32823b];
        }

        /* JADX INFO: renamed from: f */
        public float m25024f(long j3) {
            return this.f32824c.mo24710b() ? this.f32839r : this.f32824c.getInterpolation((j3 - this.f32841t) * 1.0E-9f);
        }

        /* JADX INFO: renamed from: g */
        public boolean m25025g(float f3) {
            StopEngine stopEngine;
            return (this.f32834m == 3 || (stopEngine = this.f32824c) == null || stopEngine.mo24710b()) ? false : true;
        }

        /* JADX INFO: renamed from: h */
        void m25026h(String str) {
            this.f32822a = str;
        }

        /* JADX INFO: renamed from: i */
        void m25027i(int i3) {
            this.f32823b = i3;
        }

        /* JADX INFO: renamed from: j */
        void m25028j(int i3) {
            this.f32831j = i3;
        }

        /* JADX INFO: renamed from: k */
        void m25029k(int i3) {
            this.f32828g = i3;
            this.f32827f = i3 < 2;
        }

        /* JADX INFO: renamed from: l */
        void m25030l(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32829h = f3;
        }

        /* JADX INFO: renamed from: m */
        void m25031m(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32830i = f3;
        }

        /* JADX INFO: renamed from: n */
        void m25032n(String str) {
            this.f32826e = str;
        }

        /* JADX INFO: renamed from: o */
        void m25033o(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32833l = f3;
        }

        /* JADX INFO: renamed from: p */
        void m25034p(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32832k = f3;
        }

        /* JADX INFO: renamed from: q */
        void m25035q(int i3) {
            this.f32834m = i3;
        }

        /* JADX INFO: renamed from: r */
        void m25036r(String str) {
            this.f32825d = str;
        }

        /* JADX INFO: renamed from: s */
        void m25037s(int i3) {
            this.f32840s = i3;
        }

        /* JADX INFO: renamed from: t */
        void m25038t(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32837p = f3;
        }

        /* JADX INFO: renamed from: u */
        void m25039u(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32835n = f3;
        }

        /* JADX INFO: renamed from: v */
        void m25040v(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32836o = f3;
        }

        /* JADX INFO: renamed from: w */
        void m25041w(float f3) {
            if (Float.isNaN(f3)) {
                return;
            }
            this.f32838q = f3;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class WidgetState {

        /* JADX INFO: renamed from: d */
        Motion f32845d;

        /* JADX INFO: renamed from: e */
        boolean f32846e = true;

        /* JADX INFO: renamed from: i */
        KeyCache f32850i = new KeyCache();

        /* JADX INFO: renamed from: j */
        int f32851j = -1;

        /* JADX INFO: renamed from: k */
        int f32852k = -1;

        /* JADX INFO: renamed from: a */
        WidgetFrame f32842a = new WidgetFrame();

        /* JADX INFO: renamed from: b */
        WidgetFrame f32843b = new WidgetFrame();

        /* JADX INFO: renamed from: c */
        WidgetFrame f32844c = new WidgetFrame();

        /* JADX INFO: renamed from: f */
        MotionWidget f32847f = new MotionWidget(this.f32842a);

        /* JADX INFO: renamed from: g */
        MotionWidget f32848g = new MotionWidget(this.f32843b);

        /* JADX INFO: renamed from: h */
        MotionWidget f32849h = new MotionWidget(this.f32844c);

        public WidgetState() {
            Motion motion = new Motion(this.f32847f);
            this.f32845d = motion;
            motion.m24550z(this.f32847f);
            this.f32845d.m24546v(this.f32848g);
        }

        /* JADX INFO: renamed from: a */
        public WidgetFrame m25042a(int i3) {
            if (i3 == 0) {
                return this.f32842a;
            }
            return i3 == 1 ? this.f32843b : this.f32844c;
        }

        /* JADX INFO: renamed from: b */
        String m25043b() {
            return this.f32845d.m24538j();
        }

        /* JADX INFO: renamed from: c */
        public void m25044c(int i3, int i4, float f3, Transition transition) {
            this.f32851j = i4;
            this.f32852k = i3;
            if (this.f32846e) {
                this.f32845d.m24528B(i3, i4, 1.0f, System.nanoTime());
                this.f32846e = false;
            }
            WidgetFrame.m25062m(i3, i4, this.f32844c, this.f32842a, this.f32843b, transition, f3);
            this.f32844c.f32870q = f3;
            this.f32845d.m24545t(this.f32849h, f3, System.nanoTime(), this.f32850i);
        }

        /* JADX INFO: renamed from: d */
        public void m25045d(TypedBundle typedBundle, CustomVariable[] customVariableArr) {
            MotionKeyAttributes motionKeyAttributes = new MotionKeyAttributes();
            typedBundle.m24734g(motionKeyAttributes);
            if (customVariableArr != null) {
                for (int i3 = 0; i3 < customVariableArr.length; i3++) {
                    motionKeyAttributes.f32309e.put(customVariableArr[i3].m24508g(), customVariableArr[i3]);
                }
            }
            this.f32845d.m24535f(motionKeyAttributes);
        }

        /* JADX INFO: renamed from: e */
        public void m25046e(TypedBundle typedBundle) {
            MotionKeyCycle motionKeyCycle = new MotionKeyCycle();
            typedBundle.m24734g(motionKeyCycle);
            this.f32845d.m24535f(motionKeyCycle);
        }

        /* JADX INFO: renamed from: f */
        public void m25047f(TypedBundle typedBundle) {
            MotionKeyPosition motionKeyPosition = new MotionKeyPosition();
            typedBundle.m24734g(motionKeyPosition);
            this.f32845d.m24535f(motionKeyPosition);
        }

        /* JADX INFO: renamed from: g */
        public void m25048g(WidgetState widgetState) {
            this.f32845d.m24529D(widgetState.f32845d);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: h */
        public void m25049h(ConstraintWidget constraintWidget, int i3) {
            if (i3 == 0) {
                this.f32842a.m25081w(constraintWidget);
                MotionWidget motionWidget = this.f32847f;
                motionWidget.m24593R(motionWidget);
                this.f32845d.m24550z(this.f32847f);
                this.f32846e = true;
            } else if (i3 == 1) {
                this.f32843b.m25081w(constraintWidget);
                this.f32845d.m24546v(this.f32848g);
                this.f32846e = true;
            }
            this.f32852k = -1;
        }
    }

    public Transition(CorePixelDp corePixelDp) {
        this.f32804k = corePixelDp;
    }

    /* JADX INFO: renamed from: l */
    private void m24984l(float f3) {
        int i3 = this.f32805l;
        this.f32809p = (int) (i3 + 0.5f + ((this.f32807n - i3) * f3));
        int i4 = this.f32806m;
        this.f32810q = (int) (i4 + 0.5f + ((this.f32808o - i4) * f3));
    }

    /* JADX INFO: renamed from: A */
    public WidgetFrame m24985A(ConstraintWidget constraintWidget) {
        return m24988D(constraintWidget.f33078o, null, 0).f32842a;
    }

    /* JADX INFO: renamed from: B */
    public WidgetFrame m24986B(String str) {
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        if (widgetState == null) {
            return null;
        }
        return widgetState.f32842a;
    }

    /* JADX INFO: renamed from: C */
    public float m24987C(long j3) {
        OnSwipe onSwipe = this.f32803j;
        if (onSwipe != null) {
            return onSwipe.m25024f(j3);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: D */
    public WidgetState m24988D(String str, ConstraintWidget constraintWidget, int i3) {
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        if (widgetState == null) {
            widgetState = new WidgetState();
            this.f32796c.m24734g(widgetState.f32845d);
            widgetState.f32847f.m24593R(widgetState.f32845d);
            this.f32795b.put(str, widgetState);
            if (constraintWidget != null) {
                widgetState.m25049h(constraintWidget, i3);
            }
        }
        return widgetState;
    }

    /* JADX INFO: renamed from: E */
    public boolean m24989E() {
        return this.f32803j != null;
    }

    /* JADX INFO: renamed from: F */
    public boolean m24990F() {
        return this.f32794a.size() > 0;
    }

    /* JADX INFO: renamed from: G */
    public void m24991G(int i3, int i4, float f3) {
        if (this.f32811r) {
            m24984l(f3);
        }
        Easing easing = this.f32799f;
        if (easing != null) {
            f3 = (float) easing.mo24648a(f3);
        }
        Iterator it = this.f32795b.keySet().iterator();
        while (it.hasNext()) {
            ((WidgetState) this.f32795b.get((String) it.next())).m25044c(i3, i4, f3, this);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m24992H() {
        return this.f32795b.isEmpty();
    }

    /* JADX INFO: renamed from: I */
    public boolean m24993I(float f3, float f4) {
        OnSwipe onSwipe = this.f32803j;
        if (onSwipe == null) {
            return false;
        }
        String str = onSwipe.f32826e;
        if (str == null) {
            return true;
        }
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        if (widgetState == null) {
            System.err.println("mLimitBoundsTo target is null");
            return false;
        }
        WidgetFrame widgetFrameM25042a = widgetState.m25042a(2);
        return f3 >= ((float) widgetFrameM25042a.f32855b) && f3 < ((float) widgetFrameM25042a.f32857d) && f4 >= ((float) widgetFrameM25042a.f32856c) && f4 < ((float) widgetFrameM25042a.f32858e);
    }

    /* JADX INFO: renamed from: J */
    public boolean m24994J(float f3) {
        return this.f32803j.m25025g(f3);
    }

    /* JADX INFO: renamed from: K */
    void m24995K() {
        this.f32803j = null;
        this.f32796c.m24735h();
    }

    /* JADX INFO: renamed from: L */
    public void m24996L(float f3, long j3, float f4, float f5) {
        OnSwipe onSwipe = this.f32803j;
        if (onSwipe != null) {
            WidgetState widgetState = (WidgetState) this.f32795b.get(onSwipe.f32822a);
            float[] fArr = new float[2];
            float[] fArrM25021c = this.f32803j.m25021c();
            float[] fArrM25023e = this.f32803j.m25023e();
            widgetState.f32845d.m24540l(f3, fArrM25023e[0], fArrM25023e[1], fArr);
            if (Math.abs((fArrM25021c[0] * fArr[0]) + (fArrM25021c[1] * fArr[1])) < 0.01d) {
                fArr[0] = 0.01f;
                fArr[1] = 0.01f;
            }
            this.f32803j.m25019a(f3, (fArrM25021c[0] != 0.0f ? f4 / fArr[0] : f5 / fArr[1]) * this.f32803j.m25022d(), j3, this.f32801h * 0.001f);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m24997M(TypedBundle typedBundle) {
        typedBundle.m24733f(this.f32796c);
        typedBundle.m24734g(this);
    }

    /* JADX INFO: renamed from: N */
    public void m24998N(ConstraintWidgetContainer constraintWidgetContainer, int i3) {
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidgetContainer.f33053b0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z2 = dimensionBehaviour == dimensionBehaviour2;
        this.f32811r = z2;
        this.f32811r = z2 | (dimensionBehaviourArr[1] == dimensionBehaviour2);
        if (i3 == 0) {
            int iM25267a0 = constraintWidgetContainer.m25267a0();
            this.f32805l = iM25267a0;
            this.f32809p = iM25267a0;
            int iM25330z = constraintWidgetContainer.m25330z();
            this.f32806m = iM25330z;
            this.f32810q = iM25330z;
        } else {
            this.f32807n = constraintWidgetContainer.m25267a0();
            this.f32808o = constraintWidgetContainer.m25330z();
        }
        ArrayList arrayListM25465z1 = constraintWidgetContainer.m25465z1();
        int size = arrayListM25465z1.size();
        WidgetState[] widgetStateArr = new WidgetState[size];
        for (int i4 = 0; i4 < size; i4++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i4);
            WidgetState widgetStateM24988D = m24988D(constraintWidget.f33078o, null, i3);
            widgetStateArr[i4] = widgetStateM24988D;
            widgetStateM24988D.m25049h(constraintWidget, i3);
            String strM25043b = widgetStateM24988D.m25043b();
            if (strM25043b != null) {
                widgetStateM24988D.m25048g(m24988D(strM25043b, null, i3));
            }
        }
        m25004k();
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (i3 != 706) {
            return false;
        }
        this.f32802i = f3;
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 != 705) {
            return false;
        }
        this.f32798e = str;
        this.f32799f = Easing.m24647c(str);
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public void m24999f(int i3, String str, String str2, int i4) {
        m24988D(str, null, i3).m25042a(i3).m25064c(str2, i4);
    }

    /* JADX INFO: renamed from: g */
    public void m25000g(int i3, String str, String str2, float f3) {
        m24988D(str, null, i3).m25042a(i3).m25065d(str2, f3);
    }

    /* JADX INFO: renamed from: h */
    public void m25001h(String str, TypedBundle typedBundle, CustomVariable[] customVariableArr) {
        m24988D(str, null, 0).m25045d(typedBundle, customVariableArr);
    }

    /* JADX INFO: renamed from: i */
    public void m25002i(String str, TypedBundle typedBundle) {
        m24988D(str, null, 0).m25046e(typedBundle);
    }

    /* JADX INFO: renamed from: j */
    public void m25003j(String str, TypedBundle typedBundle) {
        m24988D(str, null, 0).m25047f(typedBundle);
    }

    /* JADX INFO: renamed from: k */
    public void m25004k() {
        float fMin;
        float fMax;
        float f3 = this.f32802i;
        if (f3 == 0.0f) {
            return;
        }
        boolean z2 = ((double) f3) < 0.0d;
        float fAbs = Math.abs(f3);
        Iterator it = this.f32795b.keySet().iterator();
        do {
            fMin = Float.MAX_VALUE;
            fMax = -3.4028235E38f;
            if (!it.hasNext()) {
                Iterator it2 = this.f32795b.keySet().iterator();
                while (it2.hasNext()) {
                    Motion motion = ((WidgetState) this.f32795b.get((String) it2.next())).f32845d;
                    float fM24541m = motion.m24541m() + motion.m24542n();
                    fMin = Math.min(fMin, fM24541m);
                    fMax = Math.max(fMax, fM24541m);
                }
                Iterator it3 = this.f32795b.keySet().iterator();
                while (it3.hasNext()) {
                    Motion motion2 = ((WidgetState) this.f32795b.get((String) it3.next())).f32845d;
                    float fM24541m2 = motion2.m24541m() + motion2.m24542n();
                    float f4 = fMax - fMin;
                    float f5 = fAbs - (((fM24541m2 - fMin) * fAbs) / f4);
                    if (z2) {
                        f5 = fAbs - (((fMax - fM24541m2) / f4) * fAbs);
                    }
                    motion2.m24549y(1.0f / (1.0f - fAbs));
                    motion2.m24548x(f5);
                }
                return;
            }
        } while (Float.isNaN(((WidgetState) this.f32795b.get((String) it.next())).f32845d.m24543p()));
        Iterator it4 = this.f32795b.keySet().iterator();
        while (it4.hasNext()) {
            float fM24543p = ((WidgetState) this.f32795b.get((String) it4.next())).f32845d.m24543p();
            if (!Float.isNaN(fM24543p)) {
                fMin = Math.min(fMin, fM24543p);
                fMax = Math.max(fMax, fM24543p);
            }
        }
        Iterator it5 = this.f32795b.keySet().iterator();
        while (it5.hasNext()) {
            Motion motion3 = ((WidgetState) this.f32795b.get((String) it5.next())).f32845d;
            float fM24543p2 = motion3.m24543p();
            if (!Float.isNaN(fM24543p2)) {
                float f6 = 1.0f / (1.0f - fAbs);
                float f7 = fMax - fMin;
                float f8 = fAbs - (((fM24543p2 - fMin) * fAbs) / f7);
                if (z2) {
                    f8 = fAbs - (((fMax - fM24543p2) / f7) * fAbs);
                }
                motion3.m24549y(f6);
                motion3.m24548x(f8);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m25005m() {
        this.f32795b.clear();
    }

    /* JADX INFO: renamed from: n */
    OnSwipe m25006n() {
        OnSwipe onSwipe = new OnSwipe();
        this.f32803j = onSwipe;
        return onSwipe;
    }

    /* JADX INFO: renamed from: o */
    public float m25007o(float f3, int i3, int i4, float f4, float f5) {
        float fAbs;
        float fM25022d;
        Iterator it = this.f32795b.values().iterator();
        WidgetState widgetState = it.hasNext() ? (WidgetState) it.next() : null;
        OnSwipe onSwipe = this.f32803j;
        if (onSwipe == null || widgetState == null) {
            if (widgetState != null) {
                return (-f5) / widgetState.f32851j;
            }
            return 1.0f;
        }
        String str = onSwipe.f32822a;
        if (str == null) {
            float[] fArrM25021c = onSwipe.m25021c();
            int i5 = widgetState.f32851j;
            float f6 = i5;
            float f7 = i5;
            float f8 = fArrM25021c[0];
            fAbs = f8 != 0.0f ? (f4 * Math.abs(f8)) / f6 : (f5 * Math.abs(fArrM25021c[1])) / f7;
            fM25022d = this.f32803j.m25022d();
        } else {
            WidgetState widgetState2 = (WidgetState) this.f32795b.get(str);
            float[] fArrM25021c2 = this.f32803j.m25021c();
            float[] fArrM25023e = this.f32803j.m25023e();
            float[] fArr = new float[2];
            widgetState2.m25044c(i3, i4, f3, this);
            widgetState2.f32845d.m24540l(f3, fArrM25023e[0], fArrM25023e[1], fArr);
            float f9 = fArrM25021c2[0];
            fAbs = f9 != 0.0f ? (f4 * Math.abs(f9)) / fArr[0] : (f5 * Math.abs(fArrM25021c2[1])) / fArr[1];
            fM25022d = this.f32803j.m25022d();
        }
        return fAbs * fM25022d;
    }

    /* JADX INFO: renamed from: p */
    public KeyPosition m25008p(String str, int i3) {
        KeyPosition keyPosition;
        while (i3 <= 100) {
            HashMap map = (HashMap) this.f32794a.get(Integer.valueOf(i3));
            if (map != null && (keyPosition = (KeyPosition) map.get(str)) != null) {
                return keyPosition;
            }
            i3++;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public KeyPosition m25009q(String str, int i3) {
        KeyPosition keyPosition;
        while (i3 >= 0) {
            HashMap map = (HashMap) this.f32794a.get(Integer.valueOf(i3));
            if (map != null && (keyPosition = (KeyPosition) map.get(str)) != null) {
                return keyPosition;
            }
            i3--;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public WidgetFrame m25010r(ConstraintWidget constraintWidget) {
        return m24988D(constraintWidget.f33078o, null, 1).f32843b;
    }

    /* JADX INFO: renamed from: s */
    public WidgetFrame m25011s(String str) {
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        if (widgetState == null) {
            return null;
        }
        return widgetState.f32843b;
    }

    /* JADX INFO: renamed from: t */
    public WidgetFrame m25012t(ConstraintWidget constraintWidget) {
        return m24988D(constraintWidget.f33078o, null, 2).f32844c;
    }

    /* JADX INFO: renamed from: u */
    public WidgetFrame m25013u(String str) {
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        if (widgetState == null) {
            return null;
        }
        return widgetState.f32844c;
    }

    /* JADX INFO: renamed from: v */
    public int m25014v() {
        return this.f32810q;
    }

    /* JADX INFO: renamed from: w */
    public int m25015w() {
        return this.f32809p;
    }

    /* JADX INFO: renamed from: x */
    public int m25016x(String str, float[] fArr, int[] iArr, int[] iArr2) {
        return ((WidgetState) this.f32795b.get(str)).f32845d.m24536g(fArr, iArr, iArr2);
    }

    /* JADX INFO: renamed from: y */
    public Motion m25017y(String str) {
        return m24988D(str, null, 0).f32845d;
    }

    /* JADX INFO: renamed from: z */
    public float[] m25018z(String str) {
        WidgetState widgetState = (WidgetState) this.f32795b.get(str);
        float[] fArr = new float[MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES];
        widgetState.f32845d.m24537h(fArr, 62);
        return fArr;
    }
}
