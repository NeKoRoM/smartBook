package com.bytedance.adsdk.ugeno.p109wN;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C5897tN {
    int DSW;

    /* JADX INFO: renamed from: EH */
    int f63750EH;

    /* JADX INFO: renamed from: GA */
    int f63751GA;
    int NjR;
    boolean Wwa;
    int YoT;

    /* JADX INFO: renamed from: eT */
    float f63753eT;

    /* JADX INFO: renamed from: lG */
    boolean f63754lG;

    /* JADX INFO: renamed from: nc */
    float f63755nc;
    int qsH;
    int rkt;

    /* JADX INFO: renamed from: vc */
    int f63757vc;

    /* JADX INFO: renamed from: wN */
    int f63758wN;
    int YFl = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: Sg */
    int f63752Sg = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: tN */
    int f63756tN = Integer.MIN_VALUE;
    int AlY = Integer.MIN_VALUE;
    List<Integer> pDU = new ArrayList();

    C5897tN() {
    }

    /* JADX INFO: renamed from: Sg */
    public int m56668Sg() {
        return this.qsH - this.NjR;
    }

    public int YFl() {
        return this.DSW;
    }

    void YFl(View view, int i3, int i4, int i5, int i6) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        this.YFl = Math.min(this.YFl, (view.getLeft() - interfaceC5896Sg.mo56658GA()) - i3);
        this.f63752Sg = Math.min(this.f63752Sg, (view.getTop() - interfaceC5896Sg.pDU()) - i4);
        this.f63756tN = Math.max(this.f63756tN, view.getRight() + interfaceC5896Sg.mo56657EH() + i5);
        this.AlY = Math.max(this.AlY, view.getBottom() + interfaceC5896Sg.rkt() + i6);
    }
}
