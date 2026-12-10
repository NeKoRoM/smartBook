package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.EH */
/* JADX INFO: loaded from: classes12.dex */
public class C6250EH {
    private C5501tN AlY;

    /* JADX INFO: renamed from: Sg */
    private String f65155Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private int f65156tN;

    /* JADX INFO: renamed from: wN */
    private Wwa f65157wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.EH$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl {
        private int DSW;
        private int NjR;

        /* JADX INFO: renamed from: eT */
        private com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl f65159eT;
        private int qsH;

        /* JADX INFO: renamed from: vc */
        private int f65162vc;

        /* JADX INFO: renamed from: wN */
        private int f65163wN;
        private long YFl = 0;

        /* JADX INFO: renamed from: Sg */
        private long f65158Sg = 0;

        /* JADX INFO: renamed from: tN */
        private long f65161tN = 0;
        private boolean AlY = false;

        /* JADX INFO: renamed from: nc */
        private boolean f65160nc = false;

        /* JADX INFO: renamed from: GA */
        private void m57925GA() {
            long j3 = this.f65161tN;
            if (j3 > 0) {
                long j4 = this.YFl;
                if (j4 > j3) {
                    this.YFl = j4 % j3;
                }
            }
        }

        public int AlY() {
            return this.f65163wN;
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
        public long m57926Sg() {
            return this.f65158Sg;
        }

        /* JADX INFO: renamed from: Sg */
        public void m57927Sg(int i3) {
            this.f65162vc = i3;
        }

        /* JADX INFO: renamed from: Sg */
        public void m57928Sg(long j3) {
            this.f65158Sg = j3;
        }

        public long YFl() {
            return this.YFl;
        }

        public void YFl(int i3) {
            this.f65163wN = i3;
        }

        public void YFl(long j3) {
            this.YFl = j3;
            m57925GA();
        }

        public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl) {
            this.f65159eT = yFl;
        }

        public void YFl(boolean z2) {
            this.AlY = z2;
        }

        public com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl YoT() {
            return this.f65159eT;
        }

        /* JADX INFO: renamed from: eT */
        public boolean m57929eT() {
            return this.AlY;
        }

        /* JADX INFO: renamed from: nc */
        public boolean m57930nc() {
            return this.f65160nc;
        }

        public int qsH() {
            return this.qsH;
        }

        /* JADX INFO: renamed from: tN */
        public long m57931tN() {
            return this.f65161tN;
        }

        /* JADX INFO: renamed from: tN */
        public void m57932tN(int i3) {
            this.DSW = i3;
        }

        /* JADX INFO: renamed from: tN */
        public void m57933tN(long j3) {
            this.f65161tN = j3;
            m57925GA();
        }

        /* JADX INFO: renamed from: vc */
        public int m57934vc() {
            long j3 = this.f65161tN;
            if (j3 <= 0) {
                return 0;
            }
            return Math.min((int) ((this.YFl * 100) / j3), 100);
        }

        /* JADX INFO: renamed from: wN */
        public int m57935wN() {
            return this.f65162vc;
        }
    }

    public C6250EH(long j3, String str, int i3, C5501tN c5501tN, Wwa wwa) {
        this.YFl = j3;
        this.f65155Sg = str;
        this.f65156tN = i3;
        this.AlY = c5501tN;
        this.f65157wN = wwa;
    }

    public C5501tN AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public String m57922Sg() {
        return this.f65155Sg;
    }

    public long YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public int m57923tN() {
        return this.f65156tN;
    }

    /* JADX INFO: renamed from: wN */
    public Wwa m57924wN() {
        return this.f65157wN;
    }
}
