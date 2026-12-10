package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.AbstractC1900a;
import androidx.constraintlayout.core.motion.utils.AbstractC1902c;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class MotionWidget implements TypedValues {

    /* JADX INFO: renamed from: a */
    WidgetFrame f32282a;

    /* JADX INFO: renamed from: b */
    Motion f32283b = new Motion();

    /* JADX INFO: renamed from: c */
    PropertySet f32284c = new PropertySet();

    /* JADX INFO: renamed from: d */
    private float f32285d;

    /* JADX INFO: renamed from: e */
    float f32286e;

    public static class Motion {

        /* JADX INFO: renamed from: a */
        public String f32287a = null;

        /* JADX INFO: renamed from: b */
        public int f32288b = 0;

        /* JADX INFO: renamed from: c */
        public String f32289c = null;

        /* JADX INFO: renamed from: d */
        public int f32290d = -1;

        /* JADX INFO: renamed from: e */
        public int f32291e = 0;

        /* JADX INFO: renamed from: f */
        public float f32292f = Float.NaN;

        /* JADX INFO: renamed from: g */
        public int f32293g = -1;

        /* JADX INFO: renamed from: h */
        public float f32294h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public float f32295i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public int f32296j = -1;

        /* JADX INFO: renamed from: k */
        public String f32297k = null;

        /* JADX INFO: renamed from: l */
        public int f32298l = -3;

        /* JADX INFO: renamed from: m */
        public int f32299m = -1;
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class PropertySet {

        /* JADX INFO: renamed from: a */
        public int f32300a = 4;

        /* JADX INFO: renamed from: b */
        public int f32301b = 0;

        /* JADX INFO: renamed from: c */
        public float f32302c = 1.0f;

        /* JADX INFO: renamed from: d */
        public float f32303d = Float.NaN;
    }

    public MotionWidget(WidgetFrame widgetFrame) {
        this.f32282a = new WidgetFrame();
        this.f32282a = widgetFrame;
    }

    /* JADX INFO: renamed from: A */
    public WidgetFrame m24576A() {
        return this.f32282a;
    }

    /* JADX INFO: renamed from: B */
    public int m24577B() {
        WidgetFrame widgetFrame = this.f32282a;
        return widgetFrame.f32857d - widgetFrame.f32855b;
    }

    /* JADX INFO: renamed from: C */
    public int m24578C() {
        return this.f32282a.f32855b;
    }

    /* JADX INFO: renamed from: D */
    public int m24579D() {
        return this.f32282a.f32856c;
    }

    /* JADX INFO: renamed from: E */
    public void m24580E(int i3, int i4, int i5, int i6) {
        m24581F(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: F */
    public void m24581F(int i3, int i4, int i5, int i6) {
        if (this.f32282a == null) {
            this.f32282a = new WidgetFrame((ConstraintWidget) null);
        }
        WidgetFrame widgetFrame = this.f32282a;
        widgetFrame.f32856c = i4;
        widgetFrame.f32855b = i3;
        widgetFrame.f32857d = i5;
        widgetFrame.f32858e = i6;
    }

    /* JADX INFO: renamed from: G */
    public void m24582G(String str, int i3, float f3) {
        this.f32282a.m25076r(str, i3, f3);
    }

    /* JADX INFO: renamed from: H */
    public void m24583H(String str, int i3, int i4) {
        this.f32282a.m25077s(str, i3, i4);
    }

    /* JADX INFO: renamed from: I */
    public void m24584I(String str, int i3, boolean z2) {
        this.f32282a.m25078t(str, i3, z2);
    }

    /* JADX INFO: renamed from: J */
    public void m24585J(float f3) {
        this.f32282a.f32859f = f3;
    }

    /* JADX INFO: renamed from: K */
    public void m24586K(float f3) {
        this.f32282a.f32860g = f3;
    }

    /* JADX INFO: renamed from: L */
    public void m24587L(float f3) {
        this.f32282a.f32863j = f3;
    }

    /* JADX INFO: renamed from: M */
    public boolean m24588M(int i3, float f3) {
        switch (i3) {
            case 303:
                this.f32282a.f32869p = f3;
                return true;
            case 304:
                this.f32282a.f32864k = f3;
                return true;
            case 305:
                this.f32282a.f32865l = f3;
                return true;
            case 306:
                this.f32282a.f32866m = f3;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.f32282a.f32861h = f3;
                return true;
            case 309:
                this.f32282a.f32862i = f3;
                return true;
            case 310:
                this.f32282a.f32863j = f3;
                return true;
            case 311:
                this.f32282a.f32867n = f3;
                return true;
            case 312:
                this.f32282a.f32868o = f3;
                return true;
            case 313:
                this.f32282a.f32859f = f3;
                return true;
            case 314:
                this.f32282a.f32860g = f3;
                return true;
            case 315:
                this.f32285d = f3;
                return true;
            case 316:
                this.f32286e = f3;
                return true;
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m24589N(int i3, float f3) {
        switch (i3) {
            case 600:
                this.f32283b.f32292f = f3;
                return true;
            case IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION /* 601 */:
                this.f32283b.f32294h = f3;
                return true;
            case IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD /* 602 */:
                this.f32283b.f32295i = f3;
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m24590O(int i3, int i4) {
        switch (i3) {
            case 606:
                this.f32283b.f32288b = i4;
                return true;
            case IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT /* 607 */:
                this.f32283b.f32290d = i4;
                return true;
            case 608:
                this.f32283b.f32291e = i4;
                return true;
            case IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT /* 609 */:
                this.f32283b.f32293g = i4;
                return true;
            case 610:
                this.f32283b.f32296j = i4;
                return true;
            case IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER /* 611 */:
                this.f32283b.f32298l = i4;
                return true;
            case IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION /* 612 */:
                this.f32283b.f32299m = i4;
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m24591P(int i3, String str) {
        if (i3 == 603) {
            this.f32283b.f32289c = str;
            return true;
        }
        if (i3 != 604) {
            return false;
        }
        this.f32283b.f32297k = str;
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m24592Q(int i3) {
        this.f32284c.f32300a = i3;
    }

    /* JADX INFO: renamed from: R */
    public void m24593R(TypedValues typedValues) {
        if (this.f32282a.m25071j() != null) {
            this.f32282a.m25071j().m24734g(typedValues);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (m24588M(i3, i4)) {
            return true;
        }
        return m24590O(i3, i4);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (m24588M(i3, f3)) {
            return true;
        }
        return m24589N(i3, f3);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 != 605) {
            return m24591P(i3, str);
        }
        this.f32283b.f32287a = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        int iM24745a = AbstractC1900a.m24745a(str);
        return iM24745a != -1 ? iM24745a : AbstractC1902c.m24747a(str);
    }

    /* JADX INFO: renamed from: f */
    public MotionWidget m24594f(int i3) {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public float m24595g() {
        return this.f32282a.f32869p;
    }

    /* JADX INFO: renamed from: h */
    public int m24596h() {
        return this.f32282a.f32858e;
    }

    /* JADX INFO: renamed from: i */
    public CustomVariable m24597i(String str) {
        return this.f32282a.m25068g(str);
    }

    /* JADX INFO: renamed from: j */
    public Set m24598j() {
        return this.f32282a.m25069h();
    }

    /* JADX INFO: renamed from: k */
    public int m24599k() {
        WidgetFrame widgetFrame = this.f32282a;
        return widgetFrame.f32858e - widgetFrame.f32856c;
    }

    /* JADX INFO: renamed from: l */
    public int m24600l() {
        return this.f32282a.f32855b;
    }

    /* JADX INFO: renamed from: m */
    public MotionWidget m24601m() {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public float m24602n() {
        return this.f32282a.f32859f;
    }

    /* JADX INFO: renamed from: o */
    public float m24603o() {
        return this.f32282a.f32860g;
    }

    /* JADX INFO: renamed from: p */
    public int m24604p() {
        return this.f32282a.f32857d;
    }

    /* JADX INFO: renamed from: q */
    public float m24605q() {
        return this.f32282a.f32861h;
    }

    /* JADX INFO: renamed from: r */
    public float m24606r() {
        return this.f32282a.f32862i;
    }

    /* JADX INFO: renamed from: s */
    public float m24607s() {
        return this.f32282a.f32863j;
    }

    /* JADX INFO: renamed from: t */
    public float m24608t() {
        return this.f32282a.f32867n;
    }

    public String toString() {
        return this.f32282a.f32855b + ", " + this.f32282a.f32856c + ", " + this.f32282a.f32857d + ", " + this.f32282a.f32858e;
    }

    /* JADX INFO: renamed from: u */
    public float m24609u() {
        return this.f32282a.f32868o;
    }

    /* JADX INFO: renamed from: v */
    public int m24610v() {
        return this.f32282a.f32856c;
    }

    /* JADX INFO: renamed from: w */
    public float m24611w() {
        return this.f32282a.f32864k;
    }

    /* JADX INFO: renamed from: x */
    public float m24612x() {
        return this.f32282a.f32865l;
    }

    /* JADX INFO: renamed from: y */
    public float m24613y() {
        return this.f32282a.f32866m;
    }

    /* JADX INFO: renamed from: z */
    public int m24614z() {
        return this.f32284c.f32300a;
    }
}
