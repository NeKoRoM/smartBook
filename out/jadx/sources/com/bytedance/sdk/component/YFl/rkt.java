package com.bytedance.sdk.component.YFl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class rkt {
    public final String AlY;
    public final String DSW;

    /* JADX INFO: renamed from: Sg */
    public final String f64061Sg;
    public final int YFl;
    public final String qsH;

    /* JADX INFO: renamed from: tN */
    public final String f64062tN;

    /* JADX INFO: renamed from: vc */
    public final String f64063vc;

    /* JADX INFO: renamed from: wN */
    public final String f64064wN;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class YFl {
        private String AlY;
        private String DSW;

        /* JADX INFO: renamed from: Sg */
        private String f64065Sg;
        private String YFl;

        /* JADX INFO: renamed from: tN */
        private String f64066tN;

        /* JADX INFO: renamed from: vc */
        private String f64067vc;

        /* JADX INFO: renamed from: wN */
        private String f64068wN;

        private YFl() {
        }

        public YFl AlY(String str) {
            this.AlY = str;
            return this;
        }

        public YFl DSW(String str) {
            this.DSW = str;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m56885Sg(String str) {
            this.f64065Sg = str;
            return this;
        }

        public YFl YFl(String str) {
            this.YFl = str;
            return this;
        }

        public rkt YFl() {
            return new rkt(this);
        }

        /* JADX INFO: renamed from: tN */
        public YFl m56886tN(String str) {
            this.f64066tN = str;
            return this;
        }

        /* JADX INFO: renamed from: vc */
        public YFl m56887vc(String str) {
            this.f64067vc = str;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public YFl m56888wN(String str) {
            this.f64068wN = str;
            return this;
        }
    }

    private rkt(YFl yFl) {
        this.f64061Sg = yFl.YFl;
        this.f64062tN = yFl.f64065Sg;
        this.AlY = yFl.f64066tN;
        this.f64064wN = yFl.AlY;
        this.f64063vc = yFl.f64068wN;
        this.DSW = yFl.f64067vc;
        this.YFl = 1;
        this.qsH = yFl.DSW;
    }

    private rkt(String str, int i3) {
        this.f64061Sg = null;
        this.f64062tN = null;
        this.AlY = null;
        this.f64064wN = null;
        this.f64063vc = str;
        this.DSW = null;
        this.YFl = i3;
        this.qsH = null;
    }

    public static YFl YFl() {
        return new YFl();
    }

    public static rkt YFl(String str, int i3) {
        return new rkt(str, i3);
    }

    public static boolean YFl(rkt rktVar) {
        return rktVar == null || rktVar.YFl != 1 || TextUtils.isEmpty(rktVar.AlY) || TextUtils.isEmpty(rktVar.f64064wN);
    }

    public String toString() {
        return "methodName: " + this.AlY + ", params: " + this.f64064wN + ", callbackId: " + this.f64063vc + ", type: " + this.f64062tN + ", version: " + this.f64061Sg + ", ";
    }
}
