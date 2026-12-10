package com.bytedance.sdk.openadsdk.pDU.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pDU.YFl.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6894Sg {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private Wwa f67219Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private String f67220tN;

    /* JADX INFO: renamed from: vc */
    private String f67221vc;

    /* JADX INFO: renamed from: wN */
    private boolean f67222wN;
    private int qsH = 0;
    private int NjR = 0;

    public int AlY() {
        return this.AlY;
    }

    public void AlY(int i3) {
        this.NjR = i3;
    }

    public int DSW() {
        return this.DSW;
    }

    public int NjR() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: Sg */
    public Wwa m59851Sg() {
        return this.f67219Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59852Sg(int i3) {
        this.DSW = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59853Sg(String str) {
        this.f67220tN = str;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.AlY = i3;
    }

    public void YFl(Wwa wwa) {
        this.f67219Sg = wwa;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(boolean z2) {
        this.f67222wN = z2;
    }

    public int qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public String m59854tN() {
        Wwa wwa;
        if (TextUtils.isEmpty(this.f67220tN) && (wwa = this.f67219Sg) != null) {
            this.f67220tN = Sco.YFl(wwa);
        }
        return this.f67220tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m59855tN(int i3) {
        this.qsH = i3;
    }

    /* JADX INFO: renamed from: tN */
    public void m59856tN(String str) {
        this.f67221vc = str;
    }

    /* JADX INFO: renamed from: vc */
    public String m59857vc() {
        return this.f67221vc;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m59858wN() {
        return this.f67222wN;
    }
}
