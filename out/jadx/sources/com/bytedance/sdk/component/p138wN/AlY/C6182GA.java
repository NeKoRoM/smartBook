package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.InterfaceC6219vc;
import com.bytedance.sdk.component.p138wN.p140tN.AlY;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.bytedance.sdk.component.p138wN.rkt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.AlY.GA */
/* JADX INFO: loaded from: classes6.dex */
public class C6182GA<T> extends YFl {

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6219vc f64795Sg;
    private T YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f64796tN;

    public C6182GA(T t2, InterfaceC6219vc interfaceC6219vc, boolean z2) {
        this.YFl = t2;
        this.f64795Sg = interfaceC6219vc;
        this.f64796tN = z2;
    }

    /* JADX INFO: renamed from: Sg */
    private Map<String, String> m57703Sg() {
        InterfaceC6219vc interfaceC6219vc = this.f64795Sg;
        if (interfaceC6219vc != null) {
            return interfaceC6219vc.mo57723wN();
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private void m57704Sg(C6214tN c6214tN) {
        rkt rktVarNjR = c6214tN.NjR();
        if (rktVarNjR != null) {
            rktVarNjR.YFl(new AlY().YFl(c6214tN, this.YFl, m57703Sg(), this.f64796tN));
        }
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "success";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        String strVOe = c6214tN.VOe();
        Map<String, List<C6214tN>> mapDSW = c6214tN.m57780qO().DSW();
        List<C6214tN> list = mapDSW.get(strVOe);
        if (list == null) {
            m57704Sg(c6214tN);
            return;
        }
        synchronized (list) {
            try {
                Iterator<C6214tN> it = list.iterator();
                while (it.hasNext()) {
                    m57704Sg(it.next());
                }
                list.clear();
                mapDSW.remove(strVOe);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
