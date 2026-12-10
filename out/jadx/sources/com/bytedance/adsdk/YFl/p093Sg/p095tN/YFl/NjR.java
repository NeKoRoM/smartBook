package com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.AlY;
import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5797Sg;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl.C5809nc;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.C5821Sg;
import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class NjR extends AbstractC5819vc {
    @Override // com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl.AbstractC5819vc
    public int YFl(String str, int i3, Deque<YFl> deque, com.bytedance.adsdk.YFl.p093Sg.p095tN.YFl yFl) {
        YFl yFlPollFirst;
        if (')' != YFl(i3, str)) {
            return yFl.YFl(str, i3, deque);
        }
        LinkedList<YFl> linkedList = new LinkedList();
        while (true) {
            yFlPollFirst = deque.pollFirst();
            if (yFlPollFirst == null || yFlPollFirst.YFl() == EnumC5797Sg.METHOD || yFlPollFirst.YFl() == AlY.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(yFlPollFirst);
        }
        if (yFlPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i3));
        }
        if (yFlPollFirst.YFl() != EnumC5797Sg.METHOD) {
            deque.push(C5821Sg.YFl(linkedList, str, i3));
            return i3 + 1;
        }
        C5809nc c5809nc = (C5809nc) yFlPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (YFl yFl2 : linkedList) {
            if (yFl2.YFl() == AlY.COMMA) {
                linkedList2.add(C5821Sg.YFl(linkedList3, str, i3));
                linkedList3.clear();
            } else {
                linkedList3.addLast(yFl2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(C5821Sg.YFl(linkedList3, str, i3));
        }
        c5809nc.YFl((YFl[]) linkedList2.toArray(new YFl[linkedList2.size()]));
        int i4 = i3 + 1;
        deque.push(c5809nc);
        return i4;
    }
}
