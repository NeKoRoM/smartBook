package com.bytedance.sdk.openadsdk.core.YoT.p167tN;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlY {
    public static final List<String> YFl = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_H263);

    private static double YFl(int i3) {
        int iMax = Math.max(i3, 0);
        if (700 > iMax || iMax > 1500) {
            return Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(1500 - iMax) / 1500.0f);
        }
        return 0.0d;
    }

    private static double YFl(int i3, double d3, int i4, int i5) {
        return (d3 > 0.0d ? Math.abs(d3 - (i5 > 0 ? ((double) i4) / ((double) i5) : 0.0d)) : 0.0d) + (i3 > 0 ? Math.abs((i3 - i4) / i3) : 0.0d);
    }

    public static double YFl(int i3, double d3, int i4, int i5, int i6, @Nullable String str) {
        double dYFl = YFl(i3, d3, i4, i5);
        return YFl(str) * (1.0d / ((dYFl + 1.0d) + YFl(i6)));
    }

    private static double YFl(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals(MimeTypes.VIDEO_MP4)) ? 1.5d : 1.0d;
        }
        str.equals(MimeTypes.VIDEO_H263);
        return 1.0d;
    }
}
