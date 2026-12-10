package com.bytedance.sdk.component.p129vc.YFl.DSW;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile Handler f64660Sg = null;
    private static volatile HandlerThread YFl = null;

    /* JADX INFO: renamed from: tN */
    private static int f64661tN = 3000;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        YFl = handlerThread;
        handlerThread.start();
    }

    /* JADX INFO: renamed from: Sg */
    public static int m57545Sg() {
        if (f64661tN <= 0) {
            f64661tN = 3000;
        }
        return f64661tN;
    }

    public static Handler YFl() {
        if (YFl == null || !YFl.isAlive()) {
            synchronized (YFl.class) {
                try {
                    if (YFl == null || !YFl.isAlive()) {
                        HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                        YFl = handlerThread;
                        handlerThread.start();
                        f64660Sg = new Handler(YFl.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (f64660Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (f64660Sg == null) {
                        f64660Sg = new Handler(YFl.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f64660Sg;
    }
}
