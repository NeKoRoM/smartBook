package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class pDU {
    public static pDU YFl = new pDU();
    private volatile boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private YFl f64987Sg;

    /* JADX INFO: renamed from: tN */
    private final Map<String, YFl> f64988tN = new HashMap();

    /* JADX INFO: loaded from: classes9.dex */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        private final int f64989Sg;
        private final int YFl;

        public YFl(int i3, int i4) {
            this.YFl = (i3 < 0 || i3 > 5) ? 3 : i3;
            this.f64989Sg = i4 < 10 ? 30 : i4;
        }

        /* JADX INFO: renamed from: Sg */
        public int m57869Sg() {
            return this.f64989Sg;
        }

        public int YFl() {
            return this.YFl;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private int m57866Sg() {
        YFl yFl = this.f64987Sg;
        if (yFl != null) {
            return yFl.YFl();
        }
        return 3;
    }

    /* JADX INFO: renamed from: tN */
    private int m57867tN() {
        YFl yFl = this.f64987Sg;
        if (yFl != null) {
            return yFl.m57869Sg();
        }
        return 30;
    }

    /* JADX INFO: renamed from: Sg */
    public int m57868Sg(String str) {
        YFl yFl = this.f64988tN.get(str);
        return yFl == null ? m57867tN() : yFl.m57869Sg();
    }

    public int YFl(String str) {
        if (!YFl()) {
            return 4;
        }
        YFl yFl = this.f64988tN.get(str);
        return yFl == null ? m57866Sg() : yFl.YFl();
    }

    public void YFl(YFl yFl) {
        this.f64987Sg = yFl;
    }

    public void YFl(String str, YFl yFl) {
        if (TextUtils.isEmpty(str) || yFl == null) {
            return;
        }
        this.f64988tN.put(str, yFl);
    }

    public void YFl(boolean z2) {
        this.AlY = z2;
    }

    public boolean YFl() {
        return this.AlY;
    }
}
