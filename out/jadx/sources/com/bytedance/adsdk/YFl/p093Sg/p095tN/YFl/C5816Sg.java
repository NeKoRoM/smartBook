package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.aIu;
import java.util.Deque;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.tN.YFl.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C5816Sg extends AbstractC5819vc {
    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        if ('\'' != YFl(i3, str)) {
            return yFl.YFl(str, i3, deque);
        }
        int i4 = i3 + 1;
        int length = str.length();
        int i5 = i4;
        while (i5 < length && YFl(i5, str) != '\'') {
            i5++;
        }
        if (YFl(i5, str) != '\'') {
            throw new com.bytedance.adsdk.YFl.YFl.YFl("String expression not surrounded by '", str.substring(i3));
        }
        deque.push(new aIu(str.substring(i4, i5)));
        return i5 + 1;
    }
}
