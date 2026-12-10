package com.bytedance.adsdk.p085Sg.p091vc;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.p088tN.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import com.bytedance.component.sdk.annotation.FloatRange;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc.wN */
/* JADX INFO: loaded from: classes7.dex */
public class C5771wN {
    private static final PointF YFl = new PointF();

    /* JADX INFO: renamed from: Sg */
    public static float m56421Sg(float f3, float f4, float f5) {
        return Math.max(f4, Math.min(f5, f3));
    }

    /* JADX INFO: renamed from: Sg */
    private static int m56422Sg(int i3, int i4) {
        int i5 = i3 / i4;
        return (((i3 ^ i4) >= 0) || i3 % i4 == 0) ? i5 : i5 - 1;
    }

    public static float YFl(float f3, float f4, @FloatRange(from = 0.0d, to = 1.0d) float f5) {
        return f3 + (f5 * (f4 - f3));
    }

    static int YFl(float f3, float f4) {
        return YFl((int) f3, (int) f4);
    }

    private static int YFl(int i3, int i4) {
        return i3 - (i4 * m56422Sg(i3, i4));
    }

    public static int YFl(int i3, int i4, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return (int) (i3 + (f3 * (i4 - i3)));
    }

    public static int YFl(int i3, int i4, int i5) {
        return Math.max(i4, Math.min(i5, i3));
    }

    public static PointF YFl(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void YFl(pDU pdu, Path path) {
        path.reset();
        PointF pointFYFl = pdu.YFl();
        path.moveTo(pointFYFl.x, pointFYFl.y);
        YFl.set(pointFYFl.x, pointFYFl.y);
        for (int i3 = 0; i3 < pdu.m56311tN().size(); i3++) {
            YFl yFl = pdu.m56311tN().get(i3);
            PointF pointFYFl2 = yFl.YFl();
            PointF pointFM56331Sg = yFl.m56331Sg();
            PointF pointFM56333tN = yFl.m56333tN();
            PointF pointF = YFl;
            if (pointFYFl2.equals(pointF) && pointFM56331Sg.equals(pointFM56333tN)) {
                path.lineTo(pointFM56333tN.x, pointFM56333tN.y);
            } else {
                path.cubicTo(pointFYFl2.x, pointFYFl2.y, pointFM56331Sg.x, pointFM56331Sg.y, pointFM56333tN.x, pointFM56333tN.y);
            }
            pointF.set(pointFM56333tN.x, pointFM56333tN.y);
        }
        if (pdu.m56310Sg()) {
            path.close();
        }
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m56423tN(float f3, float f4, float f5) {
        return f3 >= f4 && f3 <= f5;
    }
}
