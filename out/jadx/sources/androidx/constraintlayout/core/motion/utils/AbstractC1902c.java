package androidx.constraintlayout.core.motion.utils;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.c */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC1902c {
    static {
        String[] strArr = TypedValues.MotionType.f32572a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static int m24747a(String str) {
        byte b3;
        str.hashCode();
        switch (str.hashCode()) {
            case -2033446275:
                if (!str.equals("AnimateCircleAngleTo")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1532277420:
                if (!str.equals("QuantizeMotionPhase")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1529145600:
                if (!str.equals("QuantizeMotionSteps")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1498310144:
                if (!str.equals("PathRotate")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1030753096:
                if (!str.equals("QuantizeInterpolator")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -762370135:
                if (!str.equals("DrawPath")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -232872051:
                if (!str.equals("Stagger")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 1138491429:
                if (!str.equals("PolarRelativeTo")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1539234834:
                if (!str.equals("QuantizeInterpolatorType")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 1583722451:
                if (!str.equals("QuantizeInterpolatorID")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 1639368448:
                if (!str.equals("TransitionEasing")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 1900899336:
                if (!str.equals("AnimateRelativeTo")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2109694967:
                if (!str.equals("PathMotionArc")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return 606;
            case 1:
                return IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
            case 2:
                return 610;
            case 3:
                return IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION;
            case 4:
                return IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED;
            case 5:
                return 608;
            case 6:
                return 600;
            case 7:
                return IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT;
            case 8:
                return IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER;
            case 9:
                return IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION;
            case 10:
                return IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION;
            case 11:
                return IronSourceError.ERROR_BN_LOAD_EXCEPTION;
            case 12:
                return IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT;
            default:
                return -1;
        }
    }
}
