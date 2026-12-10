package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.rkt;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class qsH extends AbstractC5819vc {
    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        if (!com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.AlY(YFl(i3, str))) {
            return yFl.YFl(str, i3, deque);
        }
        int i4 = i3 + 1;
        String str2 = new String(new char[]{YFl(i3, str), YFl(i4, str)});
        if (EnumC5798tN.YFl(str2) != null) {
            deque.push(new rkt(EnumC5798tN.YFl(str2)));
            return i3 + 2;
        }
        String strValueOf = String.valueOf(YFl(i3, str));
        if (EnumC5798tN.YFl(strValueOf) != null) {
            deque.push(new rkt(EnumC5798tN.YFl(strValueOf)));
            return i4;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i3));
    }
}
