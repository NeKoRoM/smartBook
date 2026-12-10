package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.parser.CLArray;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.parser.CLString;
import androidx.constraintlayout.core.state.helpers.BarrierReference;
import androidx.constraintlayout.core.state.helpers.ChainReference;
import androidx.constraintlayout.core.state.helpers.FlowReference;
import androidx.constraintlayout.core.state.helpers.GridReference;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class ConstraintSetParser {

    /* JADX INFO: loaded from: classes14.dex */
    public static class DesignElement {

        /* JADX INFO: renamed from: a */
        String f32681a;

        /* JADX INFO: renamed from: b */
        String f32682b;

        /* JADX INFO: renamed from: c */
        HashMap f32683c;

        /* JADX INFO: renamed from: a */
        public String m24908a() {
            return this.f32681a;
        }

        /* JADX INFO: renamed from: b */
        public HashMap m24909b() {
            return this.f32683c;
        }

        /* JADX INFO: renamed from: c */
        public String m24910c() {
            return this.f32682b;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class FiniteGenerator implements GeneratedValue {

        /* JADX INFO: renamed from: a */
        float f32684a;

        /* JADX INFO: renamed from: b */
        float f32685b;

        /* JADX INFO: renamed from: c */
        float f32686c;

        /* JADX INFO: renamed from: e */
        String f32688e;

        /* JADX INFO: renamed from: f */
        String f32689f;

        /* JADX INFO: renamed from: h */
        float f32691h;

        /* JADX INFO: renamed from: i */
        float f32692i;

        /* JADX INFO: renamed from: d */
        boolean f32687d = false;

        /* JADX INFO: renamed from: g */
        float f32690g = 0.0f;

        FiniteGenerator(float f3, float f4, float f5, String str, String str2) {
            this.f32684a = f3;
            this.f32685b = f4;
            this.f32686c = f5;
            this.f32688e = str == null ? "" : str;
            this.f32689f = str2 == null ? "" : str2;
            this.f32692i = f4;
            this.f32691h = f3;
        }

        /* JADX INFO: renamed from: a */
        public ArrayList m24911a() {
            ArrayList arrayList = new ArrayList();
            int i3 = (int) this.f32691h;
            int i4 = (int) this.f32692i;
            int i5 = i3;
            while (i3 <= i4) {
                arrayList.add(this.f32688e + i5 + this.f32689f);
                i5 += (int) this.f32686c;
                i3++;
            }
            return arrayList;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            float f3 = this.f32690g;
            if (f3 >= this.f32692i) {
                this.f32687d = true;
            }
            if (!this.f32687d) {
                this.f32690g = f3 + this.f32686c;
            }
            return this.f32690g;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface GeneratedValue {
        float value();
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class Generator implements GeneratedValue {

        /* JADX INFO: renamed from: a */
        float f32693a;

        /* JADX INFO: renamed from: b */
        float f32694b;

        /* JADX INFO: renamed from: c */
        float f32695c;

        /* JADX INFO: renamed from: d */
        boolean f32696d = false;

        Generator(float f3, float f4) {
            this.f32693a = f3;
            this.f32694b = f4;
            this.f32695c = f3;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            if (!this.f32696d) {
                this.f32695c += this.f32694b;
            }
            return this.f32695c;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class LayoutVariables {

        /* JADX INFO: renamed from: a */
        HashMap f32697a = new HashMap();

        /* JADX INFO: renamed from: b */
        HashMap f32698b = new HashMap();

        /* JADX INFO: renamed from: c */
        HashMap f32699c = new HashMap();

        /* JADX INFO: renamed from: a */
        float m24912a(Object obj) {
            if (!(obj instanceof CLString)) {
                if (obj instanceof CLNumber) {
                    return ((CLNumber) obj).mo24778h();
                }
                return 0.0f;
            }
            String strM24775d = ((CLString) obj).m24775d();
            if (this.f32698b.containsKey(strM24775d)) {
                return ((GeneratedValue) this.f32698b.get(strM24775d)).value();
            }
            if (this.f32697a.containsKey(strM24775d)) {
                return ((Integer) this.f32697a.get(strM24775d)).floatValue();
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: b */
        ArrayList m24913b(String str) {
            if (this.f32699c.containsKey(str)) {
                return (ArrayList) this.f32699c.get(str);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        void m24914c(String str, float f3, float f4) {
            if (this.f32698b.containsKey(str) && (this.f32698b.get(str) instanceof OverrideValue)) {
                return;
            }
            this.f32698b.put(str, new Generator(f3, f4));
        }

        /* JADX INFO: renamed from: d */
        void m24915d(String str, float f3, float f4, float f5, String str2, String str3) {
            if (this.f32698b.containsKey(str) && (this.f32698b.get(str) instanceof OverrideValue)) {
                return;
            }
            FiniteGenerator finiteGenerator = new FiniteGenerator(f3, f4, f5, str2, str3);
            this.f32698b.put(str, finiteGenerator);
            this.f32699c.put(str, finiteGenerator.m24911a());
        }

        /* JADX INFO: renamed from: e */
        void m24916e(String str, int i3) {
            this.f32697a.put(str, Integer.valueOf(i3));
        }

        /* JADX INFO: renamed from: f */
        void m24917f(String str, ArrayList arrayList) {
            this.f32699c.put(str, arrayList);
        }

        /* JADX INFO: renamed from: g */
        public void m24918g(String str, float f3) {
            this.f32698b.put(str, new OverrideValue(f3));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum MotionLayoutDebugFlags {
        NONE,
        SHOW_ALL,
        UNKNOWN
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class OverrideValue implements GeneratedValue {

        /* JADX INFO: renamed from: a */
        float f32704a;

        OverrideValue(float f3) {
            this.f32704a = f3;
        }

        @Override // androidx.constraintlayout.core.state.ConstraintSetParser.GeneratedValue
        public float value() {
            return this.f32704a;
        }
    }

    /* JADX INFO: renamed from: A */
    static void m24878A(State state, LayoutVariables layoutVariables, ConstraintReference constraintReference, CLObject cLObject) throws CLParsingException {
        if (constraintReference.m24814E() == null) {
            constraintReference.m24847f0(Dimension.m24926h());
        }
        if (constraintReference.m24813C() == null) {
            constraintReference.m24834Y(Dimension.m24926h());
        }
        ArrayList arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        Iterator it = arrayListM24767T.iterator();
        while (it.hasNext()) {
            m24882a(state, layoutVariables, constraintReference, cLObject, (String) it.next());
        }
    }

    /* JADX INFO: renamed from: B */
    static void m24879B(State state, LayoutVariables layoutVariables, String str, CLObject cLObject) throws CLParsingException {
        m24878A(state, layoutVariables, state.m24956d(str), cLObject);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX INFO: renamed from: C */
    public static void m24880C(CLObject cLObject, State state, LayoutVariables layoutVariables) {
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str : arrayListM24767T) {
            CLElement cLElementM24752B = cLObject.m24752B(str);
            str.hashCode();
            switch (str) {
                case "Helpers":
                    if (!(cLElementM24752B instanceof CLArray)) {
                        break;
                    } else {
                        m24901t(state, layoutVariables, (CLArray) cLElementM24752B);
                        break;
                    }
                    break;
                case "Generate":
                    if (!(cLElementM24752B instanceof CLObject)) {
                        break;
                    } else {
                        m24896o(state, layoutVariables, (CLObject) cLElementM24752B);
                        break;
                    }
                    break;
                case "Variables":
                    if (!(cLElementM24752B instanceof CLObject)) {
                        break;
                    } else {
                        m24907z(state, layoutVariables, (CLObject) cLElementM24752B);
                        break;
                    }
                    break;
                default:
                    if (!(cLElementM24752B instanceof CLObject)) {
                        if (cLElementM24752B instanceof CLNumber) {
                            layoutVariables.m24916e(str, cLElementM24752B.mo24779l());
                        }
                        break;
                    } else {
                        CLObject cLObject2 = (CLObject) cLElementM24752B;
                        String strM24884c = m24884c(cLObject2);
                        if (strM24884c == null) {
                            m24879B(state, layoutVariables, str, cLObject2);
                            break;
                        } else {
                            switch (strM24884c) {
                                case "vGuideline":
                                    m24899r(1, state, str, cLObject2);
                                    break;
                                case "column":
                                case "row":
                                case "grid":
                                    m24897p(strM24884c, state, str, layoutVariables, cLObject2);
                                    break;
                                case "hChain":
                                case "vChain":
                                    m24888g(strM24884c, state, str, layoutVariables, cLObject2);
                                    break;
                                case "barrier":
                                    m24886e(state, str, cLObject2);
                                    break;
                                case "hFlow":
                                case "vFlow":
                                    m24895n(strM24884c, state, str, layoutVariables, cLObject2);
                                    break;
                                case "hGuideline":
                                    m24899r(0, state, str, cLObject2);
                                    break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private static float m24881D(State state, float f3) {
        return state.m24958h().mo24362a(f3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0162  */
    /* JADX WARN: Code duplicated, block: B:4:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    static void m24882a(State state, LayoutVariables layoutVariables, ConstraintReference constraintReference, CLObject cLObject, String str) throws CLParsingException {
        byte b3;
        byte b4 = 2;
        str.hashCode();
        switch (str.hashCode()) {
            case -1448775240:
                if (!str.equals("centerVertically")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1364013995:
                if (!str.equals(TtmlNode.CENTER)) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1349088399:
                if (!str.equals("custom")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1249320806:
                if (!str.equals("rotationX")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1249320805:
                if (!str.equals("rotationY")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1225497657:
                if (!str.equals("translationX")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1225497656:
                if (!str.equals("translationY")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1225497655:
                if (!str.equals("translationZ")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1221029593:
                if (!str.equals("height")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1068318794:
                if (!str.equals("motion")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -987906986:
                if (!str.equals("pivotX")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -987906985:
                if (!str.equals("pivotY")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -908189618:
                if (!str.equals("scaleX")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -908189617:
                if (!str.equals("scaleY")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -247669061:
                if (!str.equals("hRtlBias")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -61505906:
                if (!str.equals("vWeight")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 92909918:
                if (!str.equals("alpha")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 98116417:
                if (!str.equals("hBias")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 111045711:
                if (!str.equals("vBias")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 113126854:
                if (!str.equals("width")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 398344448:
                if (!str.equals("hWeight")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1404070310:
                if (!str.equals("centerHorizontally")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 1941332754:
                if (!str.equals("visibility")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                String strM24763O = cLObject.m24763O(str);
                boolean zEquals = strM24763O.equals("parent");
                Object obj = strM24763O;
                if (zEquals) {
                    obj = State.f32730k;
                }
                ConstraintReference constraintReferenceM24956d = state.m24956d(obj);
                constraintReference.m24860m0(constraintReferenceM24956d);
                constraintReference.m24865p(constraintReferenceM24956d);
                break;
            case 1:
                String strM24763O2 = cLObject.m24763O(str);
                ConstraintReference constraintReferenceM24956d2 = strM24763O2.equals("parent") ? state.m24956d(State.f32730k) : state.m24956d(strM24763O2);
                constraintReference.m24852i0(constraintReferenceM24956d2);
                constraintReference.m24877z(constraintReferenceM24956d2);
                constraintReference.m24860m0(constraintReferenceM24956d2);
                constraintReference.m24865p(constraintReferenceM24956d2);
                break;
            case 2:
                m24892k(cLObject, constraintReference, str);
                break;
            case 3:
                constraintReference.m24828S(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 4:
                constraintReference.m24829T(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 5:
                constraintReference.m24830U(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 6:
                constraintReference.m24862n0(m24881D(state, layoutVariables.m24912a(cLObject.m24752B(str))));
                break;
            case 7:
                constraintReference.m24864o0(m24881D(state, layoutVariables.m24912a(cLObject.m24752B(str))));
                break;
            case 8:
                constraintReference.m24866p0(m24881D(state, layoutVariables.m24912a(cLObject.m24752B(str))));
                break;
            case 9:
                constraintReference.m24834Y(m24893l(cLObject, str, state, state.m24958h()));
                break;
            case 10:
                m24904w(cLObject.m24752B(str), constraintReference);
                break;
            case 11:
                constraintReference.m24823N(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 12:
                constraintReference.m24824O(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 13:
                constraintReference.m24831V(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 14:
                constraintReference.m24832W(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 15:
                float fM24912a = layoutVariables.m24912a(cLObject.m24752B(str));
                if (state.m24968r()) {
                    fM24912a = 1.0f - fM24912a;
                }
                constraintReference.m24815F(fM24912a);
                break;
            case 16:
                constraintReference.m24843d0(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 17:
                constraintReference.m24848g(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 18:
                constraintReference.m24815F(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 19:
                constraintReference.m24868q0(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 20:
                constraintReference.m24847f0(m24893l(cLObject, str, state, state.m24958h()));
                break;
            case 21:
                constraintReference.m24837a0(layoutVariables.m24912a(cLObject.m24752B(str)));
                break;
            case 22:
                String strM24763O3 = cLObject.m24763O(str);
                boolean zEquals2 = strM24763O3.equals("parent");
                Object obj2 = strM24763O3;
                if (zEquals2) {
                    obj2 = State.f32730k;
                }
                ConstraintReference constraintReferenceM24956d3 = state.m24956d(obj2);
                constraintReference.m24852i0(constraintReferenceM24956d3);
                constraintReference.m24877z(constraintReferenceM24956d3);
                break;
            case 23:
                String strM24763O4 = cLObject.m24763O(str);
                strM24763O4.hashCode();
                switch (strM24763O4.hashCode()) {
                    case -1901805651:
                        if (!strM24763O4.equals("invisible")) {
                            b4 = -1;
                        } else {
                            b4 = 0;
                        }
                        break;
                    case 3178655:
                        if (!strM24763O4.equals("gone")) {
                            b4 = -1;
                        } else {
                            b4 = 1;
                        }
                        break;
                    case 466743410:
                        if (!strM24763O4.equals("visible")) {
                            b4 = -1;
                        }
                        break;
                    default:
                        b4 = -1;
                        break;
                }
                switch (b4) {
                    case 0:
                        constraintReference.m24870r0(4);
                        constraintReference.m24848g(0.0f);
                        break;
                    case 1:
                        constraintReference.m24870r0(8);
                        break;
                    case 2:
                        constraintReference.m24870r0(0);
                        break;
                }
                break;
            default:
                m24890i(state, layoutVariables, cLObject, constraintReference, str);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m24883b(String str, String... strArr) {
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3].equals(str)) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    static String m24884c(CLObject cLObject) {
        Iterator it = cLObject.m24767T().iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals("type")) {
                return cLObject.m24763O("type");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    static void m24885d(CLObject cLObject, String str, CLObject cLObject2) throws CLParsingException {
        if (!cLObject.m24766S(str)) {
            cLObject.m24768U(str, cLObject2);
            return;
        }
        CLObject cLObjectM24758H = cLObject.m24758H(str);
        for (String str2 : cLObject2.m24767T()) {
            if (str2.equals("clear")) {
                CLArray cLArrayM24753C = cLObject2.m24753C("clear");
                for (int i3 = 0; i3 < cLArrayM24753C.size(); i3++) {
                    String strM24764P = cLArrayM24753C.m24764P(i3);
                    if (strM24764P != null) {
                        switch (strM24764P) {
                            case "transforms":
                                cLObjectM24758H.m24771Z("visibility");
                                cLObjectM24758H.m24771Z("alpha");
                                cLObjectM24758H.m24771Z("pivotX");
                                cLObjectM24758H.m24771Z("pivotY");
                                cLObjectM24758H.m24771Z("rotationX");
                                cLObjectM24758H.m24771Z("rotationY");
                                cLObjectM24758H.m24771Z("rotationZ");
                                cLObjectM24758H.m24771Z("scaleX");
                                cLObjectM24758H.m24771Z("scaleY");
                                cLObjectM24758H.m24771Z("translationX");
                                cLObjectM24758H.m24771Z("translationY");
                                break;
                            case "constraints":
                                cLObjectM24758H.m24771Z("start");
                                cLObjectM24758H.m24771Z(TtmlNode.END);
                                cLObjectM24758H.m24771Z("top");
                                cLObjectM24758H.m24771Z("bottom");
                                cLObjectM24758H.m24771Z("baseline");
                                cLObjectM24758H.m24771Z(TtmlNode.CENTER);
                                cLObjectM24758H.m24771Z("centerHorizontally");
                                cLObjectM24758H.m24771Z("centerVertically");
                                break;
                            case "dimensions":
                                cLObjectM24758H.m24771Z("width");
                                cLObjectM24758H.m24771Z("height");
                                break;
                            default:
                                cLObjectM24758H.m24771Z(strM24764P);
                                break;
                        }
                    }
                }
            } else {
                cLObjectM24758H.m24768U(str2, cLObject2.m24752B(str2));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX INFO: renamed from: e */
    static void m24886e(State state, String str, CLObject cLObject) throws CLParsingException {
        boolean zM24968r = state.m24968r();
        BarrierReference barrierReferenceM24954b = state.m24954b(str, State.Direction.END);
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str2 : arrayListM24767T) {
            str2.hashCode();
            switch (str2) {
                case "margin":
                    float fM24756F = cLObject.m24756F(str2);
                    if (Float.isNaN(fM24756F)) {
                        break;
                    } else {
                        barrierReferenceM24954b.mo24820K(Float.valueOf(m24881D(state, fM24756F)));
                        break;
                    }
                    break;
                case "direction":
                    String strM24763O = cLObject.m24763O(str2);
                    strM24763O.hashCode();
                    switch (strM24763O) {
                        case "bottom":
                            barrierReferenceM24954b.m25084w0(State.Direction.BOTTOM);
                            break;
                        case "end":
                            if (zM24968r) {
                                barrierReferenceM24954b.m25084w0(State.Direction.LEFT);
                                break;
                            } else {
                                barrierReferenceM24954b.m25084w0(State.Direction.RIGHT);
                                break;
                            }
                            break;
                        case "top":
                            barrierReferenceM24954b.m25084w0(State.Direction.TOP);
                            break;
                        case "left":
                            barrierReferenceM24954b.m25084w0(State.Direction.LEFT);
                            break;
                        case "right":
                            barrierReferenceM24954b.m25084w0(State.Direction.RIGHT);
                            break;
                        case "start":
                            if (zM24968r) {
                                barrierReferenceM24954b.m25084w0(State.Direction.RIGHT);
                                break;
                            } else {
                                barrierReferenceM24954b.m25084w0(State.Direction.LEFT);
                                break;
                            }
                            break;
                    }
                    break;
                case "contains":
                    CLArray cLArrayM24754D = cLObject.m24754D(str2);
                    if (cLArrayM24754D != null) {
                        for (int i3 = 0; i3 < cLArrayM24754D.size(); i3++) {
                            barrierReferenceM24954b.m24941s0(state.m24956d(cLArrayM24754D.m24751A(i3).m24775d()));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX INFO: renamed from: f */
    static void m24887f(int i3, State state, LayoutVariables layoutVariables, CLArray cLArray) throws CLParsingException {
        String strM24775d;
        ChainReference chainReferenceM24965o = i3 == 0 ? state.m24965o() : state.m24950C();
        CLElement cLElementM24751A = cLArray.m24751A(1);
        if (cLElementM24751A instanceof CLArray) {
            CLArray cLArray2 = (CLArray) cLElementM24751A;
            if (cLArray2.size() < 1) {
                return;
            }
            for (int i4 = 0; i4 < cLArray2.size(); i4++) {
                chainReferenceM24965o.m24941s0(cLArray2.m24762N(i4));
            }
            if (cLArray.size() > 2) {
                CLElement cLElementM24751A2 = cLArray.m24751A(2);
                if (cLElementM24751A2 instanceof CLObject) {
                    CLObject cLObject = (CLObject) cLElementM24751A2;
                    for (String str : cLObject.m24767T()) {
                        str.hashCode();
                        if (str.equals(TtmlNode.TAG_STYLE)) {
                            CLElement cLElementM24752B = cLObject.m24752B(str);
                            if (cLElementM24752B instanceof CLArray) {
                                CLArray cLArray3 = (CLArray) cLElementM24752B;
                                if (cLArray3.size() > 1) {
                                    strM24775d = cLArray3.m24762N(0);
                                    chainReferenceM24965o.m25090x0(cLArray3.getFloat(1));
                                } else {
                                    strM24775d = cLElementM24752B.m24775d();
                                }
                            } else {
                                strM24775d = cLElementM24752B.m24775d();
                            }
                            strM24775d.hashCode();
                            if (strM24775d.equals("packed")) {
                                chainReferenceM24965o.m25088D0(State.Chain.PACKED);
                            } else if (strM24775d.equals("spread_inside")) {
                                chainReferenceM24965o.m25088D0(State.Chain.SPREAD_INSIDE);
                            } else {
                                chainReferenceM24965o.m25088D0(State.Chain.SPREAD);
                            }
                        } else {
                            m24890i(state, layoutVariables, cLObject, chainReferenceM24965o, str);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX INFO: renamed from: g */
    private static void m24888g(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) throws CLParsingException {
        float f3;
        float fM24881D;
        float fM24881D2;
        float fM24881D3;
        String strM24775d;
        int i3 = 6;
        int i4 = 3;
        int i5 = 0;
        ChainReference chainReferenceM24965o = str.charAt(0) == 'h' ? state.m24965o() : state.m24950C();
        chainReferenceM24965o.mo24840c(str2);
        for (String str3 : cLObject.m24767T()) {
            str3.hashCode();
            switch (str3) {
                case "bottom":
                case "end":
                case "top":
                case "left":
                case "right":
                case "start":
                    m24890i(state, layoutVariables, cLObject, chainReferenceM24965o, str3);
                    continue;
                    i3 = 6;
                    i4 = 3;
                    i5 = 0;
                    break;
                case "contains":
                    CLElement cLElementM24752B = cLObject.m24752B(str3);
                    if (cLElementM24752B instanceof CLArray) {
                        CLArray cLArray = (CLArray) cLElementM24752B;
                        if (cLArray.size() >= 1) {
                            int i6 = 0;
                            while (i6 < cLArray.size()) {
                                CLElement cLElementM24751A = cLArray.m24751A(i6);
                                if (cLElementM24751A instanceof CLArray) {
                                    CLArray cLArray2 = (CLArray) cLElementM24751A;
                                    if (cLArray2.size() > 0) {
                                        String strM24775d2 = cLArray2.m24751A(i5).m24775d();
                                        int size = cLArray2.size();
                                        float fM24881D4 = Float.NaN;
                                        if (size != 2) {
                                            if (size != i4) {
                                                if (size == 4) {
                                                    f3 = cLArray2.getFloat(1);
                                                    fM24881D4 = m24881D(state, cLArray2.getFloat(2));
                                                    fM24881D2 = m24881D(state, cLArray2.getFloat(3));
                                                } else if (size != i3) {
                                                    fM24881D = Float.NaN;
                                                    fM24881D2 = Float.NaN;
                                                    f3 = Float.NaN;
                                                } else {
                                                    f3 = cLArray2.getFloat(1);
                                                    float fM24881D5 = m24881D(state, cLArray2.getFloat(2));
                                                    float fM24881D6 = m24881D(state, cLArray2.getFloat(i4));
                                                    fM24881D4 = fM24881D5;
                                                    fM24881D = m24881D(state, cLArray2.getFloat(4));
                                                    fM24881D2 = fM24881D6;
                                                    fM24881D3 = m24881D(state, cLArray2.getFloat(5));
                                                }
                                                chainReferenceM24965o.m25089w0(strM24775d2, f3, fM24881D4, fM24881D2, fM24881D, fM24881D3);
                                            } else {
                                                float f4 = cLArray2.getFloat(1);
                                                fM24881D2 = m24881D(state, cLArray2.getFloat(2));
                                                f3 = f4;
                                                fM24881D4 = fM24881D2;
                                            }
                                            fM24881D = Float.NaN;
                                        } else {
                                            f3 = cLArray2.getFloat(1);
                                            fM24881D = Float.NaN;
                                            fM24881D2 = Float.NaN;
                                        }
                                        fM24881D3 = Float.NaN;
                                        chainReferenceM24965o.m25089w0(strM24775d2, f3, fM24881D4, fM24881D2, fM24881D, fM24881D3);
                                    }
                                } else {
                                    i6 = i6;
                                    cLArray = cLArray;
                                    chainReferenceM24965o.m24941s0(cLElementM24751A.m24775d());
                                }
                                i6++;
                                cLArray = cLArray;
                                i3 = 6;
                                i4 = 3;
                                i5 = 0;
                            }
                            continue;
                            i3 = 6;
                            i4 = 3;
                            i5 = 0;
                            break;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + cLElementM24752B.m24775d() + "\"");
                    return;
                case "style":
                    CLElement cLElementM24752B2 = cLObject.m24752B(str3);
                    if (cLElementM24752B2 instanceof CLArray) {
                        CLArray cLArray3 = (CLArray) cLElementM24752B2;
                        if (cLArray3.size() > 1) {
                            strM24775d = cLArray3.m24762N(i5);
                            chainReferenceM24965o.m25090x0(cLArray3.getFloat(1));
                        } else {
                            strM24775d = cLElementM24752B2.m24775d();
                        }
                    } else {
                        strM24775d = cLElementM24752B2.m24775d();
                    }
                    strM24775d.hashCode();
                    if (!strM24775d.equals("packed")) {
                        if (strM24775d.equals("spread_inside")) {
                            chainReferenceM24965o.m25088D0(State.Chain.SPREAD_INSIDE);
                        } else {
                            chainReferenceM24965o.m25088D0(State.Chain.SPREAD);
                        }
                        break;
                    } else {
                        chainReferenceM24965o.m25088D0(State.Chain.PACKED);
                        break;
                    }
                    break;
            }
            i3 = 6;
            i4 = 3;
            i5 = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    static long m24889h(String str) {
        if (!str.startsWith("#")) {
            return -1L;
        }
        String strSubstring = str.substring(1);
        if (strSubstring.length() == 6) {
            strSubstring = "FF" + strSubstring;
        }
        return Long.parseLong(strSubstring, 16);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:168:0x0279  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0139  */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x00ca. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    static void m24890i(State state, LayoutVariables layoutVariables, CLObject cLObject, ConstraintReference constraintReference, String str) throws CLParsingException {
        boolean z2;
        boolean z3;
        byte b3;
        boolean z4;
        boolean zM24968r = state.m24968r();
        boolean z5 = !zM24968r;
        CLArray cLArrayM24754D = cLObject.m24754D(str);
        if (cLArrayM24754D == null || cLArrayM24754D.size() <= 1) {
            String strM24765R = cLObject.m24765R(str);
            if (strM24765R != null) {
                ConstraintReference constraintReferenceM24956d = strM24765R.equals("parent") ? state.m24956d(State.f32730k) : state.m24956d(strM24765R);
                str.hashCode();
                switch (str) {
                    case "baseline":
                        state.m24955c(constraintReference.getKey());
                        state.m24955c(constraintReferenceM24956d.getKey());
                        constraintReference.m24855k(constraintReferenceM24956d);
                        break;
                    case "bottom":
                        constraintReference.m24865p(constraintReferenceM24956d);
                        break;
                    case "end":
                        if (zM24968r) {
                            constraintReference.m24817H(constraintReferenceM24956d);
                            break;
                        } else {
                            constraintReference.m24827R(constraintReferenceM24956d);
                            break;
                        }
                        break;
                    case "top":
                        constraintReference.m24860m0(constraintReferenceM24956d);
                        break;
                    case "start":
                        if (zM24968r) {
                            constraintReference.m24827R(constraintReferenceM24956d);
                            break;
                        } else {
                            constraintReference.m24817H(constraintReferenceM24956d);
                            break;
                        }
                        break;
                }
                return;
            }
            return;
        }
        String strM24762N = cLArrayM24754D.m24762N(0);
        String strM24764P = cLArrayM24754D.m24764P(1);
        float fM24881D = cLArrayM24754D.size() > 2 ? m24881D(state, layoutVariables.m24912a(cLArrayM24754D.m24760L(2))) : 0.0f;
        float fM24881D2 = cLArrayM24754D.size() > 3 ? m24881D(state, layoutVariables.m24912a(cLArrayM24754D.m24760L(3))) : 0.0f;
        ConstraintReference constraintReferenceM24956d2 = strM24762N.equals("parent") ? state.m24956d(State.f32730k) : state.m24956d(strM24762N);
        str.hashCode();
        switch (str) {
            case "baseline":
                constraintReference = constraintReference;
                strM24764P.hashCode();
                switch (strM24764P) {
                    case "baseline":
                        state.m24955c(constraintReference.getKey());
                        state.m24955c(constraintReferenceM24956d2.getKey());
                        constraintReference.m24855k(constraintReferenceM24956d2);
                        break;
                    case "bottom":
                        state.m24955c(constraintReference.getKey());
                        constraintReference.m24857l(constraintReferenceM24956d2);
                        break;
                    case "top":
                        state.m24955c(constraintReference.getKey());
                        constraintReference.m24859m(constraintReferenceM24956d2);
                        break;
                }
                z2 = true;
                z3 = false;
                break;
            case "circular":
                constraintReference = constraintReference;
                constraintReference.m24869r(constraintReferenceM24956d2, layoutVariables.m24912a(cLArrayM24754D.m24751A(1)), cLArrayM24754D.size() > 2 ? m24881D(state, layoutVariables.m24912a(cLArrayM24754D.m24760L(2))) : 0.0f);
                z2 = true;
                z3 = false;
                break;
            case "bottom":
                constraintReference = constraintReference;
                strM24764P.hashCode();
                switch (strM24764P) {
                    case "baseline":
                        state.m24955c(constraintReferenceM24956d2.getKey());
                        constraintReference.m24863o(constraintReferenceM24956d2);
                        break;
                    case "bottom":
                        constraintReference.m24865p(constraintReferenceM24956d2);
                        break;
                    case "top":
                        constraintReference.m24867q(constraintReferenceM24956d2);
                        break;
                }
                z2 = true;
                z3 = false;
                break;
            case "end":
                z2 = zM24968r;
                z3 = true;
                break;
            case "top":
                strM24764P.hashCode();
                switch (strM24764P) {
                    case "baseline":
                        constraintReference = constraintReference;
                        state.m24955c(constraintReferenceM24956d2.getKey());
                        constraintReference.m24856k0(constraintReferenceM24956d2);
                        break;
                    case "bottom":
                        constraintReference = constraintReference;
                        constraintReference.m24858l0(constraintReferenceM24956d2);
                        break;
                    case "top":
                        constraintReference = constraintReference;
                        constraintReference.m24860m0(constraintReferenceM24956d2);
                        break;
                    default:
                        constraintReference = constraintReference;
                        break;
                }
                z2 = true;
                z3 = false;
                break;
            case "left":
                z2 = true;
                z3 = true;
                break;
            case "right":
                z2 = false;
                z3 = true;
                break;
            case "start":
                z2 = z5;
                z3 = true;
                break;
            default:
                constraintReference = constraintReference;
                z2 = true;
                z3 = false;
                break;
        }
        if (z3) {
            strM24764P.hashCode();
            switch (strM24764P.hashCode()) {
                case 100571:
                    if (!strM24764P.equals(TtmlNode.END)) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 3317767:
                    if (!strM24764P.equals(TtmlNode.LEFT)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 108511772:
                    if (!strM24764P.equals(TtmlNode.RIGHT)) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 109757538:
                    if (!strM24764P.equals("start")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    z4 = zM24968r;
                    break;
                case 1:
                default:
                    z4 = true;
                    break;
                case 2:
                    z4 = false;
                    break;
                case 3:
                    z4 = z5;
                    break;
            }
            if (z2) {
                if (z4) {
                    constraintReference.m24817H(constraintReferenceM24956d2);
                } else {
                    constraintReference.m24818I(constraintReferenceM24956d2);
                }
            } else if (z4) {
                constraintReference.m24826Q(constraintReferenceM24956d2);
            } else {
                constraintReference.m24827R(constraintReferenceM24956d2);
            }
        }
        constraintReference.mo24820K(Float.valueOf(fM24881D)).m24822M(Float.valueOf(fM24881D2));
    }

    /* JADX INFO: renamed from: j */
    static void m24891j(CoreMotionScene coreMotionScene, CLObject cLObject) throws CLParsingException {
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str : arrayListM24767T) {
            CLObject cLObjectM24758H = cLObject.m24758H(str);
            String strM24765R = cLObjectM24758H.m24765R("Extends");
            if (strM24765R == null || strM24765R.isEmpty()) {
                coreMotionScene.mo24095e(str, cLObjectM24758H.mo24750x());
            } else {
                String strMo24098o = coreMotionScene.mo24098o(strM24765R);
                if (strMo24098o != null) {
                    CLObject cLObjectM24799d = CLParser.m24799d(strMo24098o);
                    ArrayList<String> arrayListM24767T2 = cLObjectM24758H.m24767T();
                    if (arrayListM24767T2 != null) {
                        for (String str2 : arrayListM24767T2) {
                            CLElement cLElementM24752B = cLObjectM24758H.m24752B(str2);
                            if (cLElementM24752B instanceof CLObject) {
                                m24885d(cLObjectM24799d, str2, (CLObject) cLElementM24752B);
                            }
                        }
                        coreMotionScene.mo24095e(str, cLObjectM24799d.mo24750x());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    static void m24892k(CLObject cLObject, ConstraintReference constraintReference, String str) throws CLParsingException {
        ArrayList<String> arrayListM24767T;
        CLObject cLObjectM24759I = cLObject.m24759I(str);
        if (cLObjectM24759I == null || (arrayListM24767T = cLObjectM24759I.m24767T()) == null) {
            return;
        }
        for (String str2 : arrayListM24767T) {
            CLElement cLElementM24752B = cLObjectM24759I.m24752B(str2);
            if (cLElementM24752B instanceof CLNumber) {
                constraintReference.m24846f(str2, cLElementM24752B.mo24778h());
            } else if (cLElementM24752B instanceof CLString) {
                long jM24889h = m24889h(cLElementM24752B.m24775d());
                if (jM24889h != -1) {
                    constraintReference.m24844e(str2, (int) jM24889h);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    static Dimension m24893l(CLObject cLObject, String str, State state, CorePixelDp corePixelDp) throws CLParsingException {
        CLElement cLElementM24752B = cLObject.m24752B(str);
        Dimension dimensionM24920b = Dimension.m24920b(0);
        if (cLElementM24752B instanceof CLString) {
            return m24894m(cLElementM24752B.m24775d());
        }
        if (cLElementM24752B instanceof CLNumber) {
            return Dimension.m24920b(state.mo24260e(Float.valueOf(corePixelDp.mo24362a(cLObject.m24755E(str)))));
        }
        if (!(cLElementM24752B instanceof CLObject)) {
            return dimensionM24920b;
        }
        CLObject cLObject2 = (CLObject) cLElementM24752B;
        String strM24765R = cLObject2.m24765R("value");
        if (strM24765R != null) {
            dimensionM24920b = m24894m(strM24765R);
        }
        CLElement cLElementM24761M = cLObject2.m24761M("min");
        if (cLElementM24761M != null) {
            if (cLElementM24761M instanceof CLNumber) {
                dimensionM24920b.m24934o(state.mo24260e(Float.valueOf(corePixelDp.mo24362a(((CLNumber) cLElementM24761M).mo24778h()))));
            } else if (cLElementM24761M instanceof CLString) {
                dimensionM24920b.m24935p(Dimension.f32706j);
            }
        }
        CLElement cLElementM24761M2 = cLObject2.m24761M(AppLovinMediationProvider.MAX);
        if (cLElementM24761M2 == null) {
            return dimensionM24920b;
        }
        if (cLElementM24761M2 instanceof CLNumber) {
            dimensionM24920b.m24932m(state.mo24260e(Float.valueOf(corePixelDp.mo24362a(((CLNumber) cLElementM24761M2).mo24778h()))));
            return dimensionM24920b;
        }
        if (!(cLElementM24761M2 instanceof CLString)) {
            return dimensionM24920b;
        }
        dimensionM24920b.m24933n(Dimension.f32706j);
        return dimensionM24920b;
    }

    /* JADX INFO: renamed from: m */
    static Dimension m24894m(String str) {
        Dimension dimensionM24920b = Dimension.m24920b(0);
        str.hashCode();
        switch (str) {
            case "preferWrap":
                return Dimension.m24925g(Dimension.f32706j);
            case "parent":
                return Dimension.m24922d();
            case "spread":
                return Dimension.m24925g(Dimension.f32707k);
            case "wrap":
                return Dimension.m24926h();
            default:
                if (str.endsWith("%")) {
                    return Dimension.m24923e(0, Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f).m24938s(0);
                }
                return str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER) ? Dimension.m24924f(str).m24939t(Dimension.f32707k) : dimensionM24920b;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x022b  */
    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0293  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:150:0x0334  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:191:0x03fe  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    private static void m24895n(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) throws CLParsingException {
        byte b3;
        String strM24775d;
        String strM24762N;
        String strM24762N2;
        Float fValueOf;
        String strM24775d2;
        String strM24762N3;
        String strM24762N4;
        float fMo24779l;
        float f3;
        float f4;
        float f5;
        Float fValueOf2;
        float f6;
        float fM24881D;
        float f7;
        float f8;
        int i3 = 4;
        FlowReference flowReferenceM24959i = state.m24959i(str2, str.charAt(0) == 'v');
        for (String str3 : cLObject.m24767T()) {
            str3.hashCode();
            switch (str3.hashCode()) {
                case -1254185091:
                    if (str3.equals("hAlign")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1237307863:
                    if (str3.equals("hStyle")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1198076529:
                    if (str3.equals("hFlowBias")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -853376977:
                    if (str3.equals("vAlign")) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -836499749:
                    if (str3.equals("vStyle")) {
                        b3 = 4;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -806339567:
                    if (str3.equals("padding")) {
                        b3 = 5;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -732635235:
                    if (str3.equals("vFlowBias")) {
                        b3 = 6;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -567445985:
                    if (str3.equals("contains")) {
                        b3 = 7;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -488900360:
                    if (str3.equals("maxElement")) {
                        b3 = 8;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3169614:
                    if (str3.equals("hGap")) {
                        b3 = 9;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3575610:
                    if (str3.equals("type")) {
                        b3 = 10;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3586688:
                    if (str3.equals("vGap")) {
                        b3 = Ascii.f52493VT;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3657802:
                    if (str3.equals("wrap")) {
                        b3 = Ascii.f52482FF;
                    } else {
                        b3 = -1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    String strM24775d3 = cLObject.m24752B(str3).m24775d();
                    strM24775d3.hashCode();
                    if (strM24775d3.equals(TtmlNode.END)) {
                        flowReferenceM24959i.m25094B0(1);
                    } else if (strM24775d3.equals("start")) {
                        flowReferenceM24959i.m25094B0(0);
                    } else {
                        flowReferenceM24959i.m25094B0(2);
                    }
                    break;
                case 1:
                    CLElement cLElementM24752B = cLObject.m24752B(str3);
                    if (cLElementM24752B instanceof CLArray) {
                        CLArray cLArray = (CLArray) cLElementM24752B;
                        if (cLArray.size() > 1) {
                            strM24762N = cLArray.m24762N(0);
                            strM24775d = cLArray.m24762N(1);
                            strM24762N2 = cLArray.size() > 2 ? cLArray.m24762N(2) : "";
                        } else {
                            strM24775d = cLElementM24752B.m24775d();
                            strM24762N = "";
                            strM24762N2 = strM24762N;
                        }
                    } else {
                        strM24775d = cLElementM24752B.m24775d();
                        strM24762N = "";
                        strM24762N2 = strM24762N;
                    }
                    if (!strM24775d.equals("")) {
                        flowReferenceM24959i.m25096D0(State.Chain.m24978b(strM24775d));
                    }
                    if (!strM24762N.equals("")) {
                        flowReferenceM24959i.m25113y0(State.Chain.m24978b(strM24762N));
                    }
                    if (!strM24762N2.equals("")) {
                        flowReferenceM24959i.m25098F0(State.Chain.m24978b(strM24762N2));
                    }
                    break;
                case 2:
                    CLElement cLElementM24752B2 = cLObject.m24752B(str3);
                    Float fValueOf3 = Float.valueOf(0.5f);
                    Float fValueOf4 = Float.valueOf(0.5f);
                    if (cLElementM24752B2 instanceof CLArray) {
                        CLArray cLArray2 = (CLArray) cLElementM24752B2;
                        if (cLArray2.size() > 1) {
                            fValueOf3 = Float.valueOf(cLArray2.getFloat(0));
                            fValueOf = Float.valueOf(cLArray2.getFloat(1));
                            if (cLArray2.size() > 2) {
                                fValueOf4 = Float.valueOf(cLArray2.getFloat(2));
                            }
                        } else {
                            fValueOf = Float.valueOf(cLElementM24752B2.mo24778h());
                        }
                    } else {
                        fValueOf = Float.valueOf(cLElementM24752B2.mo24778h());
                    }
                    flowReferenceM24959i.m24815F(fValueOf.floatValue());
                    if (fValueOf3.floatValue() != 0.5f) {
                        flowReferenceM24959i.m25112x0(fValueOf3.floatValue());
                    }
                    if (fValueOf4.floatValue() != 0.5f) {
                        flowReferenceM24959i.m25097E0(fValueOf4.floatValue());
                    }
                    break;
                case 3:
                    String strM24775d4 = cLObject.m24752B(str3).m24775d();
                    strM24775d4.hashCode();
                    switch (strM24775d4) {
                        case "baseline":
                            flowReferenceM24959i.m25107O0(3);
                            break;
                        case "bottom":
                            flowReferenceM24959i.m25107O0(1);
                            break;
                        case "top":
                            flowReferenceM24959i.m25107O0(0);
                            break;
                        default:
                            flowReferenceM24959i.m25107O0(2);
                            break;
                    }
                    break;
                case 4:
                    CLElement cLElementM24752B3 = cLObject.m24752B(str3);
                    if (cLElementM24752B3 instanceof CLArray) {
                        CLArray cLArray3 = (CLArray) cLElementM24752B3;
                        if (cLArray3.size() > 1) {
                            strM24762N3 = cLArray3.m24762N(0);
                            strM24775d2 = cLArray3.m24762N(1);
                            strM24762N4 = cLArray3.size() > 2 ? cLArray3.m24762N(2) : "";
                        } else {
                            strM24775d2 = cLElementM24752B3.m24775d();
                            strM24762N3 = "";
                            strM24762N4 = strM24762N3;
                        }
                    } else {
                        strM24775d2 = cLElementM24752B3.m24775d();
                        strM24762N3 = "";
                        strM24762N4 = strM24762N3;
                    }
                    if (!strM24775d2.equals("")) {
                        flowReferenceM24959i.m25109Q0(State.Chain.m24978b(strM24775d2));
                    }
                    if (!strM24762N3.equals("")) {
                        flowReferenceM24959i.m25093A0(State.Chain.m24978b(strM24762N3));
                    }
                    if (!strM24762N4.equals("")) {
                        flowReferenceM24959i.m25100H0(State.Chain.m24978b(strM24762N4));
                    }
                    break;
                case 5:
                    CLElement cLElementM24752B4 = cLObject.m24752B(str3);
                    if (cLElementM24752B4 instanceof CLArray) {
                        CLArray cLArray4 = (CLArray) cLElementM24752B4;
                        if (cLArray4.size() > 1) {
                            fMo24779l = cLArray4.getInt(0);
                            f5 = cLArray4.getInt(1);
                            if (cLArray4.size() > 2) {
                                f4 = cLArray4.getInt(2);
                                try {
                                    f3 = ((CLArray) cLElementM24752B4).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f3 = 0.0f;
                                }
                            } else {
                                f4 = fMo24779l;
                                f3 = f5;
                            }
                        } else {
                            fMo24779l = cLElementM24752B4.mo24779l();
                            f3 = fMo24779l;
                            f4 = f3;
                            f5 = f4;
                        }
                    } else {
                        fMo24779l = cLElementM24752B4.mo24779l();
                        f3 = fMo24779l;
                        f4 = f3;
                        f5 = f4;
                    }
                    flowReferenceM24959i.m25104L0(Math.round(m24881D(state, fMo24779l)));
                    flowReferenceM24959i.m25106N0(Math.round(m24881D(state, f5)));
                    flowReferenceM24959i.m25105M0(Math.round(m24881D(state, f4)));
                    flowReferenceM24959i.m25103K0(Math.round(m24881D(state, f3)));
                    break;
                case 6:
                    CLElement cLElementM24752B5 = cLObject.m24752B(str3);
                    Float fValueOf5 = Float.valueOf(0.5f);
                    Float fValueOf6 = Float.valueOf(0.5f);
                    if (cLElementM24752B5 instanceof CLArray) {
                        CLArray cLArray5 = (CLArray) cLElementM24752B5;
                        if (cLArray5.size() > 1) {
                            fValueOf5 = Float.valueOf(cLArray5.getFloat(0));
                            fValueOf2 = Float.valueOf(cLArray5.getFloat(1));
                            if (cLArray5.size() > 2) {
                                fValueOf6 = Float.valueOf(cLArray5.getFloat(2));
                            }
                        } else {
                            fValueOf2 = Float.valueOf(cLElementM24752B5.mo24778h());
                        }
                    } else {
                        fValueOf2 = Float.valueOf(cLElementM24752B5.mo24778h());
                    }
                    try {
                        flowReferenceM24959i.m24868q0(fValueOf2.floatValue());
                        if (fValueOf5.floatValue() != 0.5f) {
                            flowReferenceM24959i.m25114z0(fValueOf5.floatValue());
                        }
                        if (fValueOf6.floatValue() != 0.5f) {
                            flowReferenceM24959i.m25099G0(fValueOf6.floatValue());
                        }
                    } catch (NumberFormatException unused2) {
                    }
                    break;
                case 7:
                    CLElement cLElementM24752B6 = cLObject.m24752B(str3);
                    if (cLElementM24752B6 instanceof CLArray) {
                        CLArray cLArray6 = (CLArray) cLElementM24752B6;
                        if (cLArray6.size() >= 1) {
                            int i4 = 0;
                            while (i4 < cLArray6.size()) {
                                CLElement cLElementM24751A = cLArray6.m24751A(i4);
                                if (cLElementM24751A instanceof CLArray) {
                                    CLArray cLArray7 = (CLArray) cLElementM24751A;
                                    if (cLArray7.size() > 0) {
                                        String strM24775d5 = cLArray7.m24751A(0).m24775d();
                                        int size = cLArray7.size();
                                        if (size != 2) {
                                            if (size == 3) {
                                                f8 = cLArray7.getFloat(1);
                                                fM24881D = m24881D(state, cLArray7.getFloat(2));
                                                f7 = fM24881D;
                                            } else if (size != i3) {
                                                fM24881D = Float.NaN;
                                                f6 = Float.NaN;
                                            } else {
                                                f8 = cLArray7.getFloat(1);
                                                float fM24881D2 = m24881D(state, cLArray7.getFloat(2));
                                                fM24881D = m24881D(state, cLArray7.getFloat(3));
                                                f7 = fM24881D2;
                                            }
                                            f6 = f8;
                                            flowReferenceM24959i.m25111w0(strM24775d5, f6, f7, fM24881D);
                                        } else {
                                            f6 = cLArray7.getFloat(1);
                                            fM24881D = Float.NaN;
                                        }
                                        f7 = Float.NaN;
                                        flowReferenceM24959i.m25111w0(strM24775d5, f6, f7, fM24881D);
                                    }
                                } else {
                                    flowReferenceM24959i.m24941s0(cLElementM24751A.m24775d());
                                }
                                i4++;
                                i3 = 4;
                            }
                            break;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + cLElementM24752B6.m24775d() + "\"");
                    return;
                case 8:
                    flowReferenceM24959i.m25101I0(cLObject.m24752B(str3).mo24779l());
                    break;
                case 9:
                    flowReferenceM24959i.m25095C0(cLObject.m24752B(str3).mo24779l());
                    break;
                case 10:
                    if (cLObject.m24752B(str3).m24775d().equals("hFlow")) {
                        flowReferenceM24959i.m25102J0(0);
                    } else {
                        flowReferenceM24959i.m25102J0(1);
                    }
                    break;
                case 11:
                    flowReferenceM24959i.m25108P0(cLObject.m24752B(str3).mo24779l());
                    break;
                case 12:
                    flowReferenceM24959i.m25110R0(State.Wrap.m24983b(cLObject.m24752B(str3).m24775d()));
                    break;
                default:
                    m24882a(state, layoutVariables, state.m24956d(str2), cLObject, str3);
                    break;
            }
            i3 = 4;
        }
    }

    /* JADX INFO: renamed from: o */
    static void m24896o(State state, LayoutVariables layoutVariables, CLObject cLObject) throws CLParsingException {
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str : arrayListM24767T) {
            CLElement cLElementM24752B = cLObject.m24752B(str);
            ArrayList arrayListM24913b = layoutVariables.m24913b(str);
            if (arrayListM24913b != null && (cLElementM24752B instanceof CLObject)) {
                Iterator it = arrayListM24913b.iterator();
                while (it.hasNext()) {
                    m24879B(state, layoutVariables, (String) it.next(), (CLObject) cLElementM24752B);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01f0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: p */
    private static void m24897p(String str, State state, String str2, LayoutVariables layoutVariables, CLObject cLObject) throws CLParsingException {
        float fMo24779l;
        float f3;
        float f4;
        float f5;
        int iMo24779l;
        GridReference gridReferenceM24960j = state.m24960j(str2, str);
        for (String str3 : cLObject.m24767T()) {
            str3.hashCode();
            byte b3 = -1;
            switch (str3.hashCode()) {
                case -1439500848:
                    if (str3.equals("orientation")) {
                        b3 = 0;
                    }
                    break;
                case -806339567:
                    if (str3.equals("padding")) {
                        b3 = 1;
                    }
                    break;
                case -567445985:
                    if (str3.equals("contains")) {
                        b3 = 2;
                    }
                    break;
                case 3169614:
                    if (str3.equals("hGap")) {
                        b3 = 3;
                    }
                    break;
                case 3506649:
                    if (str3.equals("rows")) {
                        b3 = 4;
                    }
                    break;
                case 3586688:
                    if (str3.equals("vGap")) {
                        b3 = 5;
                    }
                    break;
                case 97513095:
                    if (str3.equals("flags")) {
                        b3 = 6;
                    }
                    break;
                case 109497044:
                    if (str3.equals("skips")) {
                        b3 = 7;
                    }
                    break;
                case 109638249:
                    if (str3.equals("spans")) {
                        b3 = 8;
                    }
                    break;
                case 144441793:
                    if (str3.equals("rowWeights")) {
                        b3 = 9;
                    }
                    break;
                case 949721053:
                    if (str3.equals("columns")) {
                        b3 = 10;
                    }
                    break;
                case 2033353925:
                    if (str3.equals("columnWeights")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    gridReferenceM24960j.m25116B0(cLObject.m24752B(str3).mo24779l());
                    break;
                case 1:
                    CLElement cLElementM24752B = cLObject.m24752B(str3);
                    if (cLElementM24752B instanceof CLArray) {
                        CLArray cLArray = (CLArray) cLElementM24752B;
                        if (cLArray.size() > 1) {
                            fMo24779l = cLArray.getInt(0);
                            f5 = cLArray.getInt(1);
                            if (cLArray.size() > 2) {
                                f4 = cLArray.getInt(2);
                                try {
                                    f3 = ((CLArray) cLElementM24752B).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f3 = 0.0f;
                                }
                            } else {
                                f4 = fMo24779l;
                                f3 = f5;
                            }
                        } else {
                            fMo24779l = cLElementM24752B.mo24779l();
                            f3 = fMo24779l;
                            f4 = f3;
                            f5 = f4;
                        }
                    } else {
                        fMo24779l = cLElementM24752B.mo24779l();
                        f3 = fMo24779l;
                        f4 = f3;
                        f5 = f4;
                    }
                    gridReferenceM24960j.m25119E0(Math.round(m24881D(state, fMo24779l)));
                    gridReferenceM24960j.m25120F0(Math.round(m24881D(state, f5)));
                    gridReferenceM24960j.m25118D0(Math.round(m24881D(state, f4)));
                    gridReferenceM24960j.m25117C0(Math.round(m24881D(state, f3)));
                    break;
                case 2:
                    CLArray cLArrayM24754D = cLObject.m24754D(str3);
                    if (cLArrayM24754D != null) {
                        for (int i3 = 0; i3 < cLArrayM24754D.size(); i3++) {
                            gridReferenceM24960j.m24941s0(state.m24956d(cLArrayM24754D.m24751A(i3).m24775d()));
                        }
                    }
                    break;
                case 3:
                    gridReferenceM24960j.m25115A0(m24881D(state, cLObject.m24752B(str3).mo24778h()));
                    break;
                case 4:
                    int iMo24779l2 = cLObject.m24752B(str3).mo24779l();
                    if (iMo24779l2 > 0) {
                        gridReferenceM24960j.m25122H0(iMo24779l2);
                    }
                    break;
                case 5:
                    gridReferenceM24960j.m25125K0(m24881D(state, cLObject.m24752B(str3).mo24778h()));
                    break;
                case 6:
                    String strM24775d = "";
                    try {
                        CLElement cLElementM24752B2 = cLObject.m24752B(str3);
                        if (cLElementM24752B2 instanceof CLNumber) {
                            iMo24779l = cLElementM24752B2.mo24779l();
                        } else {
                            strM24775d = cLElementM24752B2.m24775d();
                            iMo24779l = 0;
                        }
                    } catch (Exception e3) {
                        System.err.println("Error parsing grid flags " + e3);
                    }
                    if (strM24775d == null || strM24775d.isEmpty()) {
                        gridReferenceM24960j.m25128y0(iMo24779l);
                    } else {
                        gridReferenceM24960j.m25129z0(strM24775d);
                    }
                    break;
                case 7:
                    String strM24775d2 = cLObject.m24752B(str3).m24775d();
                    if (strM24775d2 != null && strM24775d2.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                        gridReferenceM24960j.m25123I0(strM24775d2);
                    }
                    break;
                case 8:
                    String strM24775d3 = cLObject.m24752B(str3).m24775d();
                    if (strM24775d3 != null && strM24775d3.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                        gridReferenceM24960j.m25124J0(strM24775d3);
                    }
                    break;
                case 9:
                    String strM24775d4 = cLObject.m24752B(str3).m24775d();
                    if (strM24775d4 != null && strM24775d4.contains(StringUtils.COMMA)) {
                        gridReferenceM24960j.m25121G0(strM24775d4);
                    }
                    break;
                case 10:
                    int iMo24779l3 = cLObject.m24752B(str3).mo24779l();
                    if (iMo24779l3 > 0) {
                        gridReferenceM24960j.m25127x0(iMo24779l3);
                    }
                    break;
                case 11:
                    String strM24775d5 = cLObject.m24752B(str3).m24775d();
                    if (strM24775d5 != null && strM24775d5.contains(StringUtils.COMMA)) {
                        gridReferenceM24960j.m25126w0(strM24775d5);
                    }
                    break;
                default:
                    m24882a(state, layoutVariables, state.m24956d(str2), cLObject, str3);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    static void m24898q(int i3, State state, CLArray cLArray) throws CLParsingException {
        CLObject cLObject;
        String strM24765R;
        CLElement cLElementM24751A = cLArray.m24751A(1);
        if ((cLElementM24751A instanceof CLObject) && (strM24765R = (cLObject = (CLObject) cLElementM24751A).m24765R("id")) != null) {
            m24899r(i3, state, strM24765R, cLObject);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x0087. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x0104. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:17:0x003d for B:42:0x0087 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:17:0x003d for B:74:0x0104 already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:104:0x010f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: r */
    static void m24899r(int r18, androidx.constraintlayout.core.state.State r19, java.lang.String r20, androidx.constraintlayout.core.parser.CLObject r21) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.ConstraintSetParser.m24899r(int, androidx.constraintlayout.core.state.State, java.lang.String, androidx.constraintlayout.core.parser.CLObject):void");
    }

    /* JADX INFO: renamed from: s */
    static void m24900s(CoreMotionScene coreMotionScene, CLObject cLObject) {
        String strM24765R = cLObject.m24765R("export");
        if (strM24765R != null) {
            coreMotionScene.mo24244r(strM24765R);
        }
    }

    /* JADX INFO: renamed from: t */
    static void m24901t(State state, LayoutVariables layoutVariables, CLArray cLArray) throws CLParsingException {
        for (int i3 = 0; i3 < cLArray.size(); i3++) {
            CLElement cLElementM24751A = cLArray.m24751A(i3);
            if (cLElementM24751A instanceof CLArray) {
                CLArray cLArray2 = (CLArray) cLElementM24751A;
                if (cLArray2.size() > 1) {
                    String strM24762N = cLArray2.m24762N(0);
                    strM24762N.hashCode();
                    switch (strM24762N) {
                        case "vGuideline":
                            m24898q(1, state, cLArray2);
                            break;
                        case "hChain":
                            m24887f(0, state, layoutVariables, cLArray2);
                            break;
                        case "vChain":
                            m24887f(1, state, layoutVariables, cLArray2);
                            break;
                        case "hGuideline":
                            m24898q(0, state, cLArray2);
                            break;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m24902u(String str, State state, LayoutVariables layoutVariables) {
        try {
            m24880C(CLParser.m24799d(str), state, layoutVariables);
        } catch (CLParsingException e3) {
            System.err.println("Error parsing JSON " + e3);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m24903v(String str, Transition transition, int i3) {
        CLObject cLObjectM24759I;
        try {
            CLObject cLObjectM24799d = CLParser.m24799d(str);
            ArrayList<String> arrayListM24767T = cLObjectM24799d.m24767T();
            if (arrayListM24767T == null) {
                return;
            }
            for (String str2 : arrayListM24767T) {
                CLElement cLElementM24752B = cLObjectM24799d.m24752B(str2);
                if ((cLElementM24752B instanceof CLObject) && (cLObjectM24759I = ((CLObject) cLElementM24752B).m24759I("custom")) != null) {
                    for (String str3 : cLObjectM24759I.m24767T()) {
                        CLElement cLElementM24752B2 = cLObjectM24759I.m24752B(str3);
                        if (cLElementM24752B2 instanceof CLNumber) {
                            transition.m25000g(i3, str2, str3, cLElementM24752B2.mo24778h());
                        } else if (cLElementM24752B2 instanceof CLString) {
                            long jM24889h = m24889h(cLElementM24752B2.m24775d());
                            if (jM24889h != -1) {
                                transition.m24999f(i3, str2, str3, (int) jM24889h);
                            }
                        }
                    }
                }
            }
        } catch (CLParsingException e3) {
            System.err.println("Error parsing JSON " + e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX INFO: renamed from: w */
    private static void m24904w(CLElement cLElement, ConstraintReference constraintReference) throws CLParsingException {
        if (cLElement instanceof CLObject) {
            CLObject cLObject = (CLObject) cLElement;
            TypedBundle typedBundle = new TypedBundle();
            ArrayList<String> arrayListM24767T = cLObject.m24767T();
            if (arrayListM24767T == null) {
                return;
            }
            for (String str : arrayListM24767T) {
                str.hashCode();
                switch (str) {
                    case "stagger":
                        typedBundle.m24728a(600, cLObject.m24755E(str));
                        break;
                    case "easing":
                        typedBundle.m24730c(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, cLObject.m24763O(str));
                        break;
                    case "quantize":
                        CLElement cLElementM24752B = cLObject.m24752B(str);
                        if (!(cLElementM24752B instanceof CLArray)) {
                            typedBundle.m24729b(610, cLObject.m24757G(str));
                            break;
                        } else {
                            CLArray cLArray = (CLArray) cLElementM24752B;
                            int size = cLArray.size();
                            if (size > 0) {
                                typedBundle.m24729b(610, cLArray.getInt(0));
                                if (size > 1) {
                                    typedBundle.m24730c(IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER, cLArray.m24762N(1));
                                    if (size > 2) {
                                        typedBundle.m24728a(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, cLArray.getFloat(2));
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "pathArc":
                        String strM24763O = cLObject.m24763O(str);
                        int iM24883b = m24883b(strM24763O, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                        if (iM24883b != -1) {
                            typedBundle.m24729b(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, iM24883b);
                            break;
                        } else {
                            System.err.println(cLObject.m24780m() + " pathArc = '" + strM24763O + "'");
                            break;
                        }
                        break;
                    case "relativeTo":
                        typedBundle.m24730c(IronSourceError.ERROR_BN_LOAD_EXCEPTION, cLObject.m24763O(str));
                        break;
                }
            }
            constraintReference.f32664l0 = typedBundle;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX INFO: renamed from: x */
    public static void m24905x(CoreMotionScene coreMotionScene, String str) {
        byte b3;
        try {
            CLObject cLObjectM24799d = CLParser.m24799d(str);
            ArrayList<String> arrayListM24767T = cLObjectM24799d.m24767T();
            if (arrayListM24767T == null) {
                return;
            }
            for (String str2 : arrayListM24767T) {
                CLElement cLElementM24752B = cLObjectM24799d.m24752B(str2);
                if (cLElementM24752B instanceof CLObject) {
                    CLObject cLObject = (CLObject) cLElementM24752B;
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -2137403731) {
                        if (iHashCode != -241441378) {
                            if (iHashCode == 1101852654 && str2.equals("ConstraintSets")) {
                                b3 = 0;
                            } else {
                                b3 = -1;
                            }
                        } else if (str2.equals("Transitions")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                    } else if (str2.equals("Header")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    if (b3 == 0) {
                        m24891j(coreMotionScene, cLObject);
                    } else if (b3 == 1) {
                        m24906y(coreMotionScene, cLObject);
                    } else if (b3 == 2) {
                        m24900s(coreMotionScene, cLObject);
                    }
                }
            }
        } catch (CLParsingException e3) {
            System.err.println("Error parsing JSON " + e3);
        }
    }

    /* JADX INFO: renamed from: y */
    static void m24906y(CoreMotionScene coreMotionScene, CLObject cLObject) {
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str : arrayListM24767T) {
            coreMotionScene.mo24094d(str, cLObject.m24758H(str).mo24750x());
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m24907z(State state, LayoutVariables layoutVariables, CLObject cLObject) throws CLParsingException {
        ArrayList<String> arrayListM24767T = cLObject.m24767T();
        if (arrayListM24767T == null) {
            return;
        }
        for (String str : arrayListM24767T) {
            CLElement cLElementM24752B = cLObject.m24752B(str);
            if (cLElementM24752B instanceof CLNumber) {
                layoutVariables.m24916e(str, cLElementM24752B.mo24779l());
            } else if (cLElementM24752B instanceof CLObject) {
                CLObject cLObject2 = (CLObject) cLElementM24752B;
                if (cLObject2.m24766S("from") && cLObject2.m24766S("to")) {
                    layoutVariables.m24915d(str, layoutVariables.m24912a(cLObject2.m24752B("from")), layoutVariables.m24912a(cLObject2.m24752B("to")), 1.0f, cLObject2.m24765R("prefix"), cLObject2.m24765R("postfix"));
                } else if (cLObject2.m24766S("from") && cLObject2.m24766S("step")) {
                    layoutVariables.m24914c(str, layoutVariables.m24912a(cLObject2.m24752B("from")), layoutVariables.m24912a(cLObject2.m24752B("step")));
                } else if (cLObject2.m24766S("ids")) {
                    CLArray cLArrayM24753C = cLObject2.m24753C("ids");
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < cLArrayM24753C.size(); i3++) {
                        arrayList.add(cLArrayM24753C.m24762N(i3));
                    }
                    layoutVariables.m24917f(str, arrayList);
                } else if (cLObject2.m24766S("tag")) {
                    layoutVariables.m24917f(str, state.m24961k(cLObject2.m24763O("tag")));
                }
            }
        }
    }
}
