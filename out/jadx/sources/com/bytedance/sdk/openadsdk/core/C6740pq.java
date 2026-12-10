package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.p174tN.C6818tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.pq */
/* JADX INFO: loaded from: classes10.dex */
public class C6740pq {
    private static int AlY(View view, int i3) {
        if (i3 == 3) {
            return C6957GS.AlY(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    /* JADX INFO: renamed from: Sg */
    private static int m59526Sg(View view, int i3, int i4) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!m59527Sg(view)) {
            return 1;
        }
        if (m59528Sg(view, i4)) {
            return !YFl(view, i3) ? 3 : 0;
        }
        return 6;
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m59527Sg(View view) {
        return view != null && view.isShown();
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m59528Sg(View view, int i3) {
        return view.getWidth() >= m59529tN(view, i3) && view.getHeight() >= AlY(view, i3);
    }

    public static float YFl(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static boolean YFl(View view, int i3) {
        float fYFl = YFl(view);
        return fYFl > 0.0f && fYFl >= ((float) i3) / 100.0f;
    }

    public static boolean YFl(View view, int i3, int i4) {
        if (i4 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof C6766qO) || (view instanceof C6818tN)) {
                        break;
                    }
                    view = (View) view.getParent();
                } catch (Throwable unused) {
                }
            }
        }
        return m59526Sg(view, i3, i4) == 0;
    }

    /* JADX INFO: renamed from: tN */
    private static int m59529tN(View view, int i3) {
        if (i3 == 3) {
            return (int) (((double) C6957GS.m60089tN(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }
}
