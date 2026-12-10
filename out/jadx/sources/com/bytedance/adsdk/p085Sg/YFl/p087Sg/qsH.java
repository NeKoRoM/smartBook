package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class qsH {

    /* JADX INFO: renamed from: Sg */
    private final List<YFl<Integer, Integer>> f63052Sg;
    private final List<YFl<pDU, Path>> YFl;

    /* JADX INFO: renamed from: tN */
    private final List<com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH> f63053tN;

    public qsH(List<com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH> list) {
        this.f63053tN = list;
        this.YFl = new ArrayList(list.size());
        this.f63052Sg = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.YFl.add(list.get(i3).m56316Sg().YFl());
            this.f63052Sg.add(list.get(i3).m56317tN().YFl());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public List<YFl<pDU, Path>> m56226Sg() {
        return this.YFl;
    }

    public List<com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH> YFl() {
        return this.f63053tN;
    }

    /* JADX INFO: renamed from: tN */
    public List<YFl<Integer, Integer>> m56227tN() {
        return this.f63052Sg;
    }
}
