package com.bytedance.sdk.component.p128tN.YFl;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes10.dex */
public class YFl {
    long AlY;
    long DSW;

    /* JADX INFO: renamed from: Sg */
    long f64618Sg;
    long YFl = SystemClock.elapsedRealtime();
    long qsH;

    /* JADX INFO: renamed from: tN */
    long f64619tN;

    /* JADX INFO: renamed from: vc */
    long f64620vc;

    /* JADX INFO: renamed from: wN */
    long f64621wN;

    public long AlY() {
        return this.YFl;
    }

    public long DSW() {
        return this.f64619tN;
    }

    /* JADX INFO: renamed from: EH */
    public void m57460EH() {
        this.f64618Sg = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: GA */
    public void m57461GA() {
        this.qsH = SystemClock.elapsedRealtime();
    }

    public long NjR() {
        return this.f64621wN;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57462Sg() {
        this.AlY = SystemClock.elapsedRealtime();
    }

    public void YFl() {
        this.f64619tN = SystemClock.elapsedRealtime();
    }

    public long YoT() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: eT */
    public void m57463eT() {
        this.DSW = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: nc */
    public long m57464nc() {
        return this.DSW;
    }

    public long pDU() {
        return this.f64618Sg;
    }

    public long qsH() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public void m57465tN() {
        this.f64621wN = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.YFl + ", asyncCallExecTs=" + this.f64618Sg + ", requestStartExecTs=" + this.f64619tN + ", requestConnectStartTs=" + this.AlY + ", requestConnectFinishTs=" + this.f64621wN + ", reqCallServerStartTs=" + this.DSW + ", reqCallServerFinishTs=" + this.qsH + '}';
    }

    /* JADX INFO: renamed from: vc */
    public long m57466vc() {
        return this.f64620vc;
    }

    /* JADX INFO: renamed from: wN */
    public void m57467wN() {
        this.f64620vc = SystemClock.elapsedRealtime();
    }
}
