package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.lG */
/* JADX INFO: loaded from: classes9.dex */
public class C6716lG {
    private long YFl = 10000;

    /* JADX INFO: renamed from: Sg */
    private long f66729Sg = 10000;

    /* JADX INFO: renamed from: tN */
    private long f66730tN = 10;
    private long AlY = 20;

    /* JADX INFO: renamed from: wN */
    private String f66731wN = "";

    public long AlY() {
        return this.AlY;
    }

    public void AlY(long j3) {
        if (j3 < 0) {
            this.AlY = 20L;
        } else {
            this.AlY = j3;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public long m59423Sg() {
        return this.f66729Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59424Sg(long j3) {
        if (j3 < 0) {
            this.f66729Sg = 20L;
        } else {
            this.f66729Sg = j3;
        }
    }

    public long YFl() {
        return this.YFl;
    }

    public void YFl(long j3) {
        if (j3 <= 0) {
            this.YFl = 10L;
        } else {
            this.YFl = j3;
        }
    }

    public void YFl(String str) {
        this.f66731wN = str;
    }

    /* JADX INFO: renamed from: tN */
    public long m59425tN() {
        return this.f66730tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m59426tN(long j3) {
        if (j3 <= 0) {
            this.f66730tN = 10L;
        } else {
            this.f66730tN = j3;
        }
    }

    /* JADX INFO: renamed from: wN */
    public String m59427wN() {
        return this.f66731wN;
    }
}
