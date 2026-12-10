package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5802EH;
import java.util.Deque;

/* JADX INFO: loaded from: classes5.dex */
public class DSW extends AbstractC5819vc {
    private boolean YFl(String str, int i3, Deque<YFl> deque) {
        if ('-' != YFl(i3, str)) {
            return com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56458tN(YFl(i3, str));
        }
        if (deque.peek() != null && !EnumC5798tN.YFl(deque.peek().YFl())) {
            return false;
        }
        if (com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56458tN(YFl(i3 + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i3));
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        char cYFl;
        if (!YFl(str, i3, deque)) {
            return yFl.YFl(str, i3, deque);
        }
        int i4 = YFl(i3, str) == '-' ? i3 + 1 : i3;
        boolean z2 = false;
        while (true) {
            cYFl = YFl(i4, str);
            if (!com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.m56458tN(cYFl) && (z2 || cYFl != '.')) {
                break;
            }
            i4++;
            if (cYFl == '.') {
                z2 = true;
            }
        }
        if (cYFl != '.') {
            deque.push(new C5802EH(str.substring(i3, i4)));
            return i4;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i3, i4));
    }
}
