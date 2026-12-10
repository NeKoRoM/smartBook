package com.bytedance.sdk.component.qsH.p127tN;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.YoT;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.tN.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C6117vc extends ThreadPoolExecutor {
    private int AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private int f64598Sg;
    private final String YFl;
    private LinkedHashMap<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl> qsH;

    /* JADX INFO: renamed from: tN */
    private int f64599tN;

    /* JADX INFO: renamed from: vc */
    private int f64600vc;

    /* JADX INFO: renamed from: wN */
    private int f64601wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.tN.vc$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    public static class YFl {
        private String YFl = "cache";

        /* JADX INFO: renamed from: Sg */
        private int f64604Sg = 4;

        /* JADX INFO: renamed from: tN */
        private int f64607tN = 100;
        private int AlY = 0;

        /* JADX INFO: renamed from: wN */
        private long f64609wN = 30000;

        /* JADX INFO: renamed from: vc */
        private boolean f64608vc = false;
        private TimeUnit DSW = TimeUnit.MILLISECONDS;
        private int qsH = -1;
        private int NjR = 20;

        /* JADX INFO: renamed from: nc */
        private boolean f64606nc = false;

        /* JADX INFO: renamed from: eT */
        private BlockingQueue<Runnable> f64605eT = new PriorityBlockingQueue();
        private ThreadFactory YoT = null;

        public YFl AlY(int i3) {
            this.NjR = i3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m57442Sg(int i3) {
            this.f64607tN = i3;
            return this;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m57443Sg(boolean z2) {
            this.f64606nc = z2;
            return this;
        }

        public YFl YFl(int i3) {
            this.f64604Sg = i3;
            return this;
        }

        public YFl YFl(long j3) {
            this.f64609wN = j3;
            return this;
        }

        public YFl YFl(String str) {
            this.YFl = str;
            return this;
        }

        public YFl YFl(boolean z2) {
            this.f64608vc = z2;
            return this;
        }

        public C6117vc YFl() {
            if (this.YoT == null) {
                this.YoT = new AlY(this.YFl);
            }
            if (this.f64604Sg < 0) {
                this.f64604Sg = 8;
            }
            if (this.f64604Sg == 0) {
                this.f64605eT = new SynchronousQueue();
            }
            if (this.f64605eT == null) {
                this.f64605eT = new LinkedBlockingQueue();
            }
            if (this.f64607tN > 100) {
                this.f64607tN = 100;
            }
            int i3 = this.f64607tN;
            int i4 = this.f64604Sg;
            if (i3 < i4) {
                this.f64607tN = i4;
            }
            if (this.NjR < 0) {
                this.NjR = 20;
            }
            if (this.NjR > 100) {
                this.NjR = 100;
            }
            return new C6117vc(this);
        }

        /* JADX INFO: renamed from: tN */
        public YFl m57444tN(int i3) {
            this.AlY = i3;
            return this;
        }

        /* JADX INFO: renamed from: wN */
        public YFl m57445wN(int i3) {
            this.qsH = i3;
            return this;
        }
    }

    private C6117vc(YFl yFl) {
        super(yFl.f64604Sg, Integer.MAX_VALUE, yFl.f64609wN, yFl.DSW, (BlockingQueue<Runnable>) yFl.f64605eT, yFl.YoT);
        this.DSW = false;
        String unused = yFl.YFl;
        int unused2 = yFl.f64604Sg;
        int unused3 = yFl.f64607tN;
        long unused4 = yFl.f64609wN;
        int unused5 = yFl.AlY;
        int unused6 = yFl.NjR;
        boolean unused7 = yFl.f64606nc;
        BlockingQueue unused8 = yFl.f64605eT;
        this.YFl = yFl.YFl;
        this.AlY = yFl.f64604Sg;
        this.f64601wN = yFl.f64607tN;
        this.f64600vc = yFl.AlY;
        allowCoreThreadTimeOut(yFl.f64608vc);
        this.f64598Sg = yFl.qsH;
        this.f64599tN = yFl.NjR;
        this.DSW = yFl.f64606nc;
        if (DSW()) {
            final int i3 = this.f64599tN + 4;
            this.qsH = new LinkedHashMap<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl>(i3, 0.75f, true) { // from class: com.bytedance.sdk.component.qsH.tN.vc.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl> entry) {
                    return size() > i3;
                }
            };
        }
    }

    private void AlY() {
        try {
            if (this.AlY != 0 && getCorePoolSize() < this.f64601wN) {
                int size = getQueue().size();
                if (getActiveCount() < this.AlY || size < this.f64600vc) {
                    return;
                }
                setCorePoolSize(this.f64601wN);
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    private boolean DSW() {
        return this.f64598Sg > 0;
    }

    private void YFl(AbstractRunnableC6115Sg abstractRunnableC6115Sg) {
        LinkedHashMap<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl> linkedHashMap = this.qsH;
        if (linkedHashMap != null) {
            com.bytedance.sdk.component.qsH.p127tN.YFl.YFl yFl = linkedHashMap.get(abstractRunnableC6115Sg.m57420Sg());
            if (yFl == null) {
                synchronized (linkedHashMap) {
                    try {
                        yFl = linkedHashMap.get(abstractRunnableC6115Sg.m57420Sg());
                        if (yFl == null) {
                            yFl = new com.bytedance.sdk.component.qsH.p127tN.YFl.YFl();
                            linkedHashMap.put(abstractRunnableC6115Sg.m57420Sg(), yFl);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            yFl.YFl(abstractRunnableC6115Sg);
        }
    }

    private void YFl(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                runnable.run();
                return;
            }
            Handler handlerM57431tN = C6116tN.m57431tN();
            if (handlerM57431tN != null) {
                handlerM57431tN.post(runnable);
            }
        } catch (Throwable th2) {
            YoT.YFl("PAGThreadPoolExecutor", "try exc failed", th2);
        }
    }

    /* JADX INFO: renamed from: vc */
    private void m57432vc() {
        if (getCompletedTaskCount() > this.f64598Sg) {
            InterfaceC6118wN interfaceC6118wNYFl = C6116tN.YFl();
            if (interfaceC6118wNYFl != null) {
                interfaceC6118wNYFl.YFl(this);
            }
            this.f64598Sg = -1;
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m57433wN() {
        try {
            if (this.AlY != 0 && getCorePoolSize() > this.AlY && getQueue().size() == 0) {
                setCorePoolSize(this.AlY);
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m57434Sg() {
        return this.YFl;
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl> YFl() {
        return this.qsH;
    }

    public void YFl(YFl yFl) {
        try {
            if (yFl.f64604Sg >= 0 && this.AlY != yFl.f64604Sg) {
                int i3 = yFl.f64604Sg;
                this.AlY = i3;
                setCorePoolSize(i3);
            }
            this.f64601wN = yFl.f64607tN;
            this.f64600vc = yFl.AlY;
            allowCoreThreadTimeOut(yFl.f64608vc);
            this.f64598Sg = yFl.qsH;
            this.f64599tN = yFl.NjR;
            this.DSW = yFl.f64606nc;
        } catch (Throwable th) {
            YoT.YFl("PAGThreadPoolExecutor", th.getMessage());
        }
        String unused = yFl.YFl;
        int unused2 = yFl.f64604Sg;
        int unused3 = yFl.f64607tN;
        long unused4 = yFl.f64609wN;
        int unused5 = yFl.AlY;
        int unused6 = yFl.NjR;
        boolean unused7 = yFl.f64606nc;
        BlockingQueue unused8 = yFl.f64605eT;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        boolean z2 = runnable instanceof AbstractRunnableC6115Sg;
        if (z2) {
            ((AbstractRunnableC6115Sg) runnable).m57423tN(SystemClock.elapsedRealtime());
            try {
                if (DSW() && this.qsH != null) {
                    YFl((AbstractRunnableC6115Sg) runnable);
                    m57432vc();
                }
            } catch (Exception e3) {
                YoT.YFl("PAGThreadPoolExecutor", e3.getMessage());
            }
        }
        super.afterExecute(runnable, th);
        if (z2) {
            AbstractRunnableC6115Sg abstractRunnableC6115Sg = (AbstractRunnableC6115Sg) runnable;
            abstractRunnableC6115Sg.m57420Sg();
            abstractRunnableC6115Sg.YFl();
            abstractRunnableC6115Sg.m57422tN();
            abstractRunnableC6115Sg.AlY();
            abstractRunnableC6115Sg.m57425wN();
        }
        m57433wN();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof AbstractRunnableC6115Sg) {
            ((AbstractRunnableC6115Sg) runnable).m57421Sg(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.qsH.p127tN.YFl yFlM57430Sg;
        if (!(runnable instanceof AbstractRunnableC6115Sg)) {
            runnable = new AbstractRunnableC6115Sg("unknown", runnable) { // from class: com.bytedance.sdk.component.qsH.tN.vc.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnableQsH = qsH();
                    if (runnableQsH != null) {
                        runnableQsH.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.YFl)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(AlY.YFl(this.YFl)) && (yFlM57430Sg = C6116tN.m57430Sg()) != null) {
                yFlM57430Sg.YFl(this, (AbstractRunnableC6115Sg) runnable);
            }
        }
        ((AbstractRunnableC6115Sg) runnable).YFl(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            AlY();
        } catch (Throwable th) {
            YFl(runnable, th);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.YFl)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.YFl) ? Collections.emptyList() : super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int iYFl;
        String strM57420Sg;
        runnable.getClass();
        final RunnableFuture runnableFutureNewTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof AbstractRunnableC6115Sg) {
            AbstractRunnableC6115Sg abstractRunnableC6115Sg = (AbstractRunnableC6115Sg) runnable;
            iYFl = abstractRunnableC6115Sg.YFl();
            strM57420Sg = abstractRunnableC6115Sg.m57420Sg();
        } else {
            iYFl = 6;
            strM57420Sg = "";
        }
        if (iYFl == 0 || TextUtils.isEmpty(strM57420Sg)) {
            new RuntimeException();
        }
        execute(new AbstractRunnableC6115Sg(iYFl, strM57420Sg) { // from class: com.bytedance.sdk.component.qsH.tN.vc.2
            @Override // java.lang.Runnable
            public void run() {
                runnableFutureNewTaskFor.run();
            }
        });
        return runnableFutureNewTaskFor;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m57435tN() {
        return this.DSW;
    }
}
