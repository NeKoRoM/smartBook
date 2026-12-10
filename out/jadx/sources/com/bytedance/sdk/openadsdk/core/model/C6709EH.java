package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.EH */
/* JADX INFO: loaded from: classes13.dex */
public class C6709EH {
    private double AlY;

    /* JADX INFO: renamed from: Sg */
    private int f66605Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private int f66606tN;

    /* JADX INFO: renamed from: vc */
    private String f66607vc;

    /* JADX INFO: renamed from: wN */
    private boolean f66608wN;

    public double AlY() {
        return this.AlY;
    }

    public String DSW() {
        return this.f66607vc;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59200Sg() {
        return this.f66605Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59201Sg(int i3) {
        this.f66606tN = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59202Sg(String str) {
        this.f66607vc = str;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.f66605Sg = i3;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(boolean z2) {
        this.f66608wN = z2;
    }

    /* JADX INFO: renamed from: tN */
    public int m59203tN() {
        return this.f66606tN;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m59204vc() {
        return this.f66608wN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m59205wN() {
        return !TextUtils.isEmpty(this.YFl) && this.f66605Sg > 0 && this.f66606tN > 0;
    }
}
