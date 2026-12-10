package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.parser.CLArray;
import androidx.constraintlayout.core.parser.CLContainer;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParsingException;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import java.lang.reflect.Array;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes14.dex */
public class TransitionParser {
    /* JADX INFO: renamed from: a */
    private static int m25050a(String str, String... strArr) {
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3].equals(str)) {
                return i3;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static void m25051b(TypedBundle typedBundle, int i3, String str, String... strArr) {
        for (int i4 = 0; i4 < strArr.length; i4++) {
            if (strArr[i4].equals(str)) {
                typedBundle.m24729b(i3, i4);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25052c(CLObject cLObject, Transition transition) throws CLParsingException {
        transition.m24995K();
        String strM24765R = cLObject.m24765R("pathMotionArc");
        TypedBundle typedBundle = new TypedBundle();
        boolean z2 = true;
        boolean z3 = false;
        if (strM24765R != null) {
            switch (strM24765R) {
                case "startVertical":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 1);
                    break;
                case "startHorizontal":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 2);
                    break;
                case "flip":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 3);
                    break;
                case "none":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 0);
                    break;
                case "above":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 5);
                    break;
                case "below":
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, 4);
                    break;
            }
            z3 = true;
        }
        String strM24765R2 = cLObject.m24765R("interpolator");
        if (strM24765R2 != null) {
            typedBundle.m24730c(IronSourceError.ERROR_NT_LOAD_EXCEPTION, strM24765R2);
            z3 = true;
        }
        float fM24756F = cLObject.m24756F("staggered");
        if (Float.isNaN(fM24756F)) {
            z2 = z3;
        } else {
            typedBundle.m24728a(IronSourceError.ERROR_NT_LOAD_NO_FILL, fM24756F);
        }
        if (z2) {
            transition.m24997M(typedBundle);
        }
        CLObject cLObjectM24759I = cLObject.m24759I("onSwipe");
        if (cLObjectM24759I != null) {
            m25057h(cLObjectM24759I, transition);
        }
        m25055f(cLObject, transition);
    }

    /* JADX INFO: renamed from: d */
    private static void m25053d(CLObject cLObject, Transition transition) throws CLParsingException {
        CLArray cLArrayM24754D;
        CustomVariable[][] customVariableArr;
        CLObject cLObject2;
        int i3;
        int i4 = 1;
        CLArray cLArrayM24754D2 = cLObject.m24754D("target");
        if (cLArrayM24754D2 == null || (cLArrayM24754D = cLObject.m24754D(AbstractC16378b.JSON_KEY_FRAME_ADS)) == null) {
            return;
        }
        String strM24765R = cLObject.m24765R("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha"};
        int[] iArr = {311, 312, 304, 305, 306, 308, 309, 310, 303};
        boolean[] zArr = {false, false, true, true, true, false, false, false, false};
        int size = cLArrayM24754D.size();
        TypedBundle[] typedBundleArr = new TypedBundle[size];
        for (int i5 = 0; i5 < cLArrayM24754D.size(); i5++) {
            typedBundleArr[i5] = new TypedBundle();
        }
        int i6 = 0;
        for (int i7 = 9; i6 < i7; i7 = 9) {
            String str = strArr[i6];
            int i8 = iArr[i6];
            boolean z2 = zArr[i6];
            CLArray cLArrayM24754D3 = cLObject.m24754D(str);
            if (cLArrayM24754D3 != null && cLArrayM24754D3.size() != size) {
                throw new CLParsingException("incorrect size for " + str + " array, not matching targets array!", cLObject);
            }
            if (cLArrayM24754D3 != null) {
                for (int i9 = 0; i9 < size; i9++) {
                    float fMo24362a = cLArrayM24754D3.getFloat(i9);
                    if (z2) {
                        fMo24362a = transition.f32804k.mo24362a(fMo24362a);
                    }
                    typedBundleArr[i9].m24728a(i8, fMo24362a);
                    i4 = 1;
                }
            } else {
                float fM24756F = cLObject.m24756F(str);
                if (!Float.isNaN(fM24756F)) {
                    if (z2) {
                        fM24756F = transition.f32804k.mo24362a(fM24756F);
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        typedBundleArr[i10].m24728a(i8, fM24756F);
                    }
                }
                i4 = 1;
            }
            i6 += i4;
        }
        CLElement cLElementM24761M = cLObject.m24761M("custom");
        if (cLElementM24761M == null || !(cLElementM24761M instanceof CLObject)) {
            customVariableArr = null;
        } else {
            CLObject cLObject3 = (CLObject) cLElementM24761M;
            int size2 = cLObject3.size();
            customVariableArr = (CustomVariable[][]) Array.newInstance((Class<?>) CustomVariable.class, cLArrayM24754D.size(), size2);
            int i11 = 0;
            while (i11 < size2) {
                CLKey cLKey = (CLKey) cLObject3.m24751A(i11);
                String strM24775d = cLKey.m24775d();
                if (cLKey.m24791e0() instanceof CLArray) {
                    CLArray cLArray = (CLArray) cLKey.m24791e0();
                    int size3 = cLArray.size();
                    if (size3 != size || size3 <= 0) {
                        cLObject2 = cLObject3;
                    } else if (cLArray.m24751A(0) instanceof CLNumber) {
                        int i12 = 0;
                        while (i12 < size) {
                            customVariableArr[i12][i11] = new CustomVariable(strM24775d, 901, cLArray.m24751A(i12).mo24778h());
                            i12++;
                            cLObject3 = cLObject3;
                        }
                        cLObject2 = cLObject3;
                    } else {
                        cLObject2 = cLObject3;
                        int i13 = 0;
                        while (i13 < size) {
                            long jM24889h = ConstraintSetParser.m24889h(cLArray.m24751A(i13).m24775d());
                            if (jM24889h != -1) {
                                customVariableArr[i13][i11] = new CustomVariable(strM24775d, 902, (int) jM24889h);
                            }
                            i13++;
                            size2 = size2;
                        }
                    }
                    i3 = size2;
                } else {
                    cLObject2 = cLObject3;
                    i3 = size2;
                    CLElement cLElementM24791e0 = cLKey.m24791e0();
                    if (cLElementM24791e0 instanceof CLNumber) {
                        float fMo24778h = cLElementM24791e0.mo24778h();
                        for (int i14 = 0; i14 < size; i14++) {
                            customVariableArr[i14][i11] = new CustomVariable(strM24775d, 901, fMo24778h);
                        }
                    } else {
                        long jM24889h2 = ConstraintSetParser.m24889h(cLElementM24791e0.m24775d());
                        if (jM24889h2 != -1) {
                            int i15 = 0;
                            while (i15 < size) {
                                customVariableArr[i15][i11] = new CustomVariable(strM24775d, 902, (int) jM24889h2);
                                i15++;
                                jM24889h2 = jM24889h2;
                            }
                        }
                    }
                }
                i11++;
                cLObject3 = cLObject2;
                size2 = i3;
            }
        }
        String strM24765R2 = cLObject.m24765R("curveFit");
        for (int i16 = 0; i16 < cLArrayM24754D2.size(); i16++) {
            for (int i17 = 0; i17 < size; i17++) {
                String strM24762N = cLArrayM24754D2.m24762N(i16);
                TypedBundle typedBundle = typedBundleArr[i17];
                if (strM24765R2 != null) {
                    typedBundle.m24729b(IronSourceError.ERROR_CODE_INIT_FAILED, m25050a(strM24765R2, "spline", "linear"));
                }
                typedBundle.m24732e(501, strM24765R);
                typedBundle.m24729b(100, cLArrayM24754D.getInt(i17));
                transition.m25001h(strM24762N, typedBundle, customVariableArr != null ? customVariableArr[i17] : null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m25054e(CLObject cLObject, Transition transition) throws CLParsingException {
        int[] iArr;
        CLArray cLArrayM24753C = cLObject.m24753C("target");
        CLArray cLArrayM24753C2 = cLObject.m24753C(AbstractC16378b.JSON_KEY_FRAME_ADS);
        String strM24765R = cLObject.m24765R("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha", "period", "offset", "phase"};
        int[] iArr2 = {311, 312, 304, 305, 306, 308, 309, 310, 403, 423, 424, 425};
        int[] iArr3 = {0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 2, 0};
        int size = cLArrayM24753C2.size();
        TypedBundle[] typedBundleArr = new TypedBundle[size];
        for (int i3 = 0; i3 < size; i3++) {
            typedBundleArr[i3] = new TypedBundle();
        }
        boolean z2 = false;
        for (int i4 = 0; i4 < 12; i4++) {
            if (cLObject.m24766S(strArr[i4]) && iArr3[i4] == 1) {
                z2 = true;
            }
        }
        int i5 = 0;
        for (int i6 = 12; i5 < i6; i6 = 12) {
            String str = strArr[i5];
            int i7 = iArr2[i5];
            int i8 = iArr3[i5];
            CLArray cLArrayM24754D = cLObject.m24754D(str);
            String[] strArr2 = strArr;
            if (cLArrayM24754D != null && cLArrayM24754D.size() != size) {
                throw new CLParsingException("incorrect size for $attrName array, not matching targets array!", cLObject);
            }
            if (cLArrayM24754D != null) {
                int i9 = 0;
                while (i9 < size) {
                    float fMo24362a = cLArrayM24754D.getFloat(i9);
                    int[] iArr4 = iArr2;
                    if (i8 == 1) {
                        fMo24362a = transition.f32804k.mo24362a(fMo24362a);
                    } else if (i8 == 2 && z2) {
                        fMo24362a = transition.f32804k.mo24362a(fMo24362a);
                    }
                    typedBundleArr[i9].m24728a(i7, fMo24362a);
                    i9++;
                    iArr2 = iArr4;
                }
                iArr = iArr2;
            } else {
                iArr = iArr2;
                float fM24756F = cLObject.m24756F(str);
                if (!Float.isNaN(fM24756F)) {
                    if (i8 == 1) {
                        fM24756F = transition.f32804k.mo24362a(fM24756F);
                    } else if (i8 == 2 && z2) {
                        fM24756F = transition.f32804k.mo24362a(fM24756F);
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        typedBundleArr[i10].m24728a(i7, fM24756F);
                    }
                }
                i5++;
                strArr = strArr2;
                iArr2 = iArr;
            }
            i5++;
            strArr = strArr2;
            iArr2 = iArr;
        }
        String strM24765R2 = cLObject.m24765R("curveFit");
        String strM24765R3 = cLObject.m24765R("easing");
        String strM24765R4 = cLObject.m24765R("waveShape");
        String strM24765R5 = cLObject.m24765R("customWave");
        for (int i11 = 0; i11 < cLArrayM24753C.size(); i11++) {
            for (int i12 = 0; i12 < size; i12++) {
                String strM24762N = cLArrayM24753C.m24762N(i11);
                TypedBundle typedBundle = typedBundleArr[i12];
                if (strM24765R2 != null) {
                    if (strM24765R2.equals("linear")) {
                        typedBundle.m24729b(401, 1);
                    } else if (strM24765R2.equals("spline")) {
                        typedBundle.m24729b(401, 0);
                    }
                }
                typedBundle.m24732e(501, strM24765R);
                if (strM24765R3 != null) {
                    typedBundle.m24730c(420, strM24765R3);
                }
                if (strM24765R4 != null) {
                    typedBundle.m24730c(StatusLine.HTTP_MISDIRECTED_REQUEST, strM24765R4);
                }
                if (strM24765R5 != null) {
                    typedBundle.m24730c(422, strM24765R5);
                }
                typedBundle.m24729b(100, cLArrayM24753C2.getInt(i12));
                transition.m25002i(strM24762N, typedBundle);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m25055f(CLObject cLObject, Transition transition) throws CLParsingException {
        CLObject cLObjectM24759I = cLObject.m24759I("KeyFrames");
        if (cLObjectM24759I == null) {
            return;
        }
        CLArray cLArrayM24754D = cLObjectM24759I.m24754D("KeyPositions");
        if (cLArrayM24754D != null) {
            for (int i3 = 0; i3 < cLArrayM24754D.size(); i3++) {
                CLElement cLElementM24751A = cLArrayM24754D.m24751A(i3);
                if (cLElementM24751A instanceof CLObject) {
                    m25056g((CLObject) cLElementM24751A, transition);
                }
            }
        }
        CLArray cLArrayM24754D2 = cLObjectM24759I.m24754D("KeyAttributes");
        if (cLArrayM24754D2 != null) {
            for (int i4 = 0; i4 < cLArrayM24754D2.size(); i4++) {
                CLElement cLElementM24751A2 = cLArrayM24754D2.m24751A(i4);
                if (cLElementM24751A2 instanceof CLObject) {
                    m25053d((CLObject) cLElementM24751A2, transition);
                }
            }
        }
        CLArray cLArrayM24754D3 = cLObjectM24759I.m24754D("KeyCycles");
        if (cLArrayM24754D3 != null) {
            for (int i5 = 0; i5 < cLArrayM24754D3.size(); i5++) {
                CLElement cLElementM24751A3 = cLArrayM24754D3.m24751A(i5);
                if (cLElementM24751A3 instanceof CLObject) {
                    m25054e((CLObject) cLElementM24751A3, transition);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m25056g(CLObject cLObject, Transition transition) throws CLParsingException {
        TypedBundle typedBundle = new TypedBundle();
        CLArray cLArrayM24753C = cLObject.m24753C("target");
        CLArray cLArrayM24753C2 = cLObject.m24753C(AbstractC16378b.JSON_KEY_FRAME_ADS);
        CLArray cLArrayM24754D = cLObject.m24754D("percentX");
        CLArray cLArrayM24754D2 = cLObject.m24754D("percentY");
        CLArray cLArrayM24754D3 = cLObject.m24754D("percentWidth");
        CLArray cLArrayM24754D4 = cLObject.m24754D("percentHeight");
        String strM24765R = cLObject.m24765R("pathMotionArc");
        String strM24765R2 = cLObject.m24765R("transitionEasing");
        String strM24765R3 = cLObject.m24765R("curveFit");
        String strM24765R4 = cLObject.m24765R("type");
        if (strM24765R4 == null) {
            strM24765R4 = "parentRelative";
        }
        if (cLArrayM24754D == null || cLArrayM24753C2.size() == cLArrayM24754D.size()) {
            if (cLArrayM24754D2 == null || cLArrayM24753C2.size() == cLArrayM24754D2.size()) {
                int i3 = 0;
                while (i3 < cLArrayM24753C.size()) {
                    String strM24762N = cLArrayM24753C.m24762N(i3);
                    int iM25050a = m25050a(strM24765R4, "deltaRelative", "pathRelative", "parentRelative");
                    typedBundle.m24735h();
                    typedBundle.m24729b(510, iM25050a);
                    if (strM24765R3 != null) {
                        m25051b(typedBundle, IronSourceError.ERROR_CODE_INIT_FAILED, strM24765R3, "spline", "linear");
                    }
                    typedBundle.m24732e(501, strM24765R2);
                    if (strM24765R != null) {
                        m25051b(typedBundle, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, strM24765R, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                    }
                    int i4 = 0;
                    while (i4 < cLArrayM24753C2.size()) {
                        typedBundle.m24729b(100, cLArrayM24753C2.getInt(i4));
                        m25058i(typedBundle, 506, cLArrayM24754D, i4);
                        m25058i(typedBundle, 507, cLArrayM24754D2, i4);
                        m25058i(typedBundle, PglCryptUtils.COMPRESS_FAILED, cLArrayM24754D3, i4);
                        m25058i(typedBundle, PglCryptUtils.BASE64_FAILED, cLArrayM24754D4, i4);
                        transition.m25003j(strM24762N, typedBundle);
                        i4++;
                        strM24765R4 = strM24765R4;
                    }
                    i3++;
                    strM24765R4 = strM24765R4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m25057h(CLContainer cLContainer, Transition transition) {
        String strM24765R = cLContainer.m24765R("anchor");
        int iM25050a = m25050a(cLContainer.m24765R("side"), Transition.OnSwipe.f32816u);
        int iM25050a2 = m25050a(cLContainer.m24765R("direction"), Transition.OnSwipe.f32818w);
        float fM24756F = cLContainer.m24756F("scale");
        float fM24756F2 = cLContainer.m24756F("threshold");
        float fM24756F3 = cLContainer.m24756F("maxVelocity");
        float fM24756F4 = cLContainer.m24756F("maxAccel");
        String strM24765R2 = cLContainer.m24765R("limitBounds");
        int iM25050a3 = m25050a(cLContainer.m24765R(C14170v8.a.f104004s), Transition.OnSwipe.f32819x);
        int iM25050a4 = m25050a(cLContainer.m24765R("touchUp"), Transition.OnSwipe.f32820y);
        float fM24756F5 = cLContainer.m24756F("springMass");
        float fM24756F6 = cLContainer.m24756F("springStiffness");
        float fM24756F7 = cLContainer.m24756F("springDamping");
        float fM24756F8 = cLContainer.m24756F("stopThreshold");
        int iM25050a5 = m25050a(cLContainer.m24765R("springBoundary"), Transition.OnSwipe.f32821z);
        String strM24765R3 = cLContainer.m24765R("around");
        Transition.OnSwipe onSwipeM25006n = transition.m25006n();
        onSwipeM25006n.m25026h(strM24765R);
        onSwipeM25006n.m25027i(iM25050a);
        onSwipeM25006n.m25029k(iM25050a2);
        onSwipeM25006n.m25030l(fM24756F);
        onSwipeM25006n.m25031m(fM24756F2);
        onSwipeM25006n.m25034p(fM24756F3);
        onSwipeM25006n.m25033o(fM24756F4);
        onSwipeM25006n.m25032n(strM24765R2);
        onSwipeM25006n.m25028j(iM25050a3);
        onSwipeM25006n.m25035q(iM25050a4);
        onSwipeM25006n.m25039u(fM24756F5);
        onSwipeM25006n.m25040v(fM24756F6);
        onSwipeM25006n.m25038t(fM24756F7);
        onSwipeM25006n.m25041w(fM24756F8);
        onSwipeM25006n.m25037s(iM25050a5);
        onSwipeM25006n.m25036r(strM24765R3);
    }

    /* JADX INFO: renamed from: i */
    private static void m25058i(TypedBundle typedBundle, int i3, CLArray cLArray, int i4) {
        if (cLArray != null) {
            typedBundle.m24728a(i3, cLArray.getFloat(i4));
        }
    }
}
