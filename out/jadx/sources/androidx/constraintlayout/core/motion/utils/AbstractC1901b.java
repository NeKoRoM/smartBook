package androidx.constraintlayout.core.motion.utils;

import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.b */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC1901b {
    static {
        String[] strArr = TypedValues.CycleType.f32571a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static int m24746a(String str) {
        byte b3;
        str.hashCode();
        switch (str.hashCode()) {
            case -1310311125:
                if (!str.equals("easing")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1249320806:
                if (!str.equals("rotationX")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1249320805:
                if (!str.equals("rotationY")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1249320804:
                if (!str.equals("rotationZ")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1225497657:
                if (!str.equals("translationX")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1225497656:
                if (!str.equals("translationY")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1225497655:
                if (!str.equals("translationZ")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1001078227:
                if (!str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -987906986:
                if (!str.equals("pivotX")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -987906985:
                if (!str.equals("pivotY")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -908189618:
                if (!str.equals("scaleX")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -908189617:
                if (!str.equals("scaleY")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 92909918:
                if (!str.equals("alpha")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 579057826:
                if (!str.equals("curveFit")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 803192288:
                if (!str.equals("pathRotate")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 1941332754:
                if (!str.equals("visibility")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return 420;
            case 1:
                return 308;
            case 2:
                return 309;
            case 3:
                return 310;
            case 4:
                return 304;
            case 5:
                return 305;
            case 6:
                return 306;
            case 7:
                return 315;
            case 8:
                return 313;
            case 9:
                return 314;
            case 10:
                return 311;
            case 11:
                return 312;
            case 12:
                return 403;
            case 13:
                return 401;
            case 14:
                return TTAdConstant.PACKAGE_NAME_CODE;
            case 15:
                return 402;
            default:
                return -1;
        }
    }
}
