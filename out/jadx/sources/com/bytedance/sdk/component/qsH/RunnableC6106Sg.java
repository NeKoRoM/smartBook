package com.bytedance.sdk.component.qsH;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.YoT;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.Sg */
/* JADX INFO: loaded from: classes8.dex */
class RunnableC6106Sg implements Comparable, Runnable {
    private Thread AlY = null;

    /* JADX INFO: renamed from: Sg */
    private YFl f64570Sg;
    private qsH YFl;

    /* JADX INFO: renamed from: tN */
    private long f64571tN;

    public RunnableC6106Sg(qsH qsh, YFl yFl) {
        this.f64571tN = 0L;
        this.YFl = qsh;
        this.f64570Sg = yFl;
        this.f64571tN = SystemClock.uptimeMillis();
    }

    private void YFl(String str, String str2, long j3) {
        YoT.YFl("DelegateRunnable", "pool is " + str + "  name is " + str2 + "is timeout,cost " + j3);
    }

    public qsH YFl() {
        return this.YFl;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof RunnableC6106Sg) {
            return this.YFl.compareTo(((RunnableC6106Sg) obj).YFl());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        qsH qsh;
        return (obj instanceof RunnableC6106Sg) && (qsh = this.YFl) != null && qsh.equals(((RunnableC6106Sg) obj).YFl());
    }

    public int hashCode() {
        return this.YFl.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.AlY = Thread.currentThread();
        qsH qsh = this.YFl;
        if (qsh != null) {
            qsh.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.f64570Sg != null) {
            AlY.YFl();
        }
        if (YoT.YFl()) {
            YFl yFl = this.f64570Sg;
            if (yFl != null) {
                yFl.YFl();
            }
            qsH qsh2 = this.YFl;
            if (qsh2 != null) {
                qsh2.getName();
            }
            String strYFl = this.f64570Sg.YFl();
            strYFl.hashCode();
            switch (strYFl) {
                case "ad":
                case "init":
                    if (jUptimeMillis2 > 2000) {
                        YFl yFl2 = this.f64570Sg;
                        String strYFl2 = yFl2 != null ? yFl2.YFl() : "null";
                        qsH qsh3 = this.YFl;
                        YFl(strYFl2, qsh3 != null ? qsh3.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "io":
                    if (jUptimeMillis2 > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                        YFl yFl3 = this.f64570Sg;
                        String strYFl3 = yFl3 != null ? yFl3.YFl() : "null";
                        qsH qsh4 = this.YFl;
                        YFl(strYFl3, qsh4 != null ? qsh4.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "log":
                    if (jUptimeMillis2 > 3000) {
                        YFl yFl4 = this.f64570Sg;
                        String strYFl4 = yFl4 != null ? yFl4.YFl() : "null";
                        qsH qsh5 = this.YFl;
                        YFl(strYFl4, qsh5 != null ? qsh5.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "computation":
                    if (jUptimeMillis2 > 1000) {
                        YFl yFl5 = this.f64570Sg;
                        String strYFl5 = yFl5 != null ? yFl5.YFl() : "null";
                        qsH qsh6 = this.YFl;
                        YFl(strYFl5, qsh6 != null ? qsh6.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }
}
