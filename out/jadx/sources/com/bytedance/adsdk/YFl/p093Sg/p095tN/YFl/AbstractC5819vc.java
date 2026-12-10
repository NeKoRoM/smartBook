package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl;
import java.util.Deque;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.tN.YFl.vc */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC5819vc {
    /* JADX INFO: renamed from: Sg */
    protected int m56454Sg(int i3, String str) {
        while (YFl.YFl(YFl(i3, str))) {
            i3++;
        }
        return i3;
    }

    protected char YFl(int i3, String str) {
        if (i3 >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i3);
    }

    public abstract int YFl(String str, int i3, Deque<com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl);
}
