package com.bytedance.adsdk.p085Sg;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.nc */
/* JADX INFO: loaded from: classes4.dex */
public class C5725nc {
    private final String AlY;
    private final List<YFl> DSW;
    private final int[][] NjR;

    /* JADX INFO: renamed from: Sg */
    private final int f63144Sg;
    private final int YFl;

    /* JADX INFO: renamed from: nc */
    private Bitmap f63145nc;
    private final String qsH;

    /* JADX INFO: renamed from: tN */
    private final String f63146tN;

    /* JADX INFO: renamed from: vc */
    private final String f63147vc;

    /* JADX INFO: renamed from: wN */
    private final String f63148wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.nc$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl {
        public String AlY;

        /* JADX INFO: renamed from: Sg */
        public int f63149Sg;
        public int YFl;

        /* JADX INFO: renamed from: tN */
        public String f63150tN;

        /* JADX INFO: renamed from: vc */
        public int f63151vc;

        /* JADX INFO: renamed from: wN */
        public int f63152wN;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C5725nc(int i3, int i4, String str, String str2, String str3, String str4, List<YFl> list, String str5, int[][] iArr) {
        this.YFl = i3;
        this.f63144Sg = i4;
        this.f63146tN = str;
        this.AlY = str2;
        this.f63148wN = str3;
        this.f63147vc = str4;
        this.DSW = list;
        this.qsH = str5;
        this.NjR = iArr;
    }

    public String AlY() {
        return this.f63147vc;
    }

    public String DSW() {
        return this.f63146tN;
    }

    public String NjR() {
        return this.f63148wN;
    }

    /* JADX INFO: renamed from: Sg */
    public int m56258Sg() {
        return this.f63144Sg;
    }

    public int YFl() {
        return this.YFl;
    }

    public void YFl(Bitmap bitmap) {
        this.f63145nc = bitmap;
    }

    /* JADX INFO: renamed from: nc */
    public Bitmap m56259nc() {
        return this.f63145nc;
    }

    public String qsH() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public List<YFl> m56260tN() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: vc */
    public int[][] m56261vc() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: wN */
    public String m56262wN() {
        return this.qsH;
    }
}
