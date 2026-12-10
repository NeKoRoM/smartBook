package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;
import com.bytedance.sdk.component.p138wN.p140tN.YFl;
import com.bytedance.sdk.component.p138wN.rkt;
import com.json.C14170v8;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class qsH extends YFl {

    /* JADX INFO: renamed from: Sg */
    private int f64802Sg;
    private Throwable YFl;

    /* JADX INFO: renamed from: tN */
    private String f64803tN;

    public qsH(int i3, String str, Throwable th) {
        this.f64802Sg = i3;
        this.f64803tN = str;
        this.YFl = th;
    }

    /* JADX INFO: renamed from: Sg */
    private void m57707Sg(C6214tN c6214tN) {
        rkt rktVarNjR = c6214tN.NjR();
        if (rktVarNjR != null) {
            rktVarNjR.YFl(this.f64802Sg, this.f64803tN, this.YFl);
        }
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return C14170v8.h.f104200t;
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        c6214tN.YFl(new YFl(this.f64802Sg, this.f64803tN, this.YFl));
        String strVOe = c6214tN.VOe();
        Map<String, List<C6214tN>> mapDSW = c6214tN.m57780qO().DSW();
        List<C6214tN> list = mapDSW.get(strVOe);
        if (list == null) {
            m57707Sg(c6214tN);
            return;
        }
        synchronized (list) {
            try {
                Iterator<C6214tN> it = list.iterator();
                while (it.hasNext()) {
                    m57707Sg(it.next());
                }
                list.clear();
                mapDSW.remove(strVOe);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
