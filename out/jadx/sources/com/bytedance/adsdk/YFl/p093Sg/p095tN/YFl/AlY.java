package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.wXo;
import java.util.Deque;

/* JADX INFO: loaded from: classes13.dex */
public class AlY extends AbstractC5819vc {
    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        if ('(' != YFl(i3, str)) {
            return yFl.YFl(str, i3, deque);
        }
        deque.push(new wXo(com.bytedance.adsdk.YFl.p093Sg.AlY.AlY.LEFT_PAREN));
        return i3 + 1;
    }
}
