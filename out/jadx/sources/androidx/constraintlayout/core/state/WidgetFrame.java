package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class WidgetFrame {

    /* JADX INFO: renamed from: v */
    public static float f32853v = Float.NaN;

    /* JADX INFO: renamed from: a */
    public ConstraintWidget f32854a;

    /* JADX INFO: renamed from: b */
    public int f32855b;

    /* JADX INFO: renamed from: c */
    public int f32856c;

    /* JADX INFO: renamed from: d */
    public int f32857d;

    /* JADX INFO: renamed from: e */
    public int f32858e;

    /* JADX INFO: renamed from: f */
    public float f32859f;

    /* JADX INFO: renamed from: g */
    public float f32860g;

    /* JADX INFO: renamed from: h */
    public float f32861h;

    /* JADX INFO: renamed from: i */
    public float f32862i;

    /* JADX INFO: renamed from: j */
    public float f32863j;

    /* JADX INFO: renamed from: k */
    public float f32864k;

    /* JADX INFO: renamed from: l */
    public float f32865l;

    /* JADX INFO: renamed from: m */
    public float f32866m;

    /* JADX INFO: renamed from: n */
    public float f32867n;

    /* JADX INFO: renamed from: o */
    public float f32868o;

    /* JADX INFO: renamed from: p */
    public float f32869p;

    /* JADX INFO: renamed from: q */
    public float f32870q;

    /* JADX INFO: renamed from: r */
    public int f32871r;

    /* JADX INFO: renamed from: s */
    private final HashMap f32872s;

    /* JADX INFO: renamed from: t */
    public String f32873t;

    /* JADX INFO: renamed from: u */
    TypedBundle f32874u;

    public WidgetFrame() {
        this.f32854a = null;
        this.f32855b = 0;
        this.f32856c = 0;
        this.f32857d = 0;
        this.f32858e = 0;
        this.f32859f = Float.NaN;
        this.f32860g = Float.NaN;
        this.f32861h = Float.NaN;
        this.f32862i = Float.NaN;
        this.f32863j = Float.NaN;
        this.f32864k = Float.NaN;
        this.f32865l = Float.NaN;
        this.f32866m = Float.NaN;
        this.f32867n = Float.NaN;
        this.f32868o = Float.NaN;
        this.f32869p = Float.NaN;
        this.f32870q = Float.NaN;
        this.f32871r = 0;
        this.f32872s = new HashMap();
        this.f32873t = null;
    }

    public WidgetFrame(WidgetFrame widgetFrame) {
        this.f32854a = null;
        this.f32855b = 0;
        this.f32856c = 0;
        this.f32857d = 0;
        this.f32858e = 0;
        this.f32859f = Float.NaN;
        this.f32860g = Float.NaN;
        this.f32861h = Float.NaN;
        this.f32862i = Float.NaN;
        this.f32863j = Float.NaN;
        this.f32864k = Float.NaN;
        this.f32865l = Float.NaN;
        this.f32866m = Float.NaN;
        this.f32867n = Float.NaN;
        this.f32868o = Float.NaN;
        this.f32869p = Float.NaN;
        this.f32870q = Float.NaN;
        this.f32871r = 0;
        this.f32872s = new HashMap();
        this.f32873t = null;
        this.f32854a = widgetFrame.f32854a;
        this.f32855b = widgetFrame.f32855b;
        this.f32856c = widgetFrame.f32856c;
        this.f32857d = widgetFrame.f32857d;
        this.f32858e = widgetFrame.f32858e;
        m25082x(widgetFrame);
    }

    public WidgetFrame(ConstraintWidget constraintWidget) {
        this.f32854a = null;
        this.f32855b = 0;
        this.f32856c = 0;
        this.f32857d = 0;
        this.f32858e = 0;
        this.f32859f = Float.NaN;
        this.f32860g = Float.NaN;
        this.f32861h = Float.NaN;
        this.f32862i = Float.NaN;
        this.f32863j = Float.NaN;
        this.f32864k = Float.NaN;
        this.f32865l = Float.NaN;
        this.f32866m = Float.NaN;
        this.f32867n = Float.NaN;
        this.f32868o = Float.NaN;
        this.f32869p = Float.NaN;
        this.f32870q = Float.NaN;
        this.f32871r = 0;
        this.f32872s = new HashMap();
        this.f32873t = null;
        this.f32854a = constraintWidget;
    }

    /* JADX INFO: renamed from: a */
    private static void m25059a(StringBuilder sb, String str, float f3) {
        if (Float.isNaN(f3)) {
            return;
        }
        sb.append(str);
        sb.append(": ");
        sb.append(f3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: b */
    private static void m25060b(StringBuilder sb, String str, int i3) {
        sb.append(str);
        sb.append(": ");
        sb.append(i3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: l */
    private static float m25061l(float f3, float f4, float f5, float f6) {
        boolean zIsNaN = Float.isNaN(f3);
        boolean zIsNaN2 = Float.isNaN(f4);
        if (zIsNaN && zIsNaN2) {
            return Float.NaN;
        }
        if (zIsNaN) {
            f3 = f5;
        }
        if (zIsNaN2) {
            f4 = f5;
        }
        return f3 + (f6 * (f4 - f3));
    }

    /* JADX INFO: renamed from: m */
    public static void m25062m(int i3, int i4, WidgetFrame widgetFrame, WidgetFrame widgetFrame2, WidgetFrame widgetFrame3, Transition transition, float f3) {
        int i5;
        float f4;
        int i6;
        int i7;
        int i8;
        float f5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f6 = 100.0f * f3;
        int i14 = (int) f6;
        int i15 = widgetFrame2.f32855b;
        int i16 = widgetFrame2.f32856c;
        int i17 = widgetFrame3.f32855b;
        int i18 = widgetFrame3.f32856c;
        int i19 = widgetFrame2.f32857d - i15;
        int i20 = widgetFrame2.f32858e - i16;
        int i21 = widgetFrame3.f32857d - i17;
        int i22 = widgetFrame3.f32858e - i18;
        float f7 = widgetFrame2.f32869p;
        float f8 = widgetFrame3.f32869p;
        if (widgetFrame2.f32871r == 8) {
            i16 -= (int) (i22 / 2.0f);
            i7 = i15 - ((int) (i21 / 2.0f));
            if (Float.isNaN(f7)) {
                i6 = i22;
                i5 = i21;
                f4 = 0.0f;
            } else {
                f4 = f7;
                i5 = i21;
                i6 = i22;
            }
        } else {
            i5 = i19;
            f4 = f7;
            i6 = i20;
            i7 = i15;
        }
        if (widgetFrame3.f32871r == 8) {
            i17 -= (int) (i5 / 2.0f);
            i18 -= (int) (i6 / 2.0f);
            i21 = i5;
            i22 = i6;
            if (Float.isNaN(f8)) {
                f8 = 0.0f;
            }
        }
        if (Float.isNaN(f4) && !Float.isNaN(f8)) {
            f4 = 1.0f;
        }
        if (!Float.isNaN(f4) && Float.isNaN(f8)) {
            f8 = 1.0f;
        }
        float f9 = widgetFrame2.f32871r == 4 ? 0.0f : f4;
        float f10 = widgetFrame3.f32871r == 4 ? 0.0f : f8;
        if (widgetFrame.f32854a == null || !transition.m24990F()) {
            i8 = i16;
            f5 = f3;
            i9 = i7;
            i10 = i17;
        } else {
            Transition.KeyPosition keyPositionM25009q = transition.m25009q(widgetFrame.f32854a.f33078o, i14);
            i8 = i16;
            Transition.KeyPosition keyPositionM25008p = transition.m25008p(widgetFrame.f32854a.f33078o, i14);
            if (keyPositionM25009q == keyPositionM25008p) {
                keyPositionM25008p = null;
            }
            if (keyPositionM25009q != null) {
                int i23 = (int) (keyPositionM25009q.f32813b * i3);
                i11 = i4;
                i8 = (int) (keyPositionM25009q.f32814c * i11);
                i12 = keyPositionM25009q.f32812a;
                i9 = i23;
            } else {
                i11 = i4;
                i9 = i7;
                i12 = 0;
            }
            if (keyPositionM25008p != null) {
                i10 = (int) (keyPositionM25008p.f32813b * i3);
                i18 = (int) (keyPositionM25008p.f32814c * i11);
                i13 = keyPositionM25008p.f32812a;
            } else {
                i13 = 100;
                i10 = i17;
            }
            f5 = (f6 - i12) / (i13 - i12);
        }
        int i24 = i8;
        widgetFrame.f32854a = widgetFrame2.f32854a;
        int i25 = (int) (i9 + ((i10 - i9) * f5));
        widgetFrame.f32855b = i25;
        int i26 = (int) (i24 + (f5 * (i18 - i24)));
        widgetFrame.f32856c = i26;
        float f11 = 1.0f - f3;
        widgetFrame.f32857d = i25 + ((int) ((i5 * f11) + (i21 * f3)));
        widgetFrame.f32858e = i26 + ((int) ((f11 * i6) + (i22 * f3)));
        widgetFrame.f32859f = m25061l(widgetFrame2.f32859f, widgetFrame3.f32859f, 0.5f, f3);
        widgetFrame.f32860g = m25061l(widgetFrame2.f32860g, widgetFrame3.f32860g, 0.5f, f3);
        widgetFrame.f32861h = m25061l(widgetFrame2.f32861h, widgetFrame3.f32861h, 0.0f, f3);
        widgetFrame.f32862i = m25061l(widgetFrame2.f32862i, widgetFrame3.f32862i, 0.0f, f3);
        widgetFrame.f32863j = m25061l(widgetFrame2.f32863j, widgetFrame3.f32863j, 0.0f, f3);
        widgetFrame.f32867n = m25061l(widgetFrame2.f32867n, widgetFrame3.f32867n, 1.0f, f3);
        widgetFrame.f32868o = m25061l(widgetFrame2.f32868o, widgetFrame3.f32868o, 1.0f, f3);
        widgetFrame.f32864k = m25061l(widgetFrame2.f32864k, widgetFrame3.f32864k, 0.0f, f3);
        widgetFrame.f32865l = m25061l(widgetFrame2.f32865l, widgetFrame3.f32865l, 0.0f, f3);
        widgetFrame.f32866m = m25061l(widgetFrame2.f32866m, widgetFrame3.f32866m, 0.0f, f3);
        widgetFrame.f32869p = m25061l(f9, f10, 1.0f, f3);
        Set<String> setKeySet = widgetFrame3.f32872s.keySet();
        widgetFrame.f32872s.clear();
        for (String str : setKeySet) {
            if (widgetFrame2.f32872s.containsKey(str)) {
                CustomVariable customVariable = (CustomVariable) widgetFrame2.f32872s.get(str);
                CustomVariable customVariable2 = (CustomVariable) widgetFrame3.f32872s.get(str);
                CustomVariable customVariable3 = new CustomVariable(customVariable);
                widgetFrame.f32872s.put(str, customVariable3);
                if (customVariable.m24514m() == 1) {
                    customVariable3.m24519r(Float.valueOf(m25061l(customVariable.m24511j(), customVariable2.m24511j(), 0.0f, f3)));
                } else {
                    int iM24514m = customVariable.m24514m();
                    float[] fArr = new float[iM24514m];
                    float[] fArr2 = new float[iM24514m];
                    customVariable.m24512k(fArr);
                    customVariable2.m24512k(fArr2);
                    for (int i27 = 0; i27 < iM24514m; i27++) {
                        fArr[i27] = m25061l(fArr[i27], fArr2[i27], 0.0f, f3);
                        customVariable3.m24520s(fArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m25063q(StringBuilder sb, ConstraintAnchor.Type type) {
        ConstraintAnchor constraintAnchorMo25306q = this.f32854a.mo25306q(type);
        if (constraintAnchorMo25306q == null || constraintAnchorMo25306q.f32989f == null) {
            return;
        }
        sb.append("Anchor");
        sb.append(type.name());
        sb.append(": ['");
        String str = constraintAnchorMo25306q.f32989f.m25197h().f33078o;
        if (str == null) {
            str = "#PARENT";
        }
        sb.append(str);
        sb.append("', '");
        sb.append(constraintAnchorMo25306q.f32989f.m25200k().name());
        sb.append("', '");
        sb.append(constraintAnchorMo25306q.f32990g);
        sb.append("'],\n");
    }

    /* JADX INFO: renamed from: c */
    public void m25064c(String str, int i3) {
        m25077s(str, 902, i3);
    }

    /* JADX INFO: renamed from: d */
    public void m25065d(String str, float f3) {
        m25076r(str, 901, f3);
    }

    /* JADX INFO: renamed from: e */
    public float m25066e() {
        int i3 = this.f32855b;
        return i3 + ((this.f32857d - i3) / 2.0f);
    }

    /* JADX INFO: renamed from: f */
    public float m25067f() {
        int i3 = this.f32856c;
        return i3 + ((this.f32858e - i3) / 2.0f);
    }

    /* JADX INFO: renamed from: g */
    public CustomVariable m25068g(String str) {
        return (CustomVariable) this.f32872s.get(str);
    }

    /* JADX INFO: renamed from: h */
    public Set m25069h() {
        return this.f32872s.keySet();
    }

    /* JADX INFO: renamed from: i */
    public String m25070i() {
        ConstraintWidget constraintWidget = this.f32854a;
        return constraintWidget == null ? "unknown" : constraintWidget.f33078o;
    }

    /* JADX INFO: renamed from: j */
    public TypedBundle m25071j() {
        return this.f32874u;
    }

    /* JADX INFO: renamed from: k */
    public int m25072k() {
        return Math.max(0, this.f32858e - this.f32856c);
    }

    /* JADX INFO: renamed from: n */
    public boolean m25073n() {
        return Float.isNaN(this.f32861h) && Float.isNaN(this.f32862i) && Float.isNaN(this.f32863j) && Float.isNaN(this.f32864k) && Float.isNaN(this.f32865l) && Float.isNaN(this.f32866m) && Float.isNaN(this.f32867n) && Float.isNaN(this.f32868o) && Float.isNaN(this.f32869p);
    }

    /* JADX INFO: renamed from: o */
    public StringBuilder m25074o(StringBuilder sb) {
        return m25075p(sb, false);
    }

    /* JADX INFO: renamed from: p */
    public StringBuilder m25075p(StringBuilder sb, boolean z2) {
        sb.append("{\n");
        m25060b(sb, TtmlNode.LEFT, this.f32855b);
        m25060b(sb, "top", this.f32856c);
        m25060b(sb, TtmlNode.RIGHT, this.f32857d);
        m25060b(sb, "bottom", this.f32858e);
        m25059a(sb, "pivotX", this.f32859f);
        m25059a(sb, "pivotY", this.f32860g);
        m25059a(sb, "rotationX", this.f32861h);
        m25059a(sb, "rotationY", this.f32862i);
        m25059a(sb, "rotationZ", this.f32863j);
        m25059a(sb, "translationX", this.f32864k);
        m25059a(sb, "translationY", this.f32865l);
        m25059a(sb, "translationZ", this.f32866m);
        m25059a(sb, "scaleX", this.f32867n);
        m25059a(sb, "scaleY", this.f32868o);
        m25059a(sb, "alpha", this.f32869p);
        m25060b(sb, "visibility", this.f32871r);
        m25059a(sb, "interpolatedPos", this.f32870q);
        if (this.f32854a != null) {
            for (ConstraintAnchor.Type type : ConstraintAnchor.Type.values()) {
                m25063q(sb, type);
            }
        }
        if (z2) {
            m25059a(sb, "phone_orientation", f32853v);
        }
        if (z2) {
            m25059a(sb, "phone_orientation", f32853v);
        }
        if (this.f32872s.size() != 0) {
            sb.append("custom : {\n");
            for (String str : this.f32872s.keySet()) {
                CustomVariable customVariable = (CustomVariable) this.f32872s.get(str);
                sb.append(str);
                sb.append(": ");
                switch (customVariable.m24510i()) {
                    case 900:
                        sb.append(customVariable.m24507f());
                        sb.append(",\n");
                        break;
                    case 901:
                    case 905:
                        sb.append(customVariable.m24506e());
                        sb.append(",\n");
                        break;
                    case 902:
                        sb.append("'");
                        sb.append(CustomVariable.m24503b(customVariable.m24507f()));
                        sb.append("',\n");
                        break;
                    case 903:
                        sb.append("'");
                        sb.append(customVariable.m24509h());
                        sb.append("',\n");
                        break;
                    case 904:
                        sb.append("'");
                        sb.append(customVariable.m24505d());
                        sb.append("',\n");
                        break;
                }
            }
            sb.append("}\n");
        }
        sb.append("}\n");
        return sb;
    }

    /* JADX INFO: renamed from: r */
    public void m25076r(String str, int i3, float f3) {
        if (this.f32872s.containsKey(str)) {
            ((CustomVariable) this.f32872s.get(str)).m24516o(f3);
        } else {
            this.f32872s.put(str, new CustomVariable(str, i3, f3));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m25077s(String str, int i3, int i4) {
        if (this.f32872s.containsKey(str)) {
            ((CustomVariable) this.f32872s.get(str)).m24517p(i4);
        } else {
            this.f32872s.put(str, new CustomVariable(str, i3, i4));
        }
    }

    /* JADX INFO: renamed from: t */
    public void m25078t(String str, int i3, boolean z2) {
        if (this.f32872s.containsKey(str)) {
            ((CustomVariable) this.f32872s.get(str)).m24515n(z2);
        } else {
            this.f32872s.put(str, new CustomVariable(str, i3, z2));
        }
    }

    /* JADX INFO: renamed from: u */
    void m25079u(TypedBundle typedBundle) {
        this.f32874u = typedBundle;
    }

    /* JADX INFO: renamed from: v */
    public WidgetFrame m25080v() {
        ConstraintWidget constraintWidget = this.f32854a;
        if (constraintWidget != null) {
            this.f32855b = constraintWidget.m25229G();
            this.f32856c = this.f32854a.m25255U();
            this.f32857d = this.f32854a.m25247P();
            this.f32858e = this.f32854a.m25313t();
            m25082x(this.f32854a.f33076n);
        }
        return this;
    }

    /* JADX INFO: renamed from: w */
    public WidgetFrame m25081w(ConstraintWidget constraintWidget) {
        if (constraintWidget == null) {
            return this;
        }
        this.f32854a = constraintWidget;
        m25080v();
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m25082x(WidgetFrame widgetFrame) {
        if (widgetFrame == null) {
            return;
        }
        this.f32859f = widgetFrame.f32859f;
        this.f32860g = widgetFrame.f32860g;
        this.f32861h = widgetFrame.f32861h;
        this.f32862i = widgetFrame.f32862i;
        this.f32863j = widgetFrame.f32863j;
        this.f32864k = widgetFrame.f32864k;
        this.f32865l = widgetFrame.f32865l;
        this.f32866m = widgetFrame.f32866m;
        this.f32867n = widgetFrame.f32867n;
        this.f32868o = widgetFrame.f32868o;
        this.f32869p = widgetFrame.f32869p;
        this.f32871r = widgetFrame.f32871r;
        m25079u(widgetFrame.f32874u);
        this.f32872s.clear();
        for (CustomVariable customVariable : widgetFrame.f32872s.values()) {
            this.f32872s.put(customVariable.m24508g(), customVariable.m24504c());
        }
    }

    /* JADX INFO: renamed from: y */
    public int m25083y() {
        return Math.max(0, this.f32857d - this.f32855b);
    }
}
