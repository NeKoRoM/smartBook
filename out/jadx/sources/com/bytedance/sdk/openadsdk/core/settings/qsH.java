package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes10.dex */
public class qsH implements Comparable<qsH> {
    private final int AlY;
    private final int DSW;

    /* JADX INFO: renamed from: Sg */
    private final String f66997Sg;
    private final String YFl;
    private final String qsH;

    /* JADX INFO: renamed from: tN */
    private final int f66998tN;

    /* JADX INFO: renamed from: vc */
    private final int f66999vc;

    /* JADX INFO: renamed from: wN */
    private String f67000wN;

    public qsH(String str, String str2, int i3, int i4, String str3, int i5, int i6, String str4) {
        this.YFl = str;
        this.f66997Sg = str2;
        this.f66998tN = i3;
        this.AlY = i4;
        this.f67000wN = str3;
        if (TextUtils.isEmpty(str3)) {
            this.f67000wN = "0";
        }
        this.f66999vc = i5;
        this.DSW = i6;
        this.qsH = str4;
    }

    public int YFl() {
        return this.f66999vc;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(qsH qsh) {
        if (this.f66999vc < qsh.YFl()) {
            return -1;
        }
        return this.f66999vc == qsh.YFl() ? 0 : 1;
    }
}
