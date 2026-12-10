package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes10.dex */
public class MotionKeyCycle extends MotionKey {

    /* JADX INFO: renamed from: g */
    private String f32327g = null;

    /* JADX INFO: renamed from: h */
    private int f32328h = 0;

    /* JADX INFO: renamed from: i */
    private int f32329i = -1;

    /* JADX INFO: renamed from: j */
    private String f32330j = null;

    /* JADX INFO: renamed from: k */
    private float f32331k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f32332l = 0.0f;

    /* JADX INFO: renamed from: m */
    private float f32333m = 0.0f;

    /* JADX INFO: renamed from: n */
    private float f32334n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f32335o = Float.NaN;

    /* JADX INFO: renamed from: p */
    private float f32336p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f32337q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f32338r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f32339s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f32340t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private float f32341u = Float.NaN;

    /* JADX INFO: renamed from: v */
    private float f32342v = Float.NaN;

    /* JADX INFO: renamed from: w */
    private float f32343w = Float.NaN;

    /* JADX INFO: renamed from: x */
    private float f32344x = Float.NaN;

    /* JADX INFO: renamed from: y */
    private float f32345y = Float.NaN;

    public MotionKeyCycle() {
        this.f32308d = 4;
        this.f32309e = new HashMap();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 401) {
            this.f32328h = i4;
            return true;
        }
        if (i3 == 421) {
            this.f32329i = i4;
            return true;
        }
        if (mo24531b(i3, i4)) {
            return true;
        }
        return super.mo24530a(i3, i4);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (i3 == 315) {
            this.f32334n = f3;
            return true;
        }
        if (i3 == 403) {
            this.f32335o = f3;
            return true;
        }
        if (i3 == 416) {
            this.f32338r = f3;
            return true;
        }
        switch (i3) {
            case 304:
                this.f32343w = f3;
                return true;
            case 305:
                this.f32344x = f3;
                return true;
            case 306:
                this.f32345y = f3;
                return true;
            case 307:
                this.f32336p = f3;
                return true;
            case 308:
                this.f32339s = f3;
                return true;
            case 309:
                this.f32340t = f3;
                return true;
            case 310:
                this.f32337q = f3;
                return true;
            case 311:
                this.f32341u = f3;
                return true;
            case 312:
                this.f32342v = f3;
                return true;
            default:
                switch (i3) {
                    case 423:
                        this.f32331k = f3;
                        return true;
                    case 424:
                        this.f32332l = f3;
                        return true;
                    case 425:
                        this.f32333m = f3;
                        return true;
                    default:
                        return super.mo24531b(i3, f3);
                }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 == 420) {
            this.f32327g = str;
            return true;
        }
        if (i3 != 422) {
            return super.mo24533d(i3, str);
        }
        this.f32330j = str;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        byte b3;
        str.hashCode();
        switch (str.hashCode()) {
            case -1581616630:
                if (!str.equals("customWave")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1310311125:
                if (!str.equals("easing")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1249320806:
                if (!str.equals("rotationX")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1249320805:
                if (!str.equals("rotationY")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1225497657:
                if (!str.equals("translationX")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1225497656:
                if (!str.equals("translationY")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1225497655:
                if (!str.equals("translationZ")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1019779949:
                if (!str.equals("offset")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1001078227:
                if (!str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -991726143:
                if (!str.equals("period")) {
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
            case 92909918:
                if (!str.equals("alpha")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 106629499:
                if (!str.equals("phase")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 579057826:
                if (!str.equals("curveFit")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 803192288:
                if (!str.equals("pathRotate")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1532805160:
                if (!str.equals("waveShape")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 1941332754:
                if (!str.equals("visibility")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return 422;
            case 1:
                return 420;
            case 2:
                return 308;
            case 3:
                return 309;
            case 4:
                return 310;
            case 5:
                return 304;
            case 6:
                return 305;
            case 7:
                return 306;
            case 8:
                return 424;
            case 9:
                return 315;
            case 10:
                return 423;
            case 11:
                return 313;
            case 12:
                return 314;
            case 13:
                return 311;
            case 14:
                return 312;
            case 15:
                return 403;
            case 16:
                return 425;
            case 17:
                return 401;
            case 18:
                return TTAdConstant.PACKAGE_NAME_CODE;
            case 19:
                return StatusLine.HTTP_MISDIRECTED_REQUEST;
            case 20:
                return 402;
            default:
                return -1;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: f */
    public void mo24615f(HashMap map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: g */
    public MotionKey clone() {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: i */
    public void mo24618i(HashSet hashSet) {
        if (!Float.isNaN(this.f32335o)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f32336p)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f32337q)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f32339s)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f32340t)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f32341u)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f32342v)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f32338r)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f32343w)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f32344x)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f32345y)) {
            hashSet.add("translationZ");
        }
        if (this.f32309e.size() > 0) {
            Iterator it = this.f32309e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m24622m(HashMap map) {
        KeyCycleOscillator keyCycleOscillator;
        KeyCycleOscillator keyCycleOscillator2;
        for (String str : map.keySet()) {
            if (str.startsWith(C13775l.f101747f)) {
                CustomVariable customVariable = (CustomVariable) this.f32309e.get(str.substring(7));
                if (customVariable != null && customVariable.m24510i() == 901 && (keyCycleOscillator = (KeyCycleOscillator) map.get(str)) != null) {
                    keyCycleOscillator.m24659f(this.f32305a, this.f32329i, this.f32330j, -1, this.f32331k, this.f32332l, this.f32333m / 360.0f, customVariable.m24511j(), customVariable);
                }
            } else {
                float fM24623n = m24623n(str);
                if (!Float.isNaN(fM24623n) && (keyCycleOscillator2 = (KeyCycleOscillator) map.get(str)) != null) {
                    keyCycleOscillator2.m24658e(this.f32305a, this.f32329i, this.f32330j, -1, this.f32331k, this.f32332l, this.f32333m / 360.0f, fM24623n);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    public float m24623n(String str) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b3 = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b3 = 1;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    b3 = 2;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b3 = 3;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b3 = 4;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b3 = 5;
                }
                break;
            case -1019779949:
                if (str.equals("offset")) {
                    b3 = 6;
                }
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                    b3 = 7;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b3 = 8;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b3 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b3 = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 106629499:
                if (str.equals("phase")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 803192288:
                if (str.equals("pathRotate")) {
                    b3 = Ascii.f52480CR;
                }
                break;
        }
        switch (b3) {
            case 0:
                return this.f32339s;
            case 1:
                return this.f32340t;
            case 2:
                return this.f32337q;
            case 3:
                return this.f32343w;
            case 4:
                return this.f32344x;
            case 5:
                return this.f32345y;
            case 6:
                return this.f32332l;
            case 7:
                return this.f32334n;
            case 8:
                return this.f32341u;
            case 9:
                return this.f32342v;
            case 10:
                return this.f32336p;
            case 11:
                return this.f32335o;
            case 12:
                return this.f32333m;
            case 13:
                return this.f32338r;
            default:
                return Float.NaN;
        }
    }
}
