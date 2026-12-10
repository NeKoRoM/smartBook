package com.bytedance.adsdk.p085Sg.p088tN;

import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.rkt;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AlY {
    private final double AlY;

    /* JADX INFO: renamed from: Sg */
    private final char f63171Sg;
    private final List<rkt> YFl;

    /* JADX INFO: renamed from: tN */
    private final double f63172tN;

    /* JADX INFO: renamed from: vc */
    private final String f63173vc;

    /* JADX INFO: renamed from: wN */
    private final String f63174wN;

    public AlY(List<rkt> list, char c3, double d3, double d4, String str, String str2) {
        this.YFl = list;
        this.f63171Sg = c3;
        this.f63172tN = d3;
        this.AlY = d4;
        this.f63174wN = str;
        this.f63173vc = str2;
    }

    public static int YFl(char c3, String str, String str2) {
        return (((c3 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: Sg */
    public double m56278Sg() {
        return this.AlY;
    }

    public List<rkt> YFl() {
        return this.YFl;
    }

    public int hashCode() {
        return YFl(this.f63171Sg, this.f63173vc, this.f63174wN);
    }
}
