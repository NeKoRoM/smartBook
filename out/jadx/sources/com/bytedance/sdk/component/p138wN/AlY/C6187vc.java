package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.InterfaceC6201tN;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.vc */
/* JADX INFO: loaded from: classes11.dex */
public class C6187vc extends YFl {
    /* JADX INFO: renamed from: Sg */
    private byte[] m57708Sg(C6214tN c6214tN, String str) {
        InterfaceC6201tN interfaceC6201tNM57800tN = c6214tN.m57780qO().m57800tN(c6214tN.aIu());
        if (interfaceC6201tNM57800tN == null) {
            return null;
        }
        return interfaceC6201tNM57800tN.YFl(str);
    }

    private byte[] YFl(C6214tN c6214tN, String str) {
        c6214tN.m57780qO().m57800tN(c6214tN.aIu());
        Collection<InterfaceC6201tN> collectionM57801tN = c6214tN.m57780qO().m57801tN();
        if (collectionM57801tN == null) {
            return null;
        }
        Iterator<InterfaceC6201tN> it = collectionM57801tN.iterator();
        while (it.hasNext()) {
            byte[] bArrYFl = it.next().YFl(str);
            if (bArrYFl != null) {
                return bArrYFl;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        String strM57779nc = c6214tN.m57779nc();
        byte[] bArrYFl = (c6214tN.wXo() || c6214tN.aIu().mo57719vc()) ? YFl(c6214tN, strM57779nc) : m57708Sg(c6214tN, strM57779nc);
        if (bArrYFl == null) {
            c6214tN.YFl(new C6184eT());
        } else {
            c6214tN.YFl(new C6183Sg(bArrYFl, null));
            c6214tN.m57780qO().m57798Sg(c6214tN.aIu()).YFl(strM57779nc, bArrYFl);
        }
    }
}
