package com.bytedance.sdk.component.adexpress.AlY;

import com.bytedance.sdk.component.adexpress.YFl.YFl.InterfaceC5996tN;
import com.bytedance.sdk.component.qsH.C6119vc;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class AlY {
    /* JADX INFO: renamed from: Sg */
    public static void m56891Sg(com.bytedance.sdk.component.qsH.qsH qsh, int i3) {
        if (qsh == null) {
            return;
        }
        InterfaceC5996tN interfaceC5996tNM57048tN = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN();
        ExecutorService executorServiceMo57052GA = interfaceC5996tNM57048tN != null ? interfaceC5996tNM57048tN.mo57052GA() : null;
        if (executorServiceMo57052GA == null) {
            C6119vc.YFl(qsh);
        } else {
            qsh.setPriority(i3);
            executorServiceMo57052GA.execute(qsh);
        }
    }

    public static ScheduledFuture YFl(Runnable runnable, long j3, TimeUnit timeUnit) {
        return C6119vc.m57455vc().schedule(runnable, j3, timeUnit);
    }

    public static void YFl(com.bytedance.sdk.component.qsH.qsH qsh, int i3) {
        if (qsh == null) {
            return;
        }
        InterfaceC5996tN interfaceC5996tNM57048tN = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN();
        ExecutorService executorServicePDU = interfaceC5996tNM57048tN != null ? interfaceC5996tNM57048tN.pDU() : null;
        if (executorServicePDU == null) {
            C6119vc.YFl(qsh, i3);
        } else {
            qsh.setPriority(i3);
            executorServicePDU.execute(qsh);
        }
    }
}
