package com.bytedance.sdk.openadsdk.p185qO;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6900Sg {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private qsH f67269Sg;
    private ScheduledExecutorService YFl = null;

    /* JADX INFO: renamed from: tN */
    private long f67270tN = 0;

    /* JADX INFO: renamed from: wN */
    private YFl f67271wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.Sg$YFl */
    public interface YFl {
    }

    public C6900Sg(qsH qsh, int i3) {
        this.f67269Sg = qsh;
        this.AlY = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m59908Sg() {
        ScheduledExecutorService scheduledExecutorService = this.YFl;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void YFl() {
        ScheduledExecutorService scheduledExecutorService = this.YFl;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public void YFl(int i3) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.YFl = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.qO.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = C6900Sg.this.f67270tN;
                if (System.currentTimeMillis() - C6900Sg.this.f67270tN > C6900Sg.this.AlY) {
                    C6900Sg.this.YFl.shutdown();
                    if (C6900Sg.this.f67269Sg != null) {
                        C6900Sg.this.f67269Sg.m59948Sg(0, "Automatic detection of stuck");
                    }
                    if (C6900Sg.this.f67271wN != null) {
                        YFl unused2 = C6900Sg.this.f67271wN;
                    }
                }
            }
        }, 0L, i3, TimeUnit.MILLISECONDS);
    }

    public void YFl(long j3) {
        this.f67270tN = j3;
    }
}
