package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5809nc;
import java.util.Deque;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.tN.YFl.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C5820wN extends AbstractC5819vc {
    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        char cYFl;
        int i4 = i3;
        while (true) {
            cYFl = YFl(i4, str);
            if (!com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56457Sg(cYFl) && !com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56458tN(cYFl)) {
                break;
            }
            i4++;
        }
        if (cYFl != '(') {
            return yFl.YFl(str, i3, deque);
        }
        deque.push(new C5809nc(str.substring(i3, i4)));
        return i4 + 1;
    }
}
