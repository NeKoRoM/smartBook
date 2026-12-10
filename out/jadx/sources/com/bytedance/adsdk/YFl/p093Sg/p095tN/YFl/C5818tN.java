package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5804Ne;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.DSW;
import java.util.Deque;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.tN.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C5818tN extends AbstractC5819vc {
    private int YFl(String str, int i3, Deque<YFl> deque) {
        int i4;
        int i5 = 0;
        while (true) {
            i4 = i5 + i3;
            char cYFl = YFl(i4, str);
            if (!com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56457Sg(cYFl) && !com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56458tN(cYFl) && '.' != cYFl && '[' != cYFl && ']' != cYFl && '_' != cYFl && '-' != cYFl) {
                break;
            }
            i5++;
        }
        String strSubstring = str.substring(i3, i4);
        if (com.bytedance.adsdk.YFl.p093Sg.AlY.YFl.YFl(strSubstring) != null) {
            deque.push(new DSW(strSubstring));
        } else {
            deque.push(new C5804Ne(strSubstring));
        }
        return i4;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        return !com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56457Sg(YFl(i3, str)) ? yFl.YFl(str, i3, deque) : YFl(str, i3, deque);
    }
}
