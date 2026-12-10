package com.bytedance.adsdk.p085Sg.p088tN.YFl;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
abstract class pDU<V, O> implements InterfaceC5748GA<V, O> {
    final List<YFl<V>> YFl;

    pDU(List<YFl<V>> list) {
        this.YFl = list;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: Sg */
    public boolean mo56335Sg() {
        return this.YFl.isEmpty() || (this.YFl.size() == 1 && this.YFl.get(0).m56156wN());
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: tN */
    public List<YFl<V>> mo56336tN() {
        return this.YFl;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.YFl.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.YFl.toArray()));
        }
        return sb.toString();
    }
}
