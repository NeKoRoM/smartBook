package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintSet {

    /* JADX INFO: renamed from: h */
    private static final int[] f34092h = {0, 4, 8};

    /* JADX INFO: renamed from: i */
    private static SparseIntArray f34093i = new SparseIntArray();

    /* JADX INFO: renamed from: j */
    private static SparseIntArray f34094j = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    private boolean f34095a;

    /* JADX INFO: renamed from: b */
    public String f34096b;

    /* JADX INFO: renamed from: c */
    public String f34097c = "";

    /* JADX INFO: renamed from: d */
    public int f34098d = 0;

    /* JADX INFO: renamed from: e */
    private HashMap f34099e = new HashMap();

    /* JADX INFO: renamed from: f */
    private boolean f34100f = true;

    /* JADX INFO: renamed from: g */
    private HashMap f34101g = new HashMap();

    /* JADX INFO: loaded from: classes5.dex */
    public static class Constraint {

        /* JADX INFO: renamed from: a */
        int f34102a;

        /* JADX INFO: renamed from: b */
        String f34103b;

        /* JADX INFO: renamed from: c */
        public final PropertySet f34104c = new PropertySet();

        /* JADX INFO: renamed from: d */
        public final Motion f34105d = new Motion();

        /* JADX INFO: renamed from: e */
        public final Layout f34106e = new Layout();

        /* JADX INFO: renamed from: f */
        public final Transform f34107f = new Transform();

        /* JADX INFO: renamed from: g */
        public HashMap f34108g = new HashMap();

        /* JADX INFO: renamed from: h */
        Delta f34109h;

        /* JADX INFO: loaded from: classes.dex */
        static class Delta {

            /* JADX INFO: renamed from: a */
            int[] f34110a = new int[10];

            /* JADX INFO: renamed from: b */
            int[] f34111b = new int[10];

            /* JADX INFO: renamed from: c */
            int f34112c = 0;

            /* JADX INFO: renamed from: d */
            int[] f34113d = new int[10];

            /* JADX INFO: renamed from: e */
            float[] f34114e = new float[10];

            /* JADX INFO: renamed from: f */
            int f34115f = 0;

            /* JADX INFO: renamed from: g */
            int[] f34116g = new int[5];

            /* JADX INFO: renamed from: h */
            String[] f34117h = new String[5];

            /* JADX INFO: renamed from: i */
            int f34118i = 0;

            /* JADX INFO: renamed from: j */
            int[] f34119j = new int[4];

            /* JADX INFO: renamed from: k */
            boolean[] f34120k = new boolean[4];

            /* JADX INFO: renamed from: l */
            int f34121l = 0;

            Delta() {
            }

            /* JADX INFO: renamed from: a */
            void m26194a(int i3, float f3) {
                int i4 = this.f34115f;
                int[] iArr = this.f34113d;
                if (i4 >= iArr.length) {
                    this.f34113d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f34114e;
                    this.f34114e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f34113d;
                int i5 = this.f34115f;
                iArr2[i5] = i3;
                float[] fArr2 = this.f34114e;
                this.f34115f = i5 + 1;
                fArr2[i5] = f3;
            }

            /* JADX INFO: renamed from: b */
            void m26195b(int i3, int i4) {
                int i5 = this.f34112c;
                int[] iArr = this.f34110a;
                if (i5 >= iArr.length) {
                    this.f34110a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f34111b;
                    this.f34111b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f34110a;
                int i6 = this.f34112c;
                iArr3[i6] = i3;
                int[] iArr4 = this.f34111b;
                this.f34112c = i6 + 1;
                iArr4[i6] = i4;
            }

            /* JADX INFO: renamed from: c */
            void m26196c(int i3, String str) {
                int i4 = this.f34118i;
                int[] iArr = this.f34116g;
                if (i4 >= iArr.length) {
                    this.f34116g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f34117h;
                    this.f34117h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f34116g;
                int i5 = this.f34118i;
                iArr2[i5] = i3;
                String[] strArr2 = this.f34117h;
                this.f34118i = i5 + 1;
                strArr2[i5] = str;
            }

            /* JADX INFO: renamed from: d */
            void m26197d(int i3, boolean z2) {
                int i4 = this.f34121l;
                int[] iArr = this.f34119j;
                if (i4 >= iArr.length) {
                    this.f34119j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f34120k;
                    this.f34120k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f34119j;
                int i5 = this.f34121l;
                iArr2[i5] = i3;
                boolean[] zArr2 = this.f34120k;
                this.f34121l = i5 + 1;
                zArr2[i5] = z2;
            }

            /* JADX INFO: renamed from: e */
            void m26198e(Constraint constraint) {
                for (int i3 = 0; i3 < this.f34112c; i3++) {
                    ConstraintSet.m26144Q(constraint, this.f34110a[i3], this.f34111b[i3]);
                }
                for (int i4 = 0; i4 < this.f34115f; i4++) {
                    ConstraintSet.m26143P(constraint, this.f34113d[i4], this.f34114e[i4]);
                }
                for (int i5 = 0; i5 < this.f34118i; i5++) {
                    ConstraintSet.m26145R(constraint, this.f34116g[i5], this.f34117h[i5]);
                }
                for (int i6 = 0; i6 < this.f34121l; i6++) {
                    ConstraintSet.m26146S(constraint, this.f34119j[i6], this.f34120k[i6]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m26188g(int i3, ConstraintLayout.LayoutParams layoutParams) {
            this.f34102a = i3;
            Layout layout = this.f34106e;
            layout.f34167j = layoutParams.f34025e;
            layout.f34169k = layoutParams.f34027f;
            layout.f34171l = layoutParams.f34029g;
            layout.f34173m = layoutParams.f34031h;
            layout.f34175n = layoutParams.f34033i;
            layout.f34177o = layoutParams.f34035j;
            layout.f34179p = layoutParams.f34037k;
            layout.f34181q = layoutParams.f34039l;
            layout.f34183r = layoutParams.f34041m;
            layout.f34184s = layoutParams.f34043n;
            layout.f34185t = layoutParams.f34045o;
            layout.f34186u = layoutParams.f34053s;
            layout.f34187v = layoutParams.f34055t;
            layout.f34188w = layoutParams.f34057u;
            layout.f34189x = layoutParams.f34059v;
            layout.f34190y = layoutParams.f33997G;
            layout.f34191z = layoutParams.f33998H;
            layout.f34123A = layoutParams.f33999I;
            layout.f34124B = layoutParams.f34047p;
            layout.f34125C = layoutParams.f34049q;
            layout.f34126D = layoutParams.f34051r;
            layout.f34127E = layoutParams.f34014X;
            layout.f34128F = layoutParams.f34015Y;
            layout.f34129G = layoutParams.f34016Z;
            layout.f34163h = layoutParams.f34021c;
            layout.f34159f = layoutParams.f34017a;
            layout.f34161g = layoutParams.f34019b;
            layout.f34155d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            layout.f34157e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            layout.f34130H = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            layout.f34131I = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            layout.f34132J = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            layout.f34133K = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            layout.f34136N = layoutParams.f33994D;
            layout.f34144V = layoutParams.f34003M;
            layout.f34145W = layoutParams.f34002L;
            layout.f34147Y = layoutParams.f34005O;
            layout.f34146X = layoutParams.f34004N;
            layout.f34176n0 = layoutParams.f34018a0;
            layout.f34178o0 = layoutParams.f34020b0;
            layout.f34148Z = layoutParams.f34006P;
            layout.f34150a0 = layoutParams.f34007Q;
            layout.f34152b0 = layoutParams.f34010T;
            layout.f34154c0 = layoutParams.f34011U;
            layout.f34156d0 = layoutParams.f34008R;
            layout.f34158e0 = layoutParams.f34009S;
            layout.f34160f0 = layoutParams.f34012V;
            layout.f34162g0 = layoutParams.f34013W;
            layout.f34174m0 = layoutParams.f34022c0;
            layout.f34138P = layoutParams.f34063x;
            layout.f34140R = layoutParams.f34065z;
            layout.f34137O = layoutParams.f34061w;
            layout.f34139Q = layoutParams.f34064y;
            layout.f34142T = layoutParams.f33991A;
            layout.f34141S = layoutParams.f33992B;
            layout.f34143U = layoutParams.f33993C;
            layout.f34182q0 = layoutParams.f34024d0;
            layout.f34134L = layoutParams.getMarginEnd();
            this.f34106e.f34135M = layoutParams.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m26189h(int i3, Constraints.LayoutParams layoutParams) {
            m26188g(i3, layoutParams);
            this.f34104c.f34210d = layoutParams.f34238x0;
            Transform transform = this.f34107f;
            transform.f34214b = layoutParams.f34228A0;
            transform.f34215c = layoutParams.f34229B0;
            transform.f34216d = layoutParams.f34230C0;
            transform.f34217e = layoutParams.f34231D0;
            transform.f34218f = layoutParams.f34232E0;
            transform.f34219g = layoutParams.f34233F0;
            transform.f34220h = layoutParams.f34234G0;
            transform.f34222j = layoutParams.f34235H0;
            transform.f34223k = layoutParams.f34236I0;
            transform.f34224l = layoutParams.f34237J0;
            transform.f34226n = layoutParams.f34240z0;
            transform.f34225m = layoutParams.f34239y0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public void m26190i(ConstraintHelper constraintHelper, int i3, Constraints.LayoutParams layoutParams) {
            m26189h(i3, layoutParams);
            if (constraintHelper instanceof Barrier) {
                Layout layout = this.f34106e;
                layout.f34168j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                layout.f34164h0 = barrier.getType();
                this.f34106e.f34170k0 = barrier.getReferencedIds();
                this.f34106e.f34166i0 = barrier.getMargin();
            }
        }

        /* JADX INFO: renamed from: d */
        public void m26191d(Constraint constraint) {
            Delta delta = this.f34109h;
            if (delta != null) {
                delta.m26198e(constraint);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m26192e(ConstraintLayout.LayoutParams layoutParams) {
            Layout layout = this.f34106e;
            layoutParams.f34025e = layout.f34167j;
            layoutParams.f34027f = layout.f34169k;
            layoutParams.f34029g = layout.f34171l;
            layoutParams.f34031h = layout.f34173m;
            layoutParams.f34033i = layout.f34175n;
            layoutParams.f34035j = layout.f34177o;
            layoutParams.f34037k = layout.f34179p;
            layoutParams.f34039l = layout.f34181q;
            layoutParams.f34041m = layout.f34183r;
            layoutParams.f34043n = layout.f34184s;
            layoutParams.f34045o = layout.f34185t;
            layoutParams.f34053s = layout.f34186u;
            layoutParams.f34055t = layout.f34187v;
            layoutParams.f34057u = layout.f34188w;
            layoutParams.f34059v = layout.f34189x;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = layout.f34130H;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = layout.f34131I;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = layout.f34132J;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = layout.f34133K;
            layoutParams.f33991A = layout.f34142T;
            layoutParams.f33992B = layout.f34141S;
            layoutParams.f34063x = layout.f34138P;
            layoutParams.f34065z = layout.f34140R;
            layoutParams.f33997G = layout.f34190y;
            layoutParams.f33998H = layout.f34191z;
            layoutParams.f34047p = layout.f34124B;
            layoutParams.f34049q = layout.f34125C;
            layoutParams.f34051r = layout.f34126D;
            layoutParams.f33999I = layout.f34123A;
            layoutParams.f34014X = layout.f34127E;
            layoutParams.f34015Y = layout.f34128F;
            layoutParams.f34003M = layout.f34144V;
            layoutParams.f34002L = layout.f34145W;
            layoutParams.f34005O = layout.f34147Y;
            layoutParams.f34004N = layout.f34146X;
            layoutParams.f34018a0 = layout.f34176n0;
            layoutParams.f34020b0 = layout.f34178o0;
            layoutParams.f34006P = layout.f34148Z;
            layoutParams.f34007Q = layout.f34150a0;
            layoutParams.f34010T = layout.f34152b0;
            layoutParams.f34011U = layout.f34154c0;
            layoutParams.f34008R = layout.f34156d0;
            layoutParams.f34009S = layout.f34158e0;
            layoutParams.f34012V = layout.f34160f0;
            layoutParams.f34013W = layout.f34162g0;
            layoutParams.f34016Z = layout.f34129G;
            layoutParams.f34021c = layout.f34163h;
            layoutParams.f34017a = layout.f34159f;
            layoutParams.f34019b = layout.f34161g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = layout.f34155d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = layout.f34157e;
            String str = layout.f34174m0;
            if (str != null) {
                layoutParams.f34022c0 = str;
            }
            layoutParams.f34024d0 = layout.f34182q0;
            layoutParams.setMarginStart(layout.f34135M);
            layoutParams.setMarginEnd(this.f34106e.f34134L);
            layoutParams.m26127c();
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Constraint clone() {
            Constraint constraint = new Constraint();
            constraint.f34106e.m26199a(this.f34106e);
            constraint.f34105d.m26201a(this.f34105d);
            constraint.f34104c.m26203a(this.f34104c);
            constraint.f34107f.m26205a(this.f34107f);
            constraint.f34102a = this.f34102a;
            constraint.f34109h = this.f34109h;
            return constraint;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class Layout {

        /* JADX INFO: renamed from: r0 */
        private static SparseIntArray f34122r0;

        /* JADX INFO: renamed from: d */
        public int f34155d;

        /* JADX INFO: renamed from: e */
        public int f34157e;

        /* JADX INFO: renamed from: k0 */
        public int[] f34170k0;

        /* JADX INFO: renamed from: l0 */
        public String f34172l0;

        /* JADX INFO: renamed from: m0 */
        public String f34174m0;

        /* JADX INFO: renamed from: a */
        public boolean f34149a = false;

        /* JADX INFO: renamed from: b */
        public boolean f34151b = false;

        /* JADX INFO: renamed from: c */
        public boolean f34153c = false;

        /* JADX INFO: renamed from: f */
        public int f34159f = -1;

        /* JADX INFO: renamed from: g */
        public int f34161g = -1;

        /* JADX INFO: renamed from: h */
        public float f34163h = -1.0f;

        /* JADX INFO: renamed from: i */
        public boolean f34165i = true;

        /* JADX INFO: renamed from: j */
        public int f34167j = -1;

        /* JADX INFO: renamed from: k */
        public int f34169k = -1;

        /* JADX INFO: renamed from: l */
        public int f34171l = -1;

        /* JADX INFO: renamed from: m */
        public int f34173m = -1;

        /* JADX INFO: renamed from: n */
        public int f34175n = -1;

        /* JADX INFO: renamed from: o */
        public int f34177o = -1;

        /* JADX INFO: renamed from: p */
        public int f34179p = -1;

        /* JADX INFO: renamed from: q */
        public int f34181q = -1;

        /* JADX INFO: renamed from: r */
        public int f34183r = -1;

        /* JADX INFO: renamed from: s */
        public int f34184s = -1;

        /* JADX INFO: renamed from: t */
        public int f34185t = -1;

        /* JADX INFO: renamed from: u */
        public int f34186u = -1;

        /* JADX INFO: renamed from: v */
        public int f34187v = -1;

        /* JADX INFO: renamed from: w */
        public int f34188w = -1;

        /* JADX INFO: renamed from: x */
        public int f34189x = -1;

        /* JADX INFO: renamed from: y */
        public float f34190y = 0.5f;

        /* JADX INFO: renamed from: z */
        public float f34191z = 0.5f;

        /* JADX INFO: renamed from: A */
        public String f34123A = null;

        /* JADX INFO: renamed from: B */
        public int f34124B = -1;

        /* JADX INFO: renamed from: C */
        public int f34125C = 0;

        /* JADX INFO: renamed from: D */
        public float f34126D = 0.0f;

        /* JADX INFO: renamed from: E */
        public int f34127E = -1;

        /* JADX INFO: renamed from: F */
        public int f34128F = -1;

        /* JADX INFO: renamed from: G */
        public int f34129G = -1;

        /* JADX INFO: renamed from: H */
        public int f34130H = 0;

        /* JADX INFO: renamed from: I */
        public int f34131I = 0;

        /* JADX INFO: renamed from: J */
        public int f34132J = 0;

        /* JADX INFO: renamed from: K */
        public int f34133K = 0;

        /* JADX INFO: renamed from: L */
        public int f34134L = 0;

        /* JADX INFO: renamed from: M */
        public int f34135M = 0;

        /* JADX INFO: renamed from: N */
        public int f34136N = 0;

        /* JADX INFO: renamed from: O */
        public int f34137O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f34138P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f34139Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f34140R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f34141S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f34142T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public int f34143U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V */
        public float f34144V = -1.0f;

        /* JADX INFO: renamed from: W */
        public float f34145W = -1.0f;

        /* JADX INFO: renamed from: X */
        public int f34146X = 0;

        /* JADX INFO: renamed from: Y */
        public int f34147Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f34148Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f34150a0 = 0;

        /* JADX INFO: renamed from: b0 */
        public int f34152b0 = 0;

        /* JADX INFO: renamed from: c0 */
        public int f34154c0 = 0;

        /* JADX INFO: renamed from: d0 */
        public int f34156d0 = 0;

        /* JADX INFO: renamed from: e0 */
        public int f34158e0 = 0;

        /* JADX INFO: renamed from: f0 */
        public float f34160f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public float f34162g0 = 1.0f;

        /* JADX INFO: renamed from: h0 */
        public int f34164h0 = -1;

        /* JADX INFO: renamed from: i0 */
        public int f34166i0 = 0;

        /* JADX INFO: renamed from: j0 */
        public int f34168j0 = -1;

        /* JADX INFO: renamed from: n0 */
        public boolean f34176n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f34178o0 = false;

        /* JADX INFO: renamed from: p0 */
        public boolean f34180p0 = true;

        /* JADX INFO: renamed from: q0 */
        public int f34182q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f34122r0 = sparseIntArray;
            sparseIntArray.append(R.styleable.f34475T7, 24);
            f34122r0.append(R.styleable.f34486U7, 25);
            f34122r0.append(R.styleable.f34508W7, 28);
            f34122r0.append(R.styleable.f34519X7, 29);
            f34122r0.append(R.styleable.f34577c8, 35);
            f34122r0.append(R.styleable.f34565b8, 34);
            f34122r0.append(R.styleable.f34291D7, 4);
            f34122r0.append(R.styleable.f34279C7, 3);
            f34122r0.append(R.styleable.f34255A7, 1);
            f34122r0.append(R.styleable.f34649i8, 6);
            f34122r0.append(R.styleable.f34661j8, 7);
            f34122r0.append(R.styleable.f34375K7, 17);
            f34122r0.append(R.styleable.f34387L7, 18);
            f34122r0.append(R.styleable.f34398M7, 19);
            f34122r0.append(R.styleable.f34816w7, 90);
            f34122r0.append(R.styleable.f34648i7, 26);
            f34122r0.append(R.styleable.f34530Y7, 31);
            f34122r0.append(R.styleable.f34541Z7, 32);
            f34122r0.append(R.styleable.f34363J7, 10);
            f34122r0.append(R.styleable.f34351I7, 9);
            f34122r0.append(R.styleable.f34697m8, 13);
            f34122r0.append(R.styleable.f34733p8, 16);
            f34122r0.append(R.styleable.f34709n8, 14);
            f34122r0.append(R.styleable.f34673k8, 11);
            f34122r0.append(R.styleable.f34721o8, 15);
            f34122r0.append(R.styleable.f34685l8, 12);
            f34122r0.append(R.styleable.f34613f8, 38);
            f34122r0.append(R.styleable.f34453R7, 37);
            f34122r0.append(R.styleable.f34442Q7, 39);
            f34122r0.append(R.styleable.f34601e8, 40);
            f34122r0.append(R.styleable.f34431P7, 20);
            f34122r0.append(R.styleable.f34589d8, 36);
            f34122r0.append(R.styleable.f34339H7, 5);
            f34122r0.append(R.styleable.f34464S7, 91);
            f34122r0.append(R.styleable.f34553a8, 91);
            f34122r0.append(R.styleable.f34497V7, 91);
            f34122r0.append(R.styleable.f34267B7, 91);
            f34122r0.append(R.styleable.f34852z7, 91);
            f34122r0.append(R.styleable.f34684l7, 23);
            f34122r0.append(R.styleable.f34708n7, 27);
            f34122r0.append(R.styleable.f34732p7, 30);
            f34122r0.append(R.styleable.f34744q7, 8);
            f34122r0.append(R.styleable.f34696m7, 33);
            f34122r0.append(R.styleable.f34720o7, 2);
            f34122r0.append(R.styleable.f34660j7, 22);
            f34122r0.append(R.styleable.f34672k7, 21);
            f34122r0.append(R.styleable.f34625g8, 41);
            f34122r0.append(R.styleable.f34409N7, 42);
            f34122r0.append(R.styleable.f34840y7, 41);
            f34122r0.append(R.styleable.f34828x7, 42);
            f34122r0.append(R.styleable.f34745q8, 76);
            f34122r0.append(R.styleable.f34303E7, 61);
            f34122r0.append(R.styleable.f34327G7, 62);
            f34122r0.append(R.styleable.f34315F7, 63);
            f34122r0.append(R.styleable.f34637h8, 69);
            f34122r0.append(R.styleable.f34420O7, 70);
            f34122r0.append(R.styleable.f34792u7, 71);
            f34122r0.append(R.styleable.f34768s7, 72);
            f34122r0.append(R.styleable.f34780t7, 73);
            f34122r0.append(R.styleable.f34804v7, 74);
            f34122r0.append(R.styleable.f34756r7, 75);
        }

        /* JADX INFO: renamed from: a */
        public void m26199a(Layout layout) {
            this.f34149a = layout.f34149a;
            this.f34155d = layout.f34155d;
            this.f34151b = layout.f34151b;
            this.f34157e = layout.f34157e;
            this.f34159f = layout.f34159f;
            this.f34161g = layout.f34161g;
            this.f34163h = layout.f34163h;
            this.f34165i = layout.f34165i;
            this.f34167j = layout.f34167j;
            this.f34169k = layout.f34169k;
            this.f34171l = layout.f34171l;
            this.f34173m = layout.f34173m;
            this.f34175n = layout.f34175n;
            this.f34177o = layout.f34177o;
            this.f34179p = layout.f34179p;
            this.f34181q = layout.f34181q;
            this.f34183r = layout.f34183r;
            this.f34184s = layout.f34184s;
            this.f34185t = layout.f34185t;
            this.f34186u = layout.f34186u;
            this.f34187v = layout.f34187v;
            this.f34188w = layout.f34188w;
            this.f34189x = layout.f34189x;
            this.f34190y = layout.f34190y;
            this.f34191z = layout.f34191z;
            this.f34123A = layout.f34123A;
            this.f34124B = layout.f34124B;
            this.f34125C = layout.f34125C;
            this.f34126D = layout.f34126D;
            this.f34127E = layout.f34127E;
            this.f34128F = layout.f34128F;
            this.f34129G = layout.f34129G;
            this.f34130H = layout.f34130H;
            this.f34131I = layout.f34131I;
            this.f34132J = layout.f34132J;
            this.f34133K = layout.f34133K;
            this.f34134L = layout.f34134L;
            this.f34135M = layout.f34135M;
            this.f34136N = layout.f34136N;
            this.f34137O = layout.f34137O;
            this.f34138P = layout.f34138P;
            this.f34139Q = layout.f34139Q;
            this.f34140R = layout.f34140R;
            this.f34141S = layout.f34141S;
            this.f34142T = layout.f34142T;
            this.f34143U = layout.f34143U;
            this.f34144V = layout.f34144V;
            this.f34145W = layout.f34145W;
            this.f34146X = layout.f34146X;
            this.f34147Y = layout.f34147Y;
            this.f34148Z = layout.f34148Z;
            this.f34150a0 = layout.f34150a0;
            this.f34152b0 = layout.f34152b0;
            this.f34154c0 = layout.f34154c0;
            this.f34156d0 = layout.f34156d0;
            this.f34158e0 = layout.f34158e0;
            this.f34160f0 = layout.f34160f0;
            this.f34162g0 = layout.f34162g0;
            this.f34164h0 = layout.f34164h0;
            this.f34166i0 = layout.f34166i0;
            this.f34168j0 = layout.f34168j0;
            this.f34174m0 = layout.f34174m0;
            int[] iArr = layout.f34170k0;
            if (iArr == null || layout.f34172l0 != null) {
                this.f34170k0 = null;
            } else {
                this.f34170k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f34172l0 = layout.f34172l0;
            this.f34176n0 = layout.f34176n0;
            this.f34178o0 = layout.f34178o0;
            this.f34180p0 = layout.f34180p0;
            this.f34182q0 = layout.f34182q0;
        }

        /* JADX INFO: renamed from: b */
        void m26200b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34636h7);
            this.f34151b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = f34122r0.get(index);
                switch (i4) {
                    case 1:
                        this.f34183r = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34183r);
                        break;
                    case 2:
                        this.f34133K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34133K);
                        break;
                    case 3:
                        this.f34181q = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34181q);
                        break;
                    case 4:
                        this.f34179p = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34179p);
                        break;
                    case 5:
                        this.f34123A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f34127E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34127E);
                        break;
                    case 7:
                        this.f34128F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34128F);
                        break;
                    case 8:
                        this.f34134L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34134L);
                        break;
                    case 9:
                        this.f34189x = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34189x);
                        break;
                    case 10:
                        this.f34188w = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34188w);
                        break;
                    case 11:
                        this.f34140R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34140R);
                        break;
                    case 12:
                        this.f34141S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34141S);
                        break;
                    case 13:
                        this.f34137O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34137O);
                        break;
                    case 14:
                        this.f34139Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34139Q);
                        break;
                    case 15:
                        this.f34142T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34142T);
                        break;
                    case 16:
                        this.f34138P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34138P);
                        break;
                    case 17:
                        this.f34159f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34159f);
                        break;
                    case 18:
                        this.f34161g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f34161g);
                        break;
                    case 19:
                        this.f34163h = typedArrayObtainStyledAttributes.getFloat(index, this.f34163h);
                        break;
                    case 20:
                        this.f34190y = typedArrayObtainStyledAttributes.getFloat(index, this.f34190y);
                        break;
                    case 21:
                        this.f34157e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f34157e);
                        break;
                    case 22:
                        this.f34155d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f34155d);
                        break;
                    case 23:
                        this.f34130H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34130H);
                        break;
                    case 24:
                        this.f34167j = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34167j);
                        break;
                    case 25:
                        this.f34169k = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34169k);
                        break;
                    case 26:
                        this.f34129G = typedArrayObtainStyledAttributes.getInt(index, this.f34129G);
                        break;
                    case 27:
                        this.f34131I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34131I);
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        this.f34171l = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34171l);
                        break;
                    case 29:
                        this.f34173m = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34173m);
                        break;
                    case 30:
                        this.f34135M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34135M);
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        this.f34186u = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34186u);
                        break;
                    case 32:
                        this.f34187v = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34187v);
                        break;
                    case 33:
                        this.f34132J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34132J);
                        break;
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        this.f34177o = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34177o);
                        break;
                    case C24020c9.f164483J /* 35 */:
                        this.f34175n = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34175n);
                        break;
                    case 36:
                        this.f34191z = typedArrayObtainStyledAttributes.getFloat(index, this.f34191z);
                        break;
                    case 37:
                        this.f34145W = typedArrayObtainStyledAttributes.getFloat(index, this.f34145W);
                        break;
                    case C24020c9.f164484K /* 38 */:
                        this.f34144V = typedArrayObtainStyledAttributes.getFloat(index, this.f34144V);
                        break;
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        this.f34146X = typedArrayObtainStyledAttributes.getInt(index, this.f34146X);
                        break;
                    case 40:
                        this.f34147Y = typedArrayObtainStyledAttributes.getInt(index, this.f34147Y);
                        break;
                    case 41:
                        ConstraintSet.m26138I(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        ConstraintSet.m26138I(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i4) {
                            case 61:
                                this.f34124B = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34124B);
                                break;
                            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                this.f34125C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34125C);
                                break;
                            case 63:
                                this.f34126D = typedArrayObtainStyledAttributes.getFloat(index, this.f34126D);
                                break;
                            default:
                                switch (i4) {
                                    case 69:
                                        this.f34160f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                                        this.f34162g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                        this.f34164h0 = typedArrayObtainStyledAttributes.getInt(index, this.f34164h0);
                                        break;
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                                        this.f34166i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34166i0);
                                        break;
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                        this.f34172l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f34180p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f34180p0);
                                        break;
                                    case 76:
                                        this.f34182q0 = typedArrayObtainStyledAttributes.getInt(index, this.f34182q0);
                                        break;
                                    case 77:
                                        this.f34184s = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34184s);
                                        break;
                                    case 78:
                                        this.f34185t = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34185t);
                                        break;
                                    case 79:
                                        this.f34143U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34143U);
                                        break;
                                    case 80:
                                        this.f34136N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34136N);
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                        this.f34148Z = typedArrayObtainStyledAttributes.getInt(index, this.f34148Z);
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                        this.f34150a0 = typedArrayObtainStyledAttributes.getInt(index, this.f34150a0);
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                        this.f34154c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34154c0);
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                        this.f34152b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34152b0);
                                        break;
                                    case 85:
                                        this.f34158e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34158e0);
                                        break;
                                    case 86:
                                        this.f34156d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f34156d0);
                                        break;
                                    case 87:
                                        this.f34176n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f34176n0);
                                        break;
                                    case 88:
                                        this.f34178o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f34178o0);
                                        break;
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                        this.f34174m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f34165i = typedArrayObtainStyledAttributes.getBoolean(index, this.f34165i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f34122r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f34122r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class Motion {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f34192o;

        /* JADX INFO: renamed from: a */
        public boolean f34193a = false;

        /* JADX INFO: renamed from: b */
        public int f34194b = -1;

        /* JADX INFO: renamed from: c */
        public int f34195c = 0;

        /* JADX INFO: renamed from: d */
        public String f34196d = null;

        /* JADX INFO: renamed from: e */
        public int f34197e = -1;

        /* JADX INFO: renamed from: f */
        public int f34198f = 0;

        /* JADX INFO: renamed from: g */
        public float f34199g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public int f34200h = -1;

        /* JADX INFO: renamed from: i */
        public float f34201i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f34202j = Float.NaN;

        /* JADX INFO: renamed from: k */
        public int f34203k = -1;

        /* JADX INFO: renamed from: l */
        public String f34204l = null;

        /* JADX INFO: renamed from: m */
        public int f34205m = -3;

        /* JADX INFO: renamed from: n */
        public int f34206n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f34192o = sparseIntArray;
            sparseIntArray.append(R.styleable.f34280C8, 1);
            f34192o.append(R.styleable.f34304E8, 2);
            f34192o.append(R.styleable.f34352I8, 3);
            f34192o.append(R.styleable.f34268B8, 4);
            f34192o.append(R.styleable.f34256A8, 5);
            f34192o.append(R.styleable.f34853z8, 6);
            f34192o.append(R.styleable.f34292D8, 7);
            f34192o.append(R.styleable.f34340H8, 8);
            f34192o.append(R.styleable.f34328G8, 9);
            f34192o.append(R.styleable.f34316F8, 10);
        }

        /* JADX INFO: renamed from: a */
        public void m26201a(Motion motion) {
            this.f34193a = motion.f34193a;
            this.f34194b = motion.f34194b;
            this.f34196d = motion.f34196d;
            this.f34197e = motion.f34197e;
            this.f34198f = motion.f34198f;
            this.f34201i = motion.f34201i;
            this.f34199g = motion.f34199g;
            this.f34200h = motion.f34200h;
        }

        /* JADX INFO: renamed from: b */
        void m26202b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34841y8);
            this.f34193a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f34192o.get(index)) {
                    case 1:
                        this.f34201i = typedArrayObtainStyledAttributes.getFloat(index, this.f34201i);
                        break;
                    case 2:
                        this.f34197e = typedArrayObtainStyledAttributes.getInt(index, this.f34197e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f34196d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f34196d = Easing.f32421c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f34198f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f34194b = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34194b);
                        break;
                    case 6:
                        this.f34195c = typedArrayObtainStyledAttributes.getInteger(index, this.f34195c);
                        break;
                    case 7:
                        this.f34199g = typedArrayObtainStyledAttributes.getFloat(index, this.f34199g);
                        break;
                    case 8:
                        this.f34203k = typedArrayObtainStyledAttributes.getInteger(index, this.f34203k);
                        break;
                    case 9:
                        this.f34202j = typedArrayObtainStyledAttributes.getFloat(index, this.f34202j);
                        break;
                    case 10:
                        int i4 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i4 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f34206n = resourceId;
                            if (resourceId != -1) {
                                this.f34205m = -2;
                            }
                        } else if (i4 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f34204l = string;
                            if (string.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) > 0) {
                                this.f34206n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f34205m = -2;
                            } else {
                                this.f34205m = -1;
                            }
                        } else {
                            this.f34205m = typedArrayObtainStyledAttributes.getInteger(index, this.f34206n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class PropertySet {

        /* JADX INFO: renamed from: a */
        public boolean f34207a = false;

        /* JADX INFO: renamed from: b */
        public int f34208b = 0;

        /* JADX INFO: renamed from: c */
        public int f34209c = 0;

        /* JADX INFO: renamed from: d */
        public float f34210d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f34211e = Float.NaN;

        /* JADX INFO: renamed from: a */
        public void m26203a(PropertySet propertySet) {
            this.f34207a = propertySet.f34207a;
            this.f34208b = propertySet.f34208b;
            this.f34210d = propertySet.f34210d;
            this.f34211e = propertySet.f34211e;
            this.f34209c = propertySet.f34209c;
        }

        /* JADX INFO: renamed from: b */
        void m26204b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34770s9);
            this.f34207a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34794u9) {
                    this.f34210d = typedArrayObtainStyledAttributes.getFloat(index, this.f34210d);
                } else if (index == R.styleable.f34782t9) {
                    this.f34208b = typedArrayObtainStyledAttributes.getInt(index, this.f34208b);
                    this.f34208b = ConstraintSet.f34092h[this.f34208b];
                } else if (index == R.styleable.f34818w9) {
                    this.f34209c = typedArrayObtainStyledAttributes.getInt(index, this.f34209c);
                } else if (index == R.styleable.f34806v9) {
                    this.f34211e = typedArrayObtainStyledAttributes.getFloat(index, this.f34211e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Transform {

        /* JADX INFO: renamed from: o */
        private static SparseIntArray f34212o;

        /* JADX INFO: renamed from: a */
        public boolean f34213a = false;

        /* JADX INFO: renamed from: b */
        public float f34214b = 0.0f;

        /* JADX INFO: renamed from: c */
        public float f34215c = 0.0f;

        /* JADX INFO: renamed from: d */
        public float f34216d = 0.0f;

        /* JADX INFO: renamed from: e */
        public float f34217e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f34218f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f34219g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public float f34220h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public int f34221i = -1;

        /* JADX INFO: renamed from: j */
        public float f34222j = 0.0f;

        /* JADX INFO: renamed from: k */
        public float f34223k = 0.0f;

        /* JADX INFO: renamed from: l */
        public float f34224l = 0.0f;

        /* JADX INFO: renamed from: m */
        public boolean f34225m = false;

        /* JADX INFO: renamed from: n */
        public float f34226n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f34212o = sparseIntArray;
            sparseIntArray.append(R.styleable.f34466S9, 1);
            f34212o.append(R.styleable.f34477T9, 2);
            f34212o.append(R.styleable.f34488U9, 3);
            f34212o.append(R.styleable.f34444Q9, 4);
            f34212o.append(R.styleable.f34455R9, 5);
            f34212o.append(R.styleable.f34400M9, 6);
            f34212o.append(R.styleable.f34411N9, 7);
            f34212o.append(R.styleable.f34422O9, 8);
            f34212o.append(R.styleable.f34433P9, 9);
            f34212o.append(R.styleable.f34499V9, 10);
            f34212o.append(R.styleable.f34510W9, 11);
            f34212o.append(R.styleable.f34521X9, 12);
        }

        /* JADX INFO: renamed from: a */
        public void m26205a(Transform transform) {
            this.f34213a = transform.f34213a;
            this.f34214b = transform.f34214b;
            this.f34215c = transform.f34215c;
            this.f34216d = transform.f34216d;
            this.f34217e = transform.f34217e;
            this.f34218f = transform.f34218f;
            this.f34219g = transform.f34219g;
            this.f34220h = transform.f34220h;
            this.f34221i = transform.f34221i;
            this.f34222j = transform.f34222j;
            this.f34223k = transform.f34223k;
            this.f34224l = transform.f34224l;
            this.f34225m = transform.f34225m;
            this.f34226n = transform.f34226n;
        }

        /* JADX INFO: renamed from: b */
        void m26206b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34389L9);
            this.f34213a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f34212o.get(index)) {
                    case 1:
                        this.f34214b = typedArrayObtainStyledAttributes.getFloat(index, this.f34214b);
                        break;
                    case 2:
                        this.f34215c = typedArrayObtainStyledAttributes.getFloat(index, this.f34215c);
                        break;
                    case 3:
                        this.f34216d = typedArrayObtainStyledAttributes.getFloat(index, this.f34216d);
                        break;
                    case 4:
                        this.f34217e = typedArrayObtainStyledAttributes.getFloat(index, this.f34217e);
                        break;
                    case 5:
                        this.f34218f = typedArrayObtainStyledAttributes.getFloat(index, this.f34218f);
                        break;
                    case 6:
                        this.f34219g = typedArrayObtainStyledAttributes.getDimension(index, this.f34219g);
                        break;
                    case 7:
                        this.f34220h = typedArrayObtainStyledAttributes.getDimension(index, this.f34220h);
                        break;
                    case 8:
                        this.f34222j = typedArrayObtainStyledAttributes.getDimension(index, this.f34222j);
                        break;
                    case 9:
                        this.f34223k = typedArrayObtainStyledAttributes.getDimension(index, this.f34223k);
                        break;
                    case 10:
                        this.f34224l = typedArrayObtainStyledAttributes.getDimension(index, this.f34224l);
                        break;
                    case 11:
                        this.f34225m = true;
                        this.f34226n = typedArrayObtainStyledAttributes.getDimension(index, this.f34226n);
                        break;
                    case 12:
                        this.f34221i = ConstraintSet.m26137H(typedArrayObtainStyledAttributes, index, this.f34221i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class WriteJsonEngine {
    }

    /* JADX INFO: loaded from: classes3.dex */
    class WriteXmlEngine {
    }

    static {
        f34093i.append(R.styleable.f34248A0, 25);
        f34093i.append(R.styleable.f34260B0, 26);
        f34093i.append(R.styleable.f34284D0, 29);
        f34093i.append(R.styleable.f34296E0, 30);
        f34093i.append(R.styleable.f34368K0, 36);
        f34093i.append(R.styleable.f34356J0, 35);
        f34093i.append(R.styleable.f34629h0, 4);
        f34093i.append(R.styleable.f34617g0, 3);
        f34093i.append(R.styleable.f34569c0, 1);
        f34093i.append(R.styleable.f34593e0, 91);
        f34093i.append(R.styleable.f34581d0, 92);
        f34093i.append(R.styleable.f34468T0, 6);
        f34093i.append(R.styleable.f34479U0, 7);
        f34093i.append(R.styleable.f34713o0, 17);
        f34093i.append(R.styleable.f34725p0, 18);
        f34093i.append(R.styleable.f34737q0, 19);
        f34093i.append(R.styleable.f34522Y, 99);
        f34093i.append(R.styleable.f34784u, 27);
        f34093i.append(R.styleable.f34308F0, 32);
        f34093i.append(R.styleable.f34320G0, 33);
        f34093i.append(R.styleable.f34701n0, 10);
        f34093i.append(R.styleable.f34689m0, 9);
        f34093i.append(R.styleable.f34512X0, 13);
        f34093i.append(R.styleable.f34546a1, 16);
        f34093i.append(R.styleable.f34523Y0, 14);
        f34093i.append(R.styleable.f34490V0, 11);
        f34093i.append(R.styleable.f34534Z0, 15);
        f34093i.append(R.styleable.f34501W0, 12);
        f34093i.append(R.styleable.f34402N0, 40);
        f34093i.append(R.styleable.f34833y0, 39);
        f34093i.append(R.styleable.f34821x0, 41);
        f34093i.append(R.styleable.f34391M0, 42);
        f34093i.append(R.styleable.f34809w0, 20);
        f34093i.append(R.styleable.f34380L0, 37);
        f34093i.append(R.styleable.f34677l0, 5);
        f34093i.append(R.styleable.f34845z0, 87);
        f34093i.append(R.styleable.f34344I0, 87);
        f34093i.append(R.styleable.f34272C0, 87);
        f34093i.append(R.styleable.f34605f0, 87);
        f34093i.append(R.styleable.f34557b0, 87);
        f34093i.append(R.styleable.f34844z, 24);
        f34093i.append(R.styleable.f34259B, 28);
        f34093i.append(R.styleable.f34401N, 31);
        f34093i.append(R.styleable.f34412O, 8);
        f34093i.append(R.styleable.f34247A, 34);
        f34093i.append(R.styleable.f34271C, 2);
        f34093i.append(R.styleable.f34820x, 23);
        f34093i.append(R.styleable.f34832y, 21);
        f34093i.append(R.styleable.f34413O0, 95);
        f34093i.append(R.styleable.f34749r0, 96);
        f34093i.append(R.styleable.f34808w, 22);
        f34093i.append(R.styleable.f34283D, 43);
        f34093i.append(R.styleable.f34434Q, 44);
        f34093i.append(R.styleable.f34379L, 45);
        f34093i.append(R.styleable.f34390M, 46);
        f34093i.append(R.styleable.f34367K, 60);
        f34093i.append(R.styleable.f34343I, 47);
        f34093i.append(R.styleable.f34355J, 48);
        f34093i.append(R.styleable.f34295E, 49);
        f34093i.append(R.styleable.f34307F, 50);
        f34093i.append(R.styleable.f34319G, 51);
        f34093i.append(R.styleable.f34331H, 52);
        f34093i.append(R.styleable.f34423P, 53);
        f34093i.append(R.styleable.f34424P0, 54);
        f34093i.append(R.styleable.f34761s0, 55);
        f34093i.append(R.styleable.f34435Q0, 56);
        f34093i.append(R.styleable.f34773t0, 57);
        f34093i.append(R.styleable.f34446R0, 58);
        f34093i.append(R.styleable.f34785u0, 59);
        f34093i.append(R.styleable.f34641i0, 61);
        f34093i.append(R.styleable.f34665k0, 62);
        f34093i.append(R.styleable.f34653j0, 63);
        f34093i.append(R.styleable.f34445R, 64);
        f34093i.append(R.styleable.f34666k1, 65);
        f34093i.append(R.styleable.f34511X, 66);
        f34093i.append(R.styleable.f34678l1, 67);
        f34093i.append(R.styleable.f34582d1, 79);
        f34093i.append(R.styleable.f34796v, 38);
        f34093i.append(R.styleable.f34570c1, 68);
        f34093i.append(R.styleable.f34457S0, 69);
        f34093i.append(R.styleable.f34797v0, 70);
        f34093i.append(R.styleable.f34558b1, 97);
        f34093i.append(R.styleable.f34489V, 71);
        f34093i.append(R.styleable.f34467T, 72);
        f34093i.append(R.styleable.f34478U, 73);
        f34093i.append(R.styleable.f34500W, 74);
        f34093i.append(R.styleable.f34456S, 75);
        f34093i.append(R.styleable.f34594e1, 76);
        f34093i.append(R.styleable.f34332H0, 77);
        f34093i.append(R.styleable.f34690m1, 78);
        f34093i.append(R.styleable.f34545a0, 80);
        f34093i.append(R.styleable.f34533Z, 81);
        f34093i.append(R.styleable.f34606f1, 82);
        f34093i.append(R.styleable.f34654j1, 83);
        f34093i.append(R.styleable.f34642i1, 84);
        f34093i.append(R.styleable.f34630h1, 85);
        f34093i.append(R.styleable.f34618g1, 86);
        f34094j.append(R.styleable.f34801v4, 6);
        f34094j.append(R.styleable.f34801v4, 7);
        f34094j.append(R.styleable.f34740q3, 27);
        f34094j.append(R.styleable.f34837y4, 13);
        f34094j.append(R.styleable.f34264B4, 16);
        f34094j.append(R.styleable.f34849z4, 14);
        f34094j.append(R.styleable.f34813w4, 11);
        f34094j.append(R.styleable.f34252A4, 15);
        f34094j.append(R.styleable.f34825x4, 12);
        f34094j.append(R.styleable.f34729p4, 40);
        f34094j.append(R.styleable.f34645i4, 39);
        f34094j.append(R.styleable.f34633h4, 41);
        f34094j.append(R.styleable.f34717o4, 42);
        f34094j.append(R.styleable.f34621g4, 20);
        f34094j.append(R.styleable.f34705n4, 37);
        f34094j.append(R.styleable.f34549a4, 5);
        f34094j.append(R.styleable.f34657j4, 87);
        f34094j.append(R.styleable.f34693m4, 87);
        f34094j.append(R.styleable.f34669k4, 87);
        f34094j.append(R.styleable.f34515X3, 87);
        f34094j.append(R.styleable.f34504W3, 87);
        f34094j.append(R.styleable.f34800v3, 24);
        f34094j.append(R.styleable.f34824x3, 28);
        f34094j.append(R.styleable.f34359J3, 31);
        f34094j.append(R.styleable.f34371K3, 8);
        f34094j.append(R.styleable.f34812w3, 34);
        f34094j.append(R.styleable.f34836y3, 2);
        f34094j.append(R.styleable.f34776t3, 23);
        f34094j.append(R.styleable.f34788u3, 21);
        f34094j.append(R.styleable.f34741q4, 95);
        f34094j.append(R.styleable.f34561b4, 96);
        f34094j.append(R.styleable.f34764s3, 22);
        f34094j.append(R.styleable.f34848z3, 43);
        f34094j.append(R.styleable.f34394M3, 44);
        f34094j.append(R.styleable.f34335H3, 45);
        f34094j.append(R.styleable.f34347I3, 46);
        f34094j.append(R.styleable.f34323G3, 60);
        f34094j.append(R.styleable.f34299E3, 47);
        f34094j.append(R.styleable.f34311F3, 48);
        f34094j.append(R.styleable.f34251A3, 49);
        f34094j.append(R.styleable.f34263B3, 50);
        f34094j.append(R.styleable.f34275C3, 51);
        f34094j.append(R.styleable.f34287D3, 52);
        f34094j.append(R.styleable.f34383L3, 53);
        f34094j.append(R.styleable.f34753r4, 54);
        f34094j.append(R.styleable.f34573c4, 55);
        f34094j.append(R.styleable.f34765s4, 56);
        f34094j.append(R.styleable.f34585d4, 57);
        f34094j.append(R.styleable.f34777t4, 58);
        f34094j.append(R.styleable.f34597e4, 59);
        f34094j.append(R.styleable.f34537Z3, 62);
        f34094j.append(R.styleable.f34526Y3, 63);
        f34094j.append(R.styleable.f34405N3, 64);
        f34094j.append(R.styleable.f34395M4, 65);
        f34094j.append(R.styleable.f34471T3, 66);
        f34094j.append(R.styleable.f34406N4, 67);
        f34094j.append(R.styleable.f34300E4, 79);
        f34094j.append(R.styleable.f34752r3, 38);
        f34094j.append(R.styleable.f34312F4, 98);
        f34094j.append(R.styleable.f34288D4, 68);
        f34094j.append(R.styleable.f34789u4, 69);
        f34094j.append(R.styleable.f34609f4, 70);
        f34094j.append(R.styleable.f34449R3, 71);
        f34094j.append(R.styleable.f34427P3, 72);
        f34094j.append(R.styleable.f34438Q3, 73);
        f34094j.append(R.styleable.f34460S3, 74);
        f34094j.append(R.styleable.f34416O3, 75);
        f34094j.append(R.styleable.f34324G4, 76);
        f34094j.append(R.styleable.f34681l4, 77);
        f34094j.append(R.styleable.f34417O4, 78);
        f34094j.append(R.styleable.f34493V3, 80);
        f34094j.append(R.styleable.f34482U3, 81);
        f34094j.append(R.styleable.f34336H4, 82);
        f34094j.append(R.styleable.f34384L4, 83);
        f34094j.append(R.styleable.f34372K4, 84);
        f34094j.append(R.styleable.f34360J4, 85);
        f34094j.append(R.styleable.f34348I4, 86);
        f34094j.append(R.styleable.f34276C4, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static int m26137H(TypedArray typedArray, int i3, int i4) {
        int resourceId = typedArray.getResourceId(i3, i4);
        return resourceId == -1 ? typedArray.getInt(i3, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x003f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: I */
    static void m26138I(Object obj, TypedArray typedArray, int i3, int i4) {
        int dimensionPixelSize;
        boolean z2;
        Constraint.Delta delta;
        Layout layout;
        ConstraintLayout.LayoutParams layoutParams;
        if (obj == null) {
            return;
        }
        int i5 = typedArray.peekValue(i3).type;
        if (i5 == 3) {
            m26139J(obj, typedArray.getString(i3), i4);
            return;
        }
        int i6 = 0;
        if (i5 != 5) {
            dimensionPixelSize = typedArray.getInt(i3, 0);
            if (dimensionPixelSize != -4) {
                if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                }
                z2 = false;
            } else {
                z2 = true;
                i6 = -2;
            }
            if (obj instanceof ConstraintLayout.LayoutParams) {
                layoutParams = (ConstraintLayout.LayoutParams) obj;
                if (i4 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i6;
                    layoutParams.f34018a0 = z2;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = i6;
                    layoutParams.f34020b0 = z2;
                    return;
                }
            }
            if (obj instanceof Layout) {
                layout = (Layout) obj;
                if (i4 == 0) {
                    layout.f34155d = i6;
                    layout.f34176n0 = z2;
                    return;
                } else {
                    layout.f34157e = i6;
                    layout.f34178o0 = z2;
                    return;
                }
            }
            if (obj instanceof Constraint.Delta) {
                delta = (Constraint.Delta) obj;
                if (i4 == 0) {
                    delta.m26195b(23, i6);
                    delta.m26197d(80, z2);
                } else {
                    delta.m26195b(21, i6);
                    delta.m26197d(81, z2);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i3, 0);
        i6 = dimensionPixelSize;
        z2 = false;
        if (obj instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) obj;
            if (i4 == 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i6;
                layoutParams.f34018a0 = z2;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = i6;
                layoutParams.f34020b0 = z2;
                return;
            }
        }
        if (obj instanceof Layout) {
            layout = (Layout) obj;
            if (i4 == 0) {
                layout.f34155d = i6;
                layout.f34176n0 = z2;
                return;
            } else {
                layout.f34157e = i6;
                layout.f34178o0 = z2;
                return;
            }
        }
        if (obj instanceof Constraint.Delta) {
            delta = (Constraint.Delta) obj;
            if (i4 == 0) {
                delta.m26195b(23, i6);
                delta.m26197d(80, z2);
            } else {
                delta.m26195b(21, i6);
                delta.m26197d(81, z2);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    static void m26139J(Object obj, String str, int i3) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    m26140K(layoutParams, strTrim2);
                    return;
                }
                if (obj instanceof Layout) {
                    ((Layout) obj).f34123A = strTrim2;
                    return;
                } else {
                    if (obj instanceof Constraint.Delta) {
                        ((Constraint.Delta) obj).m26196c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f3 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.f34002L = f3;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.f34003M = f3;
                        }
                    } else if (obj instanceof Layout) {
                        Layout layout = (Layout) obj;
                        if (i3 == 0) {
                            layout.f34155d = 0;
                            layout.f34145W = f3;
                        } else {
                            layout.f34157e = 0;
                            layout.f34144V = f3;
                        }
                    } else if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta = (Constraint.Delta) obj;
                        if (i3 == 0) {
                            delta.m26195b(23, 0);
                            delta.m26194a(39, f3);
                        } else {
                            delta.m26195b(21, 0);
                            delta.m26194a(40, f3);
                        }
                    }
                } else {
                    if (!"parent".equalsIgnoreCase(strTrim)) {
                        return;
                    }
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.f34012V = fMax;
                            layoutParams3.f34006P = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.f34013W = fMax;
                            layoutParams3.f34007Q = 2;
                        }
                    } else if (obj instanceof Layout) {
                        Layout layout2 = (Layout) obj;
                        if (i3 == 0) {
                            layout2.f34155d = 0;
                            layout2.f34160f0 = fMax;
                            layout2.f34148Z = 2;
                        } else {
                            layout2.f34157e = 0;
                            layout2.f34162g0 = fMax;
                            layout2.f34150a0 = 2;
                        }
                    } else if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta2 = (Constraint.Delta) obj;
                        if (i3 == 0) {
                            delta2.m26195b(23, 0);
                            delta2.m26195b(54, 2);
                        } else {
                            delta2.m26195b(21, 0);
                            delta2.m26195b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: K */
    static void m26140K(ConstraintLayout.LayoutParams layoutParams, String str) {
        float fAbs = Float.NaN;
        int i3 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i4 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i3 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i3 = 1;
                }
                i4 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i4);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i4, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f3 = Float.parseFloat(strSubstring3);
                        float f4 = Float.parseFloat(strSubstring4);
                        if (f3 > 0.0f && f4 > 0.0f) {
                            fAbs = i3 == 1 ? Math.abs(f4 / f3) : Math.abs(f3 / f4);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.f33999I = str;
        layoutParams.f34000J = fAbs;
        layoutParams.f34001K = i3;
    }

    /* JADX INFO: renamed from: L */
    private void m26141L(Context context, Constraint constraint, TypedArray typedArray, boolean z2) {
        if (z2) {
            m26142M(context, constraint, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            if (index != R.styleable.f34796v && R.styleable.f34401N != index && R.styleable.f34412O != index) {
                constraint.f34105d.f34193a = true;
                constraint.f34106e.f34151b = true;
                constraint.f34104c.f34207a = true;
                constraint.f34107f.f34213a = true;
            }
            switch (f34093i.get(index)) {
                case 1:
                    Layout layout = constraint.f34106e;
                    layout.f34183r = m26137H(typedArray, index, layout.f34183r);
                    break;
                case 2:
                    Layout layout2 = constraint.f34106e;
                    layout2.f34133K = typedArray.getDimensionPixelSize(index, layout2.f34133K);
                    break;
                case 3:
                    Layout layout3 = constraint.f34106e;
                    layout3.f34181q = m26137H(typedArray, index, layout3.f34181q);
                    break;
                case 4:
                    Layout layout4 = constraint.f34106e;
                    layout4.f34179p = m26137H(typedArray, index, layout4.f34179p);
                    break;
                case 5:
                    constraint.f34106e.f34123A = typedArray.getString(index);
                    break;
                case 6:
                    Layout layout5 = constraint.f34106e;
                    layout5.f34127E = typedArray.getDimensionPixelOffset(index, layout5.f34127E);
                    break;
                case 7:
                    Layout layout6 = constraint.f34106e;
                    layout6.f34128F = typedArray.getDimensionPixelOffset(index, layout6.f34128F);
                    break;
                case 8:
                    Layout layout7 = constraint.f34106e;
                    layout7.f34134L = typedArray.getDimensionPixelSize(index, layout7.f34134L);
                    break;
                case 9:
                    Layout layout8 = constraint.f34106e;
                    layout8.f34189x = m26137H(typedArray, index, layout8.f34189x);
                    break;
                case 10:
                    Layout layout9 = constraint.f34106e;
                    layout9.f34188w = m26137H(typedArray, index, layout9.f34188w);
                    break;
                case 11:
                    Layout layout10 = constraint.f34106e;
                    layout10.f34140R = typedArray.getDimensionPixelSize(index, layout10.f34140R);
                    break;
                case 12:
                    Layout layout11 = constraint.f34106e;
                    layout11.f34141S = typedArray.getDimensionPixelSize(index, layout11.f34141S);
                    break;
                case 13:
                    Layout layout12 = constraint.f34106e;
                    layout12.f34137O = typedArray.getDimensionPixelSize(index, layout12.f34137O);
                    break;
                case 14:
                    Layout layout13 = constraint.f34106e;
                    layout13.f34139Q = typedArray.getDimensionPixelSize(index, layout13.f34139Q);
                    break;
                case 15:
                    Layout layout14 = constraint.f34106e;
                    layout14.f34142T = typedArray.getDimensionPixelSize(index, layout14.f34142T);
                    break;
                case 16:
                    Layout layout15 = constraint.f34106e;
                    layout15.f34138P = typedArray.getDimensionPixelSize(index, layout15.f34138P);
                    break;
                case 17:
                    Layout layout16 = constraint.f34106e;
                    layout16.f34159f = typedArray.getDimensionPixelOffset(index, layout16.f34159f);
                    break;
                case 18:
                    Layout layout17 = constraint.f34106e;
                    layout17.f34161g = typedArray.getDimensionPixelOffset(index, layout17.f34161g);
                    break;
                case 19:
                    Layout layout18 = constraint.f34106e;
                    layout18.f34163h = typedArray.getFloat(index, layout18.f34163h);
                    break;
                case 20:
                    Layout layout19 = constraint.f34106e;
                    layout19.f34190y = typedArray.getFloat(index, layout19.f34190y);
                    break;
                case 21:
                    Layout layout20 = constraint.f34106e;
                    layout20.f34157e = typedArray.getLayoutDimension(index, layout20.f34157e);
                    break;
                case 22:
                    PropertySet propertySet = constraint.f34104c;
                    propertySet.f34208b = typedArray.getInt(index, propertySet.f34208b);
                    PropertySet propertySet2 = constraint.f34104c;
                    propertySet2.f34208b = f34092h[propertySet2.f34208b];
                    break;
                case 23:
                    Layout layout21 = constraint.f34106e;
                    layout21.f34155d = typedArray.getLayoutDimension(index, layout21.f34155d);
                    break;
                case 24:
                    Layout layout22 = constraint.f34106e;
                    layout22.f34130H = typedArray.getDimensionPixelSize(index, layout22.f34130H);
                    break;
                case 25:
                    Layout layout23 = constraint.f34106e;
                    layout23.f34167j = m26137H(typedArray, index, layout23.f34167j);
                    break;
                case 26:
                    Layout layout24 = constraint.f34106e;
                    layout24.f34169k = m26137H(typedArray, index, layout24.f34169k);
                    break;
                case 27:
                    Layout layout25 = constraint.f34106e;
                    layout25.f34129G = typedArray.getInt(index, layout25.f34129G);
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    Layout layout26 = constraint.f34106e;
                    layout26.f34131I = typedArray.getDimensionPixelSize(index, layout26.f34131I);
                    break;
                case 29:
                    Layout layout27 = constraint.f34106e;
                    layout27.f34171l = m26137H(typedArray, index, layout27.f34171l);
                    break;
                case 30:
                    Layout layout28 = constraint.f34106e;
                    layout28.f34173m = m26137H(typedArray, index, layout28.f34173m);
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    Layout layout29 = constraint.f34106e;
                    layout29.f34135M = typedArray.getDimensionPixelSize(index, layout29.f34135M);
                    break;
                case 32:
                    Layout layout30 = constraint.f34106e;
                    layout30.f34186u = m26137H(typedArray, index, layout30.f34186u);
                    break;
                case 33:
                    Layout layout31 = constraint.f34106e;
                    layout31.f34187v = m26137H(typedArray, index, layout31.f34187v);
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    Layout layout32 = constraint.f34106e;
                    layout32.f34132J = typedArray.getDimensionPixelSize(index, layout32.f34132J);
                    break;
                case C24020c9.f164483J /* 35 */:
                    Layout layout33 = constraint.f34106e;
                    layout33.f34177o = m26137H(typedArray, index, layout33.f34177o);
                    break;
                case 36:
                    Layout layout34 = constraint.f34106e;
                    layout34.f34175n = m26137H(typedArray, index, layout34.f34175n);
                    break;
                case 37:
                    Layout layout35 = constraint.f34106e;
                    layout35.f34191z = typedArray.getFloat(index, layout35.f34191z);
                    break;
                case C24020c9.f164484K /* 38 */:
                    constraint.f34102a = typedArray.getResourceId(index, constraint.f34102a);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    Layout layout36 = constraint.f34106e;
                    layout36.f34145W = typedArray.getFloat(index, layout36.f34145W);
                    break;
                case 40:
                    Layout layout37 = constraint.f34106e;
                    layout37.f34144V = typedArray.getFloat(index, layout37.f34144V);
                    break;
                case 41:
                    Layout layout38 = constraint.f34106e;
                    layout38.f34146X = typedArray.getInt(index, layout38.f34146X);
                    break;
                case 42:
                    Layout layout39 = constraint.f34106e;
                    layout39.f34147Y = typedArray.getInt(index, layout39.f34147Y);
                    break;
                case 43:
                    PropertySet propertySet3 = constraint.f34104c;
                    propertySet3.f34210d = typedArray.getFloat(index, propertySet3.f34210d);
                    break;
                case 44:
                    Transform transform = constraint.f34107f;
                    transform.f34225m = true;
                    transform.f34226n = typedArray.getDimension(index, transform.f34226n);
                    break;
                case 45:
                    Transform transform2 = constraint.f34107f;
                    transform2.f34215c = typedArray.getFloat(index, transform2.f34215c);
                    break;
                case 46:
                    Transform transform3 = constraint.f34107f;
                    transform3.f34216d = typedArray.getFloat(index, transform3.f34216d);
                    break;
                case 47:
                    Transform transform4 = constraint.f34107f;
                    transform4.f34217e = typedArray.getFloat(index, transform4.f34217e);
                    break;
                case 48:
                    Transform transform5 = constraint.f34107f;
                    transform5.f34218f = typedArray.getFloat(index, transform5.f34218f);
                    break;
                case 49:
                    Transform transform6 = constraint.f34107f;
                    transform6.f34219g = typedArray.getDimension(index, transform6.f34219g);
                    break;
                case 50:
                    Transform transform7 = constraint.f34107f;
                    transform7.f34220h = typedArray.getDimension(index, transform7.f34220h);
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    Transform transform8 = constraint.f34107f;
                    transform8.f34222j = typedArray.getDimension(index, transform8.f34222j);
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    Transform transform9 = constraint.f34107f;
                    transform9.f34223k = typedArray.getDimension(index, transform9.f34223k);
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    Transform transform10 = constraint.f34107f;
                    transform10.f34224l = typedArray.getDimension(index, transform10.f34224l);
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    Layout layout40 = constraint.f34106e;
                    layout40.f34148Z = typedArray.getInt(index, layout40.f34148Z);
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    Layout layout41 = constraint.f34106e;
                    layout41.f34150a0 = typedArray.getInt(index, layout41.f34150a0);
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    Layout layout42 = constraint.f34106e;
                    layout42.f34152b0 = typedArray.getDimensionPixelSize(index, layout42.f34152b0);
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    Layout layout43 = constraint.f34106e;
                    layout43.f34154c0 = typedArray.getDimensionPixelSize(index, layout43.f34154c0);
                    break;
                case 58:
                    Layout layout44 = constraint.f34106e;
                    layout44.f34156d0 = typedArray.getDimensionPixelSize(index, layout44.f34156d0);
                    break;
                case 59:
                    Layout layout45 = constraint.f34106e;
                    layout45.f34158e0 = typedArray.getDimensionPixelSize(index, layout45.f34158e0);
                    break;
                case C13864o6.f102389f /* 60 */:
                    Transform transform11 = constraint.f34107f;
                    transform11.f34214b = typedArray.getFloat(index, transform11.f34214b);
                    break;
                case 61:
                    Layout layout46 = constraint.f34106e;
                    layout46.f34124B = m26137H(typedArray, index, layout46.f34124B);
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    Layout layout47 = constraint.f34106e;
                    layout47.f34125C = typedArray.getDimensionPixelSize(index, layout47.f34125C);
                    break;
                case 63:
                    Layout layout48 = constraint.f34106e;
                    layout48.f34126D = typedArray.getFloat(index, layout48.f34126D);
                    break;
                case 64:
                    Motion motion = constraint.f34105d;
                    motion.f34194b = m26137H(typedArray, index, motion.f34194b);
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        constraint.f34105d.f34196d = typedArray.getString(index);
                    } else {
                        constraint.f34105d.f34196d = Easing.f32421c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    constraint.f34105d.f34198f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    Motion motion2 = constraint.f34105d;
                    motion2.f34201i = typedArray.getFloat(index, motion2.f34201i);
                    break;
                case 68:
                    PropertySet propertySet4 = constraint.f34104c;
                    propertySet4.f34211e = typedArray.getFloat(index, propertySet4.f34211e);
                    break;
                case 69:
                    constraint.f34106e.f34160f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                    constraint.f34106e.f34162g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    Layout layout49 = constraint.f34106e;
                    layout49.f34164h0 = typedArray.getInt(index, layout49.f34164h0);
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    Layout layout50 = constraint.f34106e;
                    layout50.f34166i0 = typedArray.getDimensionPixelSize(index, layout50.f34166i0);
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    constraint.f34106e.f34172l0 = typedArray.getString(index);
                    break;
                case 75:
                    Layout layout51 = constraint.f34106e;
                    layout51.f34180p0 = typedArray.getBoolean(index, layout51.f34180p0);
                    break;
                case 76:
                    Motion motion3 = constraint.f34105d;
                    motion3.f34197e = typedArray.getInt(index, motion3.f34197e);
                    break;
                case 77:
                    constraint.f34106e.f34174m0 = typedArray.getString(index);
                    break;
                case 78:
                    PropertySet propertySet5 = constraint.f34104c;
                    propertySet5.f34209c = typedArray.getInt(index, propertySet5.f34209c);
                    break;
                case 79:
                    Motion motion4 = constraint.f34105d;
                    motion4.f34199g = typedArray.getFloat(index, motion4.f34199g);
                    break;
                case 80:
                    Layout layout52 = constraint.f34106e;
                    layout52.f34176n0 = typedArray.getBoolean(index, layout52.f34176n0);
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                    Layout layout53 = constraint.f34106e;
                    layout53.f34178o0 = typedArray.getBoolean(index, layout53.f34178o0);
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    Motion motion5 = constraint.f34105d;
                    motion5.f34195c = typedArray.getInteger(index, motion5.f34195c);
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                    Transform transform12 = constraint.f34107f;
                    transform12.f34221i = m26137H(typedArray, index, transform12.f34221i);
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                    Motion motion6 = constraint.f34105d;
                    motion6.f34203k = typedArray.getInteger(index, motion6.f34203k);
                    break;
                case 85:
                    Motion motion7 = constraint.f34105d;
                    motion7.f34202j = typedArray.getFloat(index, motion7.f34202j);
                    break;
                case 86:
                    int i4 = typedArray.peekValue(index).type;
                    if (i4 == 1) {
                        constraint.f34105d.f34206n = typedArray.getResourceId(index, -1);
                        Motion motion8 = constraint.f34105d;
                        if (motion8.f34206n != -1) {
                            motion8.f34205m = -2;
                        }
                    } else if (i4 == 3) {
                        constraint.f34105d.f34204l = typedArray.getString(index);
                        if (constraint.f34105d.f34204l.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) > 0) {
                            constraint.f34105d.f34206n = typedArray.getResourceId(index, -1);
                            constraint.f34105d.f34205m = -2;
                        } else {
                            constraint.f34105d.f34205m = -1;
                        }
                    } else {
                        Motion motion9 = constraint.f34105d;
                        motion9.f34205m = typedArray.getInteger(index, motion9.f34206n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f34093i.get(index));
                    break;
                case 88:
                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f34093i.get(index));
                    break;
                case 91:
                    Layout layout54 = constraint.f34106e;
                    layout54.f34184s = m26137H(typedArray, index, layout54.f34184s);
                    break;
                case 92:
                    Layout layout55 = constraint.f34106e;
                    layout55.f34185t = m26137H(typedArray, index, layout55.f34185t);
                    break;
                case 93:
                    Layout layout56 = constraint.f34106e;
                    layout56.f34136N = typedArray.getDimensionPixelSize(index, layout56.f34136N);
                    break;
                case 94:
                    Layout layout57 = constraint.f34106e;
                    layout57.f34143U = typedArray.getDimensionPixelSize(index, layout57.f34143U);
                    break;
                case 95:
                    m26138I(constraint.f34106e, typedArray, index, 0);
                    break;
                case 96:
                    m26138I(constraint.f34106e, typedArray, index, 1);
                    break;
                case 97:
                    Layout layout58 = constraint.f34106e;
                    layout58.f34182q0 = typedArray.getInt(index, layout58.f34182q0);
                    break;
            }
        }
        Layout layout59 = constraint.f34106e;
        if (layout59.f34172l0 != null) {
            layout59.f34170k0 = null;
        }
    }

    /* JADX INFO: renamed from: M */
    private static void m26142M(Context context, Constraint constraint, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        Constraint.Delta delta = new Constraint.Delta();
        constraint.f34109h = delta;
        constraint.f34105d.f34193a = false;
        constraint.f34106e.f34151b = false;
        constraint.f34104c.f34207a = false;
        constraint.f34107f.f34213a = false;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            switch (f34094j.get(index)) {
                case 2:
                    delta.m26195b(2, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34133K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case C24020c9.f164483J /* 35 */:
                case 36:
                case 61:
                case 88:
                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f34093i.get(index));
                    break;
                case 5:
                    delta.m26196c(5, typedArray.getString(index));
                    break;
                case 6:
                    delta.m26195b(6, typedArray.getDimensionPixelOffset(index, constraint.f34106e.f34127E));
                    break;
                case 7:
                    delta.m26195b(7, typedArray.getDimensionPixelOffset(index, constraint.f34106e.f34128F));
                    break;
                case 8:
                    delta.m26195b(8, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34134L));
                    break;
                case 11:
                    delta.m26195b(11, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34140R));
                    break;
                case 12:
                    delta.m26195b(12, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34141S));
                    break;
                case 13:
                    delta.m26195b(13, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34137O));
                    break;
                case 14:
                    delta.m26195b(14, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34139Q));
                    break;
                case 15:
                    delta.m26195b(15, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34142T));
                    break;
                case 16:
                    delta.m26195b(16, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34138P));
                    break;
                case 17:
                    delta.m26195b(17, typedArray.getDimensionPixelOffset(index, constraint.f34106e.f34159f));
                    break;
                case 18:
                    delta.m26195b(18, typedArray.getDimensionPixelOffset(index, constraint.f34106e.f34161g));
                    break;
                case 19:
                    delta.m26194a(19, typedArray.getFloat(index, constraint.f34106e.f34163h));
                    break;
                case 20:
                    delta.m26194a(20, typedArray.getFloat(index, constraint.f34106e.f34190y));
                    break;
                case 21:
                    delta.m26195b(21, typedArray.getLayoutDimension(index, constraint.f34106e.f34157e));
                    break;
                case 22:
                    delta.m26195b(22, f34092h[typedArray.getInt(index, constraint.f34104c.f34208b)]);
                    break;
                case 23:
                    delta.m26195b(23, typedArray.getLayoutDimension(index, constraint.f34106e.f34155d));
                    break;
                case 24:
                    delta.m26195b(24, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34130H));
                    break;
                case 27:
                    delta.m26195b(27, typedArray.getInt(index, constraint.f34106e.f34129G));
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    delta.m26195b(28, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34131I));
                    break;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    delta.m26195b(31, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34135M));
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    delta.m26195b(34, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34132J));
                    break;
                case 37:
                    delta.m26194a(37, typedArray.getFloat(index, constraint.f34106e.f34191z));
                    break;
                case C24020c9.f164484K /* 38 */:
                    int resourceId = typedArray.getResourceId(index, constraint.f34102a);
                    constraint.f34102a = resourceId;
                    delta.m26195b(38, resourceId);
                    break;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    delta.m26194a(39, typedArray.getFloat(index, constraint.f34106e.f34145W));
                    break;
                case 40:
                    delta.m26194a(40, typedArray.getFloat(index, constraint.f34106e.f34144V));
                    break;
                case 41:
                    delta.m26195b(41, typedArray.getInt(index, constraint.f34106e.f34146X));
                    break;
                case 42:
                    delta.m26195b(42, typedArray.getInt(index, constraint.f34106e.f34147Y));
                    break;
                case 43:
                    delta.m26194a(43, typedArray.getFloat(index, constraint.f34104c.f34210d));
                    break;
                case 44:
                    delta.m26197d(44, true);
                    delta.m26194a(44, typedArray.getDimension(index, constraint.f34107f.f34226n));
                    break;
                case 45:
                    delta.m26194a(45, typedArray.getFloat(index, constraint.f34107f.f34215c));
                    break;
                case 46:
                    delta.m26194a(46, typedArray.getFloat(index, constraint.f34107f.f34216d));
                    break;
                case 47:
                    delta.m26194a(47, typedArray.getFloat(index, constraint.f34107f.f34217e));
                    break;
                case 48:
                    delta.m26194a(48, typedArray.getFloat(index, constraint.f34107f.f34218f));
                    break;
                case 49:
                    delta.m26194a(49, typedArray.getDimension(index, constraint.f34107f.f34219g));
                    break;
                case 50:
                    delta.m26194a(50, typedArray.getDimension(index, constraint.f34107f.f34220h));
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    delta.m26194a(51, typedArray.getDimension(index, constraint.f34107f.f34222j));
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    delta.m26194a(52, typedArray.getDimension(index, constraint.f34107f.f34223k));
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    delta.m26194a(53, typedArray.getDimension(index, constraint.f34107f.f34224l));
                    break;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    delta.m26195b(54, typedArray.getInt(index, constraint.f34106e.f34148Z));
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    delta.m26195b(55, typedArray.getInt(index, constraint.f34106e.f34150a0));
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    delta.m26195b(56, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34152b0));
                    break;
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    delta.m26195b(57, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34154c0));
                    break;
                case 58:
                    delta.m26195b(58, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34156d0));
                    break;
                case 59:
                    delta.m26195b(59, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34158e0));
                    break;
                case C13864o6.f102389f /* 60 */:
                    delta.m26194a(60, typedArray.getFloat(index, constraint.f34107f.f34214b));
                    break;
                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                    delta.m26195b(62, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34125C));
                    break;
                case 63:
                    delta.m26194a(63, typedArray.getFloat(index, constraint.f34106e.f34126D));
                    break;
                case 64:
                    delta.m26195b(64, m26137H(typedArray, index, constraint.f34105d.f34194b));
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        delta.m26196c(65, typedArray.getString(index));
                    } else {
                        delta.m26196c(65, Easing.f32421c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    delta.m26195b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    delta.m26194a(67, typedArray.getFloat(index, constraint.f34105d.f34201i));
                    break;
                case 68:
                    delta.m26194a(68, typedArray.getFloat(index, constraint.f34104c.f34211e));
                    break;
                case 69:
                    delta.m26194a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                    delta.m26194a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    delta.m26195b(72, typedArray.getInt(index, constraint.f34106e.f34164h0));
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                    delta.m26195b(73, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34166i0));
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    delta.m26196c(74, typedArray.getString(index));
                    break;
                case 75:
                    delta.m26197d(75, typedArray.getBoolean(index, constraint.f34106e.f34180p0));
                    break;
                case 76:
                    delta.m26195b(76, typedArray.getInt(index, constraint.f34105d.f34197e));
                    break;
                case 77:
                    delta.m26196c(77, typedArray.getString(index));
                    break;
                case 78:
                    delta.m26195b(78, typedArray.getInt(index, constraint.f34104c.f34209c));
                    break;
                case 79:
                    delta.m26194a(79, typedArray.getFloat(index, constraint.f34105d.f34199g));
                    break;
                case 80:
                    delta.m26197d(80, typedArray.getBoolean(index, constraint.f34106e.f34176n0));
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                    delta.m26197d(81, typedArray.getBoolean(index, constraint.f34106e.f34178o0));
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    delta.m26195b(82, typedArray.getInteger(index, constraint.f34105d.f34195c));
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                    delta.m26195b(83, m26137H(typedArray, index, constraint.f34107f.f34221i));
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                    delta.m26195b(84, typedArray.getInteger(index, constraint.f34105d.f34203k));
                    break;
                case 85:
                    delta.m26194a(85, typedArray.getFloat(index, constraint.f34105d.f34202j));
                    break;
                case 86:
                    int i4 = typedArray.peekValue(index).type;
                    if (i4 == 1) {
                        constraint.f34105d.f34206n = typedArray.getResourceId(index, -1);
                        delta.m26195b(89, constraint.f34105d.f34206n);
                        Motion motion = constraint.f34105d;
                        if (motion.f34206n != -1) {
                            motion.f34205m = -2;
                            delta.m26195b(88, -2);
                        }
                    } else if (i4 == 3) {
                        constraint.f34105d.f34204l = typedArray.getString(index);
                        delta.m26196c(90, constraint.f34105d.f34204l);
                        if (constraint.f34105d.f34204l.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) > 0) {
                            constraint.f34105d.f34206n = typedArray.getResourceId(index, -1);
                            delta.m26195b(89, constraint.f34105d.f34206n);
                            constraint.f34105d.f34205m = -2;
                            delta.m26195b(88, -2);
                        } else {
                            constraint.f34105d.f34205m = -1;
                            delta.m26195b(88, -1);
                        }
                    } else {
                        Motion motion2 = constraint.f34105d;
                        motion2.f34205m = typedArray.getInteger(index, motion2.f34206n);
                        delta.m26195b(88, constraint.f34105d.f34205m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f34093i.get(index));
                    break;
                case 93:
                    delta.m26195b(93, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34136N));
                    break;
                case 94:
                    delta.m26195b(94, typedArray.getDimensionPixelSize(index, constraint.f34106e.f34143U));
                    break;
                case 95:
                    m26138I(delta, typedArray, index, 0);
                    break;
                case 96:
                    m26138I(delta, typedArray, index, 1);
                    break;
                case 97:
                    delta.m26195b(97, typedArray.getInt(index, constraint.f34106e.f34182q0));
                    break;
                case 98:
                    if (MotionLayout.f33571E0) {
                        int resourceId2 = typedArray.getResourceId(index, constraint.f34102a);
                        constraint.f34102a = resourceId2;
                        if (resourceId2 == -1) {
                            constraint.f34103b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        constraint.f34103b = typedArray.getString(index);
                    } else {
                        constraint.f34102a = typedArray.getResourceId(index, constraint.f34102a);
                    }
                    break;
                case 99:
                    delta.m26197d(99, typedArray.getBoolean(index, constraint.f34106e.f34165i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static void m26143P(Constraint constraint, int i3, float f3) {
        if (i3 == 19) {
            constraint.f34106e.f34163h = f3;
        }
        if (i3 == 20) {
            constraint.f34106e.f34190y = f3;
            return;
        }
        if (i3 == 37) {
            constraint.f34106e.f34191z = f3;
            return;
        }
        if (i3 == 60) {
            constraint.f34107f.f34214b = f3;
            return;
        }
        if (i3 == 63) {
            constraint.f34106e.f34126D = f3;
            return;
        }
        if (i3 == 79) {
            constraint.f34105d.f34199g = f3;
            return;
        }
        if (i3 == 85) {
            constraint.f34105d.f34202j = f3;
            return;
        }
        if (i3 != 87) {
            if (i3 == 39) {
                constraint.f34106e.f34145W = f3;
                return;
            }
            if (i3 == 40) {
                constraint.f34106e.f34144V = f3;
                return;
            }
            switch (i3) {
                case 43:
                    constraint.f34104c.f34210d = f3;
                    break;
                case 44:
                    Transform transform = constraint.f34107f;
                    transform.f34226n = f3;
                    transform.f34225m = true;
                    break;
                case 45:
                    constraint.f34107f.f34215c = f3;
                    break;
                case 46:
                    constraint.f34107f.f34216d = f3;
                    break;
                case 47:
                    constraint.f34107f.f34217e = f3;
                    break;
                case 48:
                    constraint.f34107f.f34218f = f3;
                    break;
                case 49:
                    constraint.f34107f.f34219g = f3;
                    break;
                case 50:
                    constraint.f34107f.f34220h = f3;
                    break;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    constraint.f34107f.f34222j = f3;
                    break;
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    constraint.f34107f.f34223k = f3;
                    break;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    constraint.f34107f.f34224l = f3;
                    break;
                default:
                    switch (i3) {
                        case 67:
                            constraint.f34105d.f34201i = f3;
                            break;
                        case 68:
                            constraint.f34104c.f34211e = f3;
                            break;
                        case 69:
                            constraint.f34106e.f34160f0 = f3;
                            break;
                        case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                            constraint.f34106e.f34162g0 = f3;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static void m26144Q(Constraint constraint, int i3, int i4) {
        if (i3 == 6) {
            constraint.f34106e.f34127E = i4;
        }
        if (i3 == 7) {
            constraint.f34106e.f34128F = i4;
            return;
        }
        if (i3 == 8) {
            constraint.f34106e.f34134L = i4;
            return;
        }
        if (i3 == 27) {
            constraint.f34106e.f34129G = i4;
            return;
        }
        if (i3 == 28) {
            constraint.f34106e.f34131I = i4;
            return;
        }
        if (i3 == 41) {
            constraint.f34106e.f34146X = i4;
            return;
        }
        if (i3 == 42) {
            constraint.f34106e.f34147Y = i4;
            return;
        }
        if (i3 == 61) {
            constraint.f34106e.f34124B = i4;
            return;
        }
        if (i3 == 62) {
            constraint.f34106e.f34125C = i4;
            return;
        }
        if (i3 == 72) {
            constraint.f34106e.f34164h0 = i4;
            return;
        }
        if (i3 == 73) {
            constraint.f34106e.f34166i0 = i4;
            return;
        }
        switch (i3) {
            case 2:
                constraint.f34106e.f34133K = i4;
                break;
            case 11:
                constraint.f34106e.f34140R = i4;
                break;
            case 12:
                constraint.f34106e.f34141S = i4;
                break;
            case 13:
                constraint.f34106e.f34137O = i4;
                break;
            case 14:
                constraint.f34106e.f34139Q = i4;
                break;
            case 15:
                constraint.f34106e.f34142T = i4;
                break;
            case 16:
                constraint.f34106e.f34138P = i4;
                break;
            case 17:
                constraint.f34106e.f34159f = i4;
                break;
            case 18:
                constraint.f34106e.f34161g = i4;
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                constraint.f34106e.f34135M = i4;
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                constraint.f34106e.f34132J = i4;
                break;
            case C24020c9.f164484K /* 38 */:
                constraint.f34102a = i4;
                break;
            case 64:
                constraint.f34105d.f34194b = i4;
                break;
            case 66:
                constraint.f34105d.f34198f = i4;
                break;
            case 76:
                constraint.f34105d.f34197e = i4;
                break;
            case 78:
                constraint.f34104c.f34209c = i4;
                break;
            case 93:
                constraint.f34106e.f34136N = i4;
                break;
            case 94:
                constraint.f34106e.f34143U = i4;
                break;
            case 97:
                constraint.f34106e.f34182q0 = i4;
                break;
            default:
                switch (i3) {
                    case 21:
                        constraint.f34106e.f34157e = i4;
                        break;
                    case 22:
                        constraint.f34104c.f34208b = i4;
                        break;
                    case 23:
                        constraint.f34106e.f34155d = i4;
                        break;
                    case 24:
                        constraint.f34106e.f34130H = i4;
                        break;
                    default:
                        switch (i3) {
                            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                constraint.f34106e.f34148Z = i4;
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                constraint.f34106e.f34150a0 = i4;
                                break;
                            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                constraint.f34106e.f34152b0 = i4;
                                break;
                            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                constraint.f34106e.f34154c0 = i4;
                                break;
                            case 58:
                                constraint.f34106e.f34156d0 = i4;
                                break;
                            case 59:
                                constraint.f34106e.f34158e0 = i4;
                                break;
                            default:
                                switch (i3) {
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                        constraint.f34105d.f34195c = i4;
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                        constraint.f34107f.f34221i = i4;
                                        break;
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                        constraint.f34105d.f34203k = i4;
                                        break;
                                    default:
                                        switch (i3) {
                                            case 87:
                                                break;
                                            case 88:
                                                constraint.f34105d.f34205m = i4;
                                                break;
                                            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                                constraint.f34105d.f34206n = i4;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static void m26145R(Constraint constraint, int i3, String str) {
        if (i3 == 5) {
            constraint.f34106e.f34123A = str;
            return;
        }
        if (i3 == 65) {
            constraint.f34105d.f34196d = str;
            return;
        }
        if (i3 == 74) {
            Layout layout = constraint.f34106e;
            layout.f34172l0 = str;
            layout.f34170k0 = null;
        } else if (i3 == 77) {
            constraint.f34106e.f34174m0 = str;
        } else if (i3 != 87) {
            if (i3 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.f34105d.f34204l = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static void m26146S(Constraint constraint, int i3, boolean z2) {
        if (i3 == 44) {
            constraint.f34107f.f34225m = z2;
            return;
        }
        if (i3 == 75) {
            constraint.f34106e.f34180p0 = z2;
            return;
        }
        if (i3 != 87) {
            if (i3 == 80) {
                constraint.f34106e.f34176n0 = z2;
            } else if (i3 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.f34106e.f34178o0 = z2;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    private String m26147V(int i3) {
        switch (i3) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return TtmlNode.END;
            default:
                return "undefined";
        }
    }

    /* JADX INFO: renamed from: m */
    public static Constraint m26154m(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R.styleable.f34728p3);
        m26142M(context, constraint, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    /* JADX INFO: renamed from: w */
    private int[] m26155w(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(StringUtils.COMMA);
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < strArrSplit.length) {
            String strTrim = strArrSplit[i3].trim();
            try {
                iIntValue = R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i4] = iIntValue;
            i3++;
            i4++;
        }
        return i4 != strArrSplit.length ? Arrays.copyOf(iArr, i4) : iArr;
    }

    /* JADX INFO: renamed from: x */
    private Constraint m26156x(Context context, AttributeSet attributeSet, boolean z2) {
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z2 ? R.styleable.f34728p3 : R.styleable.f34772t);
        m26141L(context, constraint, typedArrayObtainStyledAttributes, z2);
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    /* JADX INFO: renamed from: y */
    private Constraint m26157y(int i3) {
        if (!this.f34101g.containsKey(Integer.valueOf(i3))) {
            this.f34101g.put(Integer.valueOf(i3), new Constraint());
        }
        return (Constraint) this.f34101g.get(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: A */
    public int m26158A(int i3) {
        return m26157y(i3).f34106e.f34157e;
    }

    /* JADX INFO: renamed from: B */
    public Constraint m26159B(int i3) {
        return m26157y(i3);
    }

    /* JADX INFO: renamed from: C */
    public int m26160C(int i3) {
        return m26157y(i3).f34104c.f34208b;
    }

    /* JADX INFO: renamed from: D */
    public int m26161D(int i3) {
        return m26157y(i3).f34104c.f34209c;
    }

    /* JADX INFO: renamed from: E */
    public int m26162E(int i3) {
        return m26157y(i3).f34106e.f34155d;
    }

    /* JADX INFO: renamed from: F */
    public void m26163F(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    Constraint constraintM26156x = m26156x(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        constraintM26156x.f34106e.f34149a = true;
                    }
                    this.f34101g.put(Integer.valueOf(constraintM26156x.f34102a), constraintM26156x);
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: G */
    public void m26164G(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            Constraint constraintM26156x = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    switch (xmlPullParser.getName()) {
                        case "Constraint":
                            constraintM26156x = m26156x(context, Xml.asAttributeSet(xmlPullParser), false);
                            break;
                        case "ConstraintOverride":
                            constraintM26156x = m26156x(context, Xml.asAttributeSet(xmlPullParser), true);
                            break;
                        case "Guideline":
                            constraintM26156x = m26156x(context, Xml.asAttributeSet(xmlPullParser), false);
                            Layout layout = constraintM26156x.f34106e;
                            layout.f34149a = true;
                            layout.f34151b = true;
                            break;
                        case "Barrier":
                            constraintM26156x = m26156x(context, Xml.asAttributeSet(xmlPullParser), false);
                            constraintM26156x.f34106e.f34168j0 = 1;
                            break;
                        case "PropertySet":
                            if (constraintM26156x == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            constraintM26156x.f34104c.m26204b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (constraintM26156x == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            constraintM26156x.f34107f.m26206b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (constraintM26156x == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            constraintM26156x.f34106e.m26200b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (constraintM26156x == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            constraintM26156x.f34105d.m26202b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (constraintM26156x == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            ConstraintAttribute.m26096i(context, xmlPullParser, constraintM26156x.f34108g);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.f34101g.put(Integer.valueOf(constraintM26156x.f34102a), constraintM26156x);
                        constraintM26156x = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (XmlPullParserException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m26165N(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f34100f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f34101g.containsKey(Integer.valueOf(id))) {
                this.f34101g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(id));
            if (constraint != null) {
                if (!constraint.f34106e.f34151b) {
                    constraint.m26188g(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        constraint.f34106e.f34170k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            constraint.f34106e.f34180p0 = barrier.getAllowsGoneWidget();
                            constraint.f34106e.f34164h0 = barrier.getType();
                            constraint.f34106e.f34166i0 = barrier.getMargin();
                        }
                    }
                    constraint.f34106e.f34151b = true;
                }
                PropertySet propertySet = constraint.f34104c;
                if (!propertySet.f34207a) {
                    propertySet.f34208b = childAt.getVisibility();
                    constraint.f34104c.f34210d = childAt.getAlpha();
                    constraint.f34104c.f34207a = true;
                }
                Transform transform = constraint.f34107f;
                if (!transform.f34213a) {
                    transform.f34213a = true;
                    transform.f34214b = childAt.getRotation();
                    constraint.f34107f.f34215c = childAt.getRotationX();
                    constraint.f34107f.f34216d = childAt.getRotationY();
                    constraint.f34107f.f34217e = childAt.getScaleX();
                    constraint.f34107f.f34218f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        Transform transform2 = constraint.f34107f;
                        transform2.f34219g = pivotX;
                        transform2.f34220h = pivotY;
                    }
                    constraint.f34107f.f34222j = childAt.getTranslationX();
                    constraint.f34107f.f34223k = childAt.getTranslationY();
                    constraint.f34107f.f34224l = childAt.getTranslationZ();
                    Transform transform3 = constraint.f34107f;
                    if (transform3.f34225m) {
                        transform3.f34226n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m26166O(ConstraintSet constraintSet) {
        for (Integer num : constraintSet.f34101g.keySet()) {
            num.intValue();
            Constraint constraint = (Constraint) constraintSet.f34101g.get(num);
            if (!this.f34101g.containsKey(num)) {
                this.f34101g.put(num, new Constraint());
            }
            Constraint constraint2 = (Constraint) this.f34101g.get(num);
            if (constraint2 != null) {
                Layout layout = constraint2.f34106e;
                if (!layout.f34151b) {
                    layout.m26199a(constraint.f34106e);
                }
                PropertySet propertySet = constraint2.f34104c;
                if (!propertySet.f34207a) {
                    propertySet.m26203a(constraint.f34104c);
                }
                Transform transform = constraint2.f34107f;
                if (!transform.f34213a) {
                    transform.m26205a(constraint.f34107f);
                }
                Motion motion = constraint2.f34105d;
                if (!motion.f34193a) {
                    motion.m26201a(constraint.f34105d);
                }
                for (String str : constraint.f34108g.keySet()) {
                    if (!constraint2.f34108g.containsKey(str)) {
                        constraint2.f34108g.put(str, (ConstraintAttribute) constraint.f34108g.get(str));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m26167T(boolean z2) {
        this.f34100f = z2;
    }

    /* JADX INFO: renamed from: U */
    public void m26168U(boolean z2) {
        this.f34095a = z2;
    }

    /* JADX INFO: renamed from: g */
    public void m26169g(ConstraintLayout constraintLayout) {
        Constraint constraint;
        int childCount = constraintLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!this.f34101g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.m25601d(childAt));
            } else {
                if (this.f34100f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f34101g.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.f34101g.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.m26097j(childAt, constraint.f34108g);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m26170h(ConstraintSet constraintSet) {
        for (Constraint constraint : constraintSet.f34101g.values()) {
            if (constraint.f34109h != null) {
                if (constraint.f34103b != null) {
                    Iterator it = this.f34101g.keySet().iterator();
                    while (it.hasNext()) {
                        Constraint constraintM26184z = m26184z(((Integer) it.next()).intValue());
                        String str = constraintM26184z.f34106e.f34174m0;
                        if (str != null && constraint.f34103b.matches(str)) {
                            constraint.f34109h.m26198e(constraintM26184z);
                            constraintM26184z.f34108g.putAll((HashMap) constraint.f34108g.clone());
                        }
                    }
                } else {
                    constraint.f34109h.m26198e(m26184z(constraint.f34102a));
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m26171i(ConstraintLayout constraintLayout) {
        m26173k(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: j */
    public void m26172j(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        Constraint constraint;
        int id = constraintHelper.getId();
        if (this.f34101g.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.f34101g.get(Integer.valueOf(id))) != null && (constraintWidget instanceof HelperWidget)) {
            constraintHelper.mo25564p(constraint, (HelperWidget) constraintWidget, layoutParams, sparseArray);
        }
    }

    /* JADX INFO: renamed from: k */
    void m26173k(ConstraintLayout constraintLayout, boolean z2) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f34101g.keySet());
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!this.f34101g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.m25601d(childAt));
            } else {
                if (this.f34100f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f34101g.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(id));
                        if (constraint != null) {
                            if (childAt instanceof Barrier) {
                                constraint.f34106e.f34168j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(constraint.f34106e.f34164h0);
                                barrier.setMargin(constraint.f34106e.f34166i0);
                                barrier.setAllowsGoneWidget(constraint.f34106e.f34180p0);
                                Layout layout = constraint.f34106e;
                                int[] iArr = layout.f34170k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = layout.f34172l0;
                                    if (str != null) {
                                        layout.f34170k0 = m26155w(barrier, str);
                                        barrier.setReferencedIds(constraint.f34106e.f34170k0);
                                    }
                                }
                            }
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                            layoutParams.m26127c();
                            constraint.m26192e(layoutParams);
                            if (z2) {
                                ConstraintAttribute.m26097j(childAt, constraint.f34108g);
                            }
                            childAt.setLayoutParams(layoutParams);
                            PropertySet propertySet = constraint.f34104c;
                            if (propertySet.f34209c == 0) {
                                childAt.setVisibility(propertySet.f34208b);
                            }
                            childAt.setAlpha(constraint.f34104c.f34210d);
                            childAt.setRotation(constraint.f34107f.f34214b);
                            childAt.setRotationX(constraint.f34107f.f34215c);
                            childAt.setRotationY(constraint.f34107f.f34216d);
                            childAt.setScaleX(constraint.f34107f.f34217e);
                            childAt.setScaleY(constraint.f34107f.f34218f);
                            Transform transform = constraint.f34107f;
                            if (transform.f34221i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(constraint.f34107f.f34221i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(transform.f34219g)) {
                                    childAt.setPivotX(constraint.f34107f.f34219g);
                                }
                                if (!Float.isNaN(constraint.f34107f.f34220h)) {
                                    childAt.setPivotY(constraint.f34107f.f34220h);
                                }
                            }
                            childAt.setTranslationX(constraint.f34107f.f34222j);
                            childAt.setTranslationY(constraint.f34107f.f34223k);
                            childAt.setTranslationZ(constraint.f34107f.f34224l);
                            Transform transform2 = constraint.f34107f;
                            if (transform2.f34225m) {
                                childAt.setElevation(transform2.f34226n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            Constraint constraint2 = (Constraint) this.f34101g.get(num);
            if (constraint2 != null) {
                if (constraint2.f34106e.f34168j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    Layout layout2 = constraint2.f34106e;
                    int[] iArr2 = layout2.f34170k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = layout2.f34172l0;
                        if (str2 != null) {
                            layout2.f34170k0 = m26155w(barrier2, str2);
                            barrier2.setReferencedIds(constraint2.f34106e.f34170k0);
                        }
                    }
                    barrier2.setType(constraint2.f34106e.f34164h0);
                    barrier2.setMargin(constraint2.f34106e.f34166i0);
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m26118w();
                    constraint2.m26192e(layoutParamsGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
                }
                if (constraint2.f34106e.f34149a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    constraint2.m26192e(layoutParamsGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo25569j(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m26174l(int i3, ConstraintLayout.LayoutParams layoutParams) {
        Constraint constraint;
        if (!this.f34101g.containsKey(Integer.valueOf(i3)) || (constraint = (Constraint) this.f34101g.get(Integer.valueOf(i3))) == null) {
            return;
        }
        constraint.m26192e(layoutParams);
    }

    /* JADX INFO: renamed from: n */
    public void m26175n(int i3, int i4) {
        Constraint constraint;
        if (!this.f34101g.containsKey(Integer.valueOf(i3)) || (constraint = (Constraint) this.f34101g.get(Integer.valueOf(i3))) == null) {
            return;
        }
        switch (i4) {
            case 1:
                Layout layout = constraint.f34106e;
                layout.f34169k = -1;
                layout.f34167j = -1;
                layout.f34130H = -1;
                layout.f34137O = Integer.MIN_VALUE;
                return;
            case 2:
                Layout layout2 = constraint.f34106e;
                layout2.f34173m = -1;
                layout2.f34171l = -1;
                layout2.f34131I = -1;
                layout2.f34139Q = Integer.MIN_VALUE;
                return;
            case 3:
                Layout layout3 = constraint.f34106e;
                layout3.f34177o = -1;
                layout3.f34175n = -1;
                layout3.f34132J = 0;
                layout3.f34138P = Integer.MIN_VALUE;
                return;
            case 4:
                Layout layout4 = constraint.f34106e;
                layout4.f34179p = -1;
                layout4.f34181q = -1;
                layout4.f34133K = 0;
                layout4.f34140R = Integer.MIN_VALUE;
                return;
            case 5:
                Layout layout5 = constraint.f34106e;
                layout5.f34183r = -1;
                layout5.f34184s = -1;
                layout5.f34185t = -1;
                layout5.f34136N = 0;
                layout5.f34143U = Integer.MIN_VALUE;
                return;
            case 6:
                Layout layout6 = constraint.f34106e;
                layout6.f34186u = -1;
                layout6.f34187v = -1;
                layout6.f34135M = 0;
                layout6.f34142T = Integer.MIN_VALUE;
                return;
            case 7:
                Layout layout7 = constraint.f34106e;
                layout7.f34188w = -1;
                layout7.f34189x = -1;
                layout7.f34134L = 0;
                layout7.f34141S = Integer.MIN_VALUE;
                return;
            case 8:
                Layout layout8 = constraint.f34106e;
                layout8.f34126D = -1.0f;
                layout8.f34125C = -1;
                layout8.f34124B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* JADX INFO: renamed from: o */
    public void m26176o(Context context, int i3) {
        m26177p((ConstraintLayout) LayoutInflater.from(context).inflate(i3, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: p */
    public void m26177p(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f34101g.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f34100f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f34101g.containsKey(Integer.valueOf(id))) {
                this.f34101g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(id));
            if (constraint != null) {
                constraint.f34108g = ConstraintAttribute.m26095b(this.f34099e, childAt);
                constraint.m26188g(id, layoutParams);
                constraint.f34104c.f34208b = childAt.getVisibility();
                constraint.f34104c.f34210d = childAt.getAlpha();
                constraint.f34107f.f34214b = childAt.getRotation();
                constraint.f34107f.f34215c = childAt.getRotationX();
                constraint.f34107f.f34216d = childAt.getRotationY();
                constraint.f34107f.f34217e = childAt.getScaleX();
                constraint.f34107f.f34218f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    Transform transform = constraint.f34107f;
                    transform.f34219g = pivotX;
                    transform.f34220h = pivotY;
                }
                constraint.f34107f.f34222j = childAt.getTranslationX();
                constraint.f34107f.f34223k = childAt.getTranslationY();
                constraint.f34107f.f34224l = childAt.getTranslationZ();
                Transform transform2 = constraint.f34107f;
                if (transform2.f34225m) {
                    transform2.f34226n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    constraint.f34106e.f34180p0 = barrier.getAllowsGoneWidget();
                    constraint.f34106e.f34170k0 = barrier.getReferencedIds();
                    constraint.f34106e.f34164h0 = barrier.getType();
                    constraint.f34106e.f34166i0 = barrier.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m26178q(ConstraintSet constraintSet) {
        this.f34101g.clear();
        for (Integer num : constraintSet.f34101g.keySet()) {
            Constraint constraint = (Constraint) constraintSet.f34101g.get(num);
            if (constraint != null) {
                this.f34101g.put(num, constraint.clone());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m26179r(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f34101g.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraints.getChildAt(i3);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f34100f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f34101g.containsKey(Integer.valueOf(id))) {
                this.f34101g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(id));
            if (constraint != null) {
                if (childAt instanceof ConstraintHelper) {
                    constraint.m26190i((ConstraintHelper) childAt, id, layoutParams);
                }
                constraint.m26189h(id, layoutParams);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m26180s(int i3, int i4, int i5, int i6) {
        if (!this.f34101g.containsKey(Integer.valueOf(i3))) {
            this.f34101g.put(Integer.valueOf(i3), new Constraint());
        }
        Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(i3));
        if (constraint == null) {
            return;
        }
        switch (i4) {
            case 1:
                if (i6 == 1) {
                    Layout layout = constraint.f34106e;
                    layout.f34167j = i5;
                    layout.f34169k = -1;
                    return;
                } else if (i6 == 2) {
                    Layout layout2 = constraint.f34106e;
                    layout2.f34169k = i5;
                    layout2.f34167j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m26147V(i6) + " undefined");
                }
            case 2:
                if (i6 == 1) {
                    Layout layout3 = constraint.f34106e;
                    layout3.f34171l = i5;
                    layout3.f34173m = -1;
                    return;
                } else if (i6 == 2) {
                    Layout layout4 = constraint.f34106e;
                    layout4.f34173m = i5;
                    layout4.f34171l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
            case 3:
                if (i6 == 3) {
                    Layout layout5 = constraint.f34106e;
                    layout5.f34175n = i5;
                    layout5.f34177o = -1;
                    layout5.f34183r = -1;
                    layout5.f34184s = -1;
                    layout5.f34185t = -1;
                    return;
                }
                if (i6 != 4) {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
                Layout layout6 = constraint.f34106e;
                layout6.f34177o = i5;
                layout6.f34175n = -1;
                layout6.f34183r = -1;
                layout6.f34184s = -1;
                layout6.f34185t = -1;
                return;
            case 4:
                if (i6 == 4) {
                    Layout layout7 = constraint.f34106e;
                    layout7.f34181q = i5;
                    layout7.f34179p = -1;
                    layout7.f34183r = -1;
                    layout7.f34184s = -1;
                    layout7.f34185t = -1;
                    return;
                }
                if (i6 != 3) {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
                Layout layout8 = constraint.f34106e;
                layout8.f34179p = i5;
                layout8.f34181q = -1;
                layout8.f34183r = -1;
                layout8.f34184s = -1;
                layout8.f34185t = -1;
                return;
            case 5:
                if (i6 == 5) {
                    Layout layout9 = constraint.f34106e;
                    layout9.f34183r = i5;
                    layout9.f34181q = -1;
                    layout9.f34179p = -1;
                    layout9.f34175n = -1;
                    layout9.f34177o = -1;
                    return;
                }
                if (i6 == 3) {
                    Layout layout10 = constraint.f34106e;
                    layout10.f34184s = i5;
                    layout10.f34181q = -1;
                    layout10.f34179p = -1;
                    layout10.f34175n = -1;
                    layout10.f34177o = -1;
                    return;
                }
                if (i6 != 4) {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
                Layout layout11 = constraint.f34106e;
                layout11.f34185t = i5;
                layout11.f34181q = -1;
                layout11.f34179p = -1;
                layout11.f34175n = -1;
                layout11.f34177o = -1;
                return;
            case 6:
                if (i6 == 6) {
                    Layout layout12 = constraint.f34106e;
                    layout12.f34187v = i5;
                    layout12.f34186u = -1;
                    return;
                } else if (i6 == 7) {
                    Layout layout13 = constraint.f34106e;
                    layout13.f34186u = i5;
                    layout13.f34187v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
            case 7:
                if (i6 == 7) {
                    Layout layout14 = constraint.f34106e;
                    layout14.f34189x = i5;
                    layout14.f34188w = -1;
                    return;
                } else if (i6 == 6) {
                    Layout layout15 = constraint.f34106e;
                    layout15.f34188w = i5;
                    layout15.f34189x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m26147V(i4) + " to " + m26147V(i6) + " unknown");
        }
    }

    /* JADX INFO: renamed from: t */
    public void m26181t(int i3, int i4, int i5, int i6, int i7) {
        if (!this.f34101g.containsKey(Integer.valueOf(i3))) {
            this.f34101g.put(Integer.valueOf(i3), new Constraint());
        }
        Constraint constraint = (Constraint) this.f34101g.get(Integer.valueOf(i3));
        if (constraint == null) {
            return;
        }
        switch (i4) {
            case 1:
                if (i6 == 1) {
                    Layout layout = constraint.f34106e;
                    layout.f34167j = i5;
                    layout.f34169k = -1;
                } else {
                    if (i6 != 2) {
                        throw new IllegalArgumentException("Left to " + m26147V(i6) + " undefined");
                    }
                    Layout layout2 = constraint.f34106e;
                    layout2.f34169k = i5;
                    layout2.f34167j = -1;
                }
                constraint.f34106e.f34130H = i7;
                return;
            case 2:
                if (i6 == 1) {
                    Layout layout3 = constraint.f34106e;
                    layout3.f34171l = i5;
                    layout3.f34173m = -1;
                } else {
                    if (i6 != 2) {
                        throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                    }
                    Layout layout4 = constraint.f34106e;
                    layout4.f34173m = i5;
                    layout4.f34171l = -1;
                }
                constraint.f34106e.f34131I = i7;
                return;
            case 3:
                if (i6 == 3) {
                    Layout layout5 = constraint.f34106e;
                    layout5.f34175n = i5;
                    layout5.f34177o = -1;
                    layout5.f34183r = -1;
                    layout5.f34184s = -1;
                    layout5.f34185t = -1;
                } else {
                    if (i6 != 4) {
                        throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                    }
                    Layout layout6 = constraint.f34106e;
                    layout6.f34177o = i5;
                    layout6.f34175n = -1;
                    layout6.f34183r = -1;
                    layout6.f34184s = -1;
                    layout6.f34185t = -1;
                }
                constraint.f34106e.f34132J = i7;
                return;
            case 4:
                if (i6 == 4) {
                    Layout layout7 = constraint.f34106e;
                    layout7.f34181q = i5;
                    layout7.f34179p = -1;
                    layout7.f34183r = -1;
                    layout7.f34184s = -1;
                    layout7.f34185t = -1;
                } else {
                    if (i6 != 3) {
                        throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                    }
                    Layout layout8 = constraint.f34106e;
                    layout8.f34179p = i5;
                    layout8.f34181q = -1;
                    layout8.f34183r = -1;
                    layout8.f34184s = -1;
                    layout8.f34185t = -1;
                }
                constraint.f34106e.f34133K = i7;
                return;
            case 5:
                if (i6 == 5) {
                    Layout layout9 = constraint.f34106e;
                    layout9.f34183r = i5;
                    layout9.f34181q = -1;
                    layout9.f34179p = -1;
                    layout9.f34175n = -1;
                    layout9.f34177o = -1;
                    return;
                }
                if (i6 == 3) {
                    Layout layout10 = constraint.f34106e;
                    layout10.f34184s = i5;
                    layout10.f34181q = -1;
                    layout10.f34179p = -1;
                    layout10.f34175n = -1;
                    layout10.f34177o = -1;
                    return;
                }
                if (i6 != 4) {
                    throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                }
                Layout layout11 = constraint.f34106e;
                layout11.f34185t = i5;
                layout11.f34181q = -1;
                layout11.f34179p = -1;
                layout11.f34175n = -1;
                layout11.f34177o = -1;
                return;
            case 6:
                if (i6 == 6) {
                    Layout layout12 = constraint.f34106e;
                    layout12.f34187v = i5;
                    layout12.f34186u = -1;
                } else {
                    if (i6 != 7) {
                        throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                    }
                    Layout layout13 = constraint.f34106e;
                    layout13.f34186u = i5;
                    layout13.f34187v = -1;
                }
                constraint.f34106e.f34135M = i7;
                return;
            case 7:
                if (i6 == 7) {
                    Layout layout14 = constraint.f34106e;
                    layout14.f34189x = i5;
                    layout14.f34188w = -1;
                } else {
                    if (i6 != 6) {
                        throw new IllegalArgumentException("right to " + m26147V(i6) + " undefined");
                    }
                    Layout layout15 = constraint.f34106e;
                    layout15.f34188w = i5;
                    layout15.f34189x = -1;
                }
                constraint.f34106e.f34134L = i7;
                return;
            default:
                throw new IllegalArgumentException(m26147V(i4) + " to " + m26147V(i6) + " unknown");
        }
    }

    /* JADX INFO: renamed from: u */
    public void m26182u(int i3, int i4, int i5, float f3) {
        Layout layout = m26157y(i3).f34106e;
        layout.f34124B = i4;
        layout.f34125C = i5;
        layout.f34126D = f3;
    }

    /* JADX INFO: renamed from: v */
    public void m26183v(int i3, int i4) {
        m26157y(i3).f34106e.f34155d = i4;
    }

    /* JADX INFO: renamed from: z */
    public Constraint m26184z(int i3) {
        if (this.f34101g.containsKey(Integer.valueOf(i3))) {
            return (Constraint) this.f34101g.get(Integer.valueOf(i3));
        }
        return null;
    }
}
