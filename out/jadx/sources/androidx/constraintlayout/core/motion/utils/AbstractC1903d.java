package androidx.constraintlayout.core.motion.utils;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC1903d {
    static {
        String[] strArr = TypedValues.PositionType.f32573a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX INFO: renamed from: a */
    public static int m24748a(String str) {
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                return 501;
            case "percentWidth":
                return PglCryptUtils.COMPRESS_FAILED;
            case "percentHeight":
                return PglCryptUtils.BASE64_FAILED;
            case "drawPath":
                return 502;
            case "sizePercent":
                return 505;
            case "percentX":
                return 506;
            case "percentY":
                return 507;
            default:
                return -1;
        }
    }
}
