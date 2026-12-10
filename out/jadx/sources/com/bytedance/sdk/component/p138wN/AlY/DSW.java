package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class DSW extends YFl {
    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "check_duplicate";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        List<C6214tN> linkedList;
        String strVOe = c6214tN.VOe();
        Map<String, List<C6214tN>> mapDSW = c6214tN.m57780qO().DSW();
        synchronized (mapDSW) {
            try {
                linkedList = mapDSW.get(strVOe);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (linkedList) {
            try {
                linkedList.add(c6214tN);
                mapDSW.put(strVOe, linkedList);
                if (linkedList.size() <= 1) {
                    c6214tN.YFl(new AlY());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
