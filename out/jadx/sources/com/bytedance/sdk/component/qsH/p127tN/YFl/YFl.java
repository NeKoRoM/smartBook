package com.bytedance.sdk.component.qsH.p127tN.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.p127tN.AbstractRunnableC6115Sg;

/* JADX INFO: loaded from: classes2.dex */
public class YFl {
    private long AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64592Sg = 0;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private long f64593tN;

    /* JADX INFO: renamed from: vc */
    private long f64594vc;

    /* JADX INFO: renamed from: wN */
    private long f64595wN;

    public long AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public int m57426Sg() {
        return this.f64592Sg;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(AbstractRunnableC6115Sg abstractRunnableC6115Sg) {
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.YFl)) {
                    this.YFl = abstractRunnableC6115Sg.m57420Sg();
                }
                this.f64593tN += abstractRunnableC6115Sg.m57424vc();
                this.AlY += abstractRunnableC6115Sg.DSW();
                this.f64595wN = Math.max(this.f64595wN, abstractRunnableC6115Sg.m57424vc());
                this.f64594vc = Math.max(this.f64594vc, abstractRunnableC6115Sg.DSW());
                this.f64592Sg++;
            } catch (Throwable th) {
                throw th;
            }
        }
        abstractRunnableC6115Sg.m57424vc();
        abstractRunnableC6115Sg.DSW();
        toString();
    }

    /* JADX INFO: renamed from: tN */
    public long m57427tN() {
        return this.f64593tN;
    }

    public String toString() {
        return this.YFl + " times=" + this.f64592Sg + ",waitMaxTime=" + this.f64595wN + ",runMaxTime=" + this.f64594vc + ",runTotalTime=" + this.AlY + ",waitTotalTime=" + this.f64593tN;
    }

    /* JADX INFO: renamed from: vc */
    public long m57428vc() {
        return this.f64594vc;
    }

    /* JADX INFO: renamed from: wN */
    public long m57429wN() {
        return this.f64595wN;
    }
}
