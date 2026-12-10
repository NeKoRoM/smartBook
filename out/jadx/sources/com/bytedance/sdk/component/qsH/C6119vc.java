package com.bytedance.sdk.component.qsH;

import com.json.C14170v8;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C6119vc extends C6120wN {
    private static volatile ThreadPoolExecutor DSW;
    private static volatile ThreadPoolExecutor NjR;

    /* JADX INFO: renamed from: Sg */
    public static InterfaceC6114tN f64610Sg;

    /* JADX INFO: renamed from: eT */
    private static volatile ScheduledExecutorService f64611eT;

    /* JADX INFO: renamed from: nc */
    private static volatile ThreadPoolExecutor f64612nc;
    private static volatile ThreadPoolExecutor qsH;

    /* JADX INFO: renamed from: vc */
    private static volatile ThreadPoolExecutor f64614vc;

    /* JADX INFO: renamed from: wN */
    private static volatile ThreadPoolExecutor f64615wN;
    public static final int YFl = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: tN */
    public static int f64613tN = 120;
    public static boolean AlY = true;

    public static ExecutorService AlY() {
        if (qsH == null) {
            synchronized (C6119vc.class) {
                try {
                    if (qsH == null) {
                        YFl YFl2 = new YFl.C28284YFl().YFl("log").m57415Sg(10).YFl(4).YFl(20L).YFl(TimeUnit.SECONDS).YFl(new PriorityBlockingQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(10, "log")).YFl();
                        qsH = YFl2;
                        YFl2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return qsH;
    }

    public static void AlY(qsH qsh) {
        if (f64612nc == null) {
            m57456wN();
        }
        if (qsh == null || f64612nc == null) {
            return;
        }
        f64612nc.execute(qsh);
    }

    public static boolean DSW() {
        return AlY;
    }

    public static InterfaceC6114tN NjR() {
        return f64610Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public static ExecutorService m57446Sg() {
        if (f64615wN == null) {
            synchronized (C6119vc.class) {
                try {
                    if (f64615wN == null) {
                        f64615wN = new YFl.C28284YFl().YFl(C14170v8.a.f103990e).YFl(0).m57415Sg(10).YFl(5L).YFl(TimeUnit.SECONDS).YFl(new SynchronousQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(10, C14170v8.a.f103990e)).YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64615wN;
    }

    /* JADX INFO: renamed from: Sg */
    public static ExecutorService m57447Sg(int i3) {
        if (DSW == null) {
            synchronized (C6119vc.class) {
                try {
                    if (DSW == null) {
                        YFl YFl2 = new YFl.C28284YFl().YFl("ad").YFl(2).m57415Sg(i3).YFl(20L).YFl(TimeUnit.SECONDS).YFl(new LinkedBlockingQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(i3, "ad")).YFl();
                        DSW = YFl2;
                        YFl2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57448Sg(qsH qsh) {
        if (f64614vc == null) {
            m57451tN();
        }
        if (f64614vc != null) {
            f64614vc.execute(qsh);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57449Sg(qsH qsh, int i3) {
        if (qsh != null) {
            qsh.setPriority(i3);
        }
        m57453tN(qsh);
    }

    public static ExecutorService YFl(int i3) {
        if (f64614vc == null) {
            synchronized (C6119vc.class) {
                try {
                    if (f64614vc == null) {
                        YFl YFl2 = new YFl.C28284YFl().YFl("io").YFl(2).m57415Sg(i3).YFl(20L).YFl(TimeUnit.SECONDS).YFl(new LinkedBlockingQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(i3, "io")).YFl();
                        f64614vc = YFl2;
                        YFl2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64614vc;
    }

    public static void YFl(qsH qsh) {
        if (f64615wN == null) {
            m57446Sg();
        }
        if (qsh == null || f64615wN == null) {
            return;
        }
        f64615wN.execute(qsh);
    }

    public static void YFl(qsH qsh, int i3) {
        m57448Sg(qsh);
    }

    public static void YFl(qsH qsh, int i3, int i4) {
        if (f64614vc == null) {
            YFl(i4);
        }
        if (qsh == null || f64614vc == null) {
            return;
        }
        qsh.setPriority(i3);
        f64614vc.execute(qsh);
    }

    public static void YFl(InterfaceC6114tN interfaceC6114tN) {
        f64610Sg = interfaceC6114tN;
    }

    public static void YFl(boolean z2) {
        AlY = z2;
    }

    /* JADX INFO: renamed from: nc */
    public static ExecutorService m57450nc() {
        if (NjR == null) {
            synchronized (C6119vc.class) {
                try {
                    if (NjR == null) {
                        YFl YFl2 = new YFl.C28284YFl().YFl("computation").YFl(3).m57415Sg(10).YFl(20L).YFl(TimeUnit.SECONDS).YFl(new PriorityBlockingQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(10, "computation")).YFl();
                        NjR = YFl2;
                        YFl2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NjR;
    }

    public static RejectedExecutionHandler qsH() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.qsH.vc.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    /* JADX INFO: renamed from: tN */
    public static ExecutorService m57451tN() {
        return YFl(10);
    }

    /* JADX INFO: renamed from: tN */
    public static void m57452tN(int i3) {
        f64613tN = i3;
    }

    /* JADX INFO: renamed from: tN */
    public static void m57453tN(qsH qsh) {
        if (qsH == null) {
            AlY();
        }
        if (qsh == null || qsH == null) {
            return;
        }
        qsH.execute(qsh);
    }

    /* JADX INFO: renamed from: tN */
    public static void m57454tN(qsH qsh, int i3) {
        if (qsh != null) {
            qsh.setPriority(i3);
        }
        AlY(qsh);
    }

    /* JADX INFO: renamed from: vc */
    public static ScheduledExecutorService m57455vc() {
        if (f64611eT == null) {
            synchronized (C6119vc.class) {
                try {
                    if (f64611eT == null) {
                        f64611eT = Executors.newSingleThreadScheduledExecutor(C6120wN.YFl().createThreadFactory(5, "scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64611eT;
    }

    /* JADX INFO: renamed from: wN */
    public static ExecutorService m57456wN() {
        if (f64612nc == null) {
            synchronized (C6119vc.class) {
                try {
                    if (f64612nc == null) {
                        YFl YFl2 = new YFl.C28284YFl().YFl("aidl").m57415Sg(10).YFl(2).YFl(30L).YFl(TimeUnit.SECONDS).YFl(new PriorityBlockingQueue()).YFl(qsH()).YFl(C6120wN.YFl().createThreadFactory(10, "aidl")).YFl();
                        f64612nc = YFl2;
                        YFl2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f64612nc;
    }

    /* JADX INFO: renamed from: wN */
    public static void m57457wN(qsH qsh) {
        if (DSW == null) {
            m57447Sg(5);
        }
        if (qsh == null || DSW == null) {
            return;
        }
        DSW.execute(qsh);
    }
}
