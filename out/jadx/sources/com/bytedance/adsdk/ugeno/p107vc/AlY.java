package com.bytedance.adsdk.ugeno.p107vc;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class AlY {
    public static int YFl(boolean z2, int i3, int i4) {
        if (i4 == 0 || !z2) {
            return i3;
        }
        int i5 = i3 - 1073741823;
        int iAbs = Math.abs(i5) % i4;
        return (i5 >= 0 || iAbs == 0) ? iAbs : i4 - iAbs;
    }

    public static boolean YFl(int i3, Collection<?> collection) {
        return i3 >= 0 && i3 < collection.size();
    }
}
