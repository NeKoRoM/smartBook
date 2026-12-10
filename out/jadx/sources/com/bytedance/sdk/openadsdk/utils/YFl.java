package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Window;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class YFl implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: Sg */
    public static long f67537Sg;
    public static boolean YFl;

    /* JADX INFO: renamed from: tN */
    public static long f67538tN;

    /* JADX INFO: renamed from: GA */
    private volatile WeakReference<Activity> f67539GA;
    private final AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private final RunnableC28316YFl f67543wN = new RunnableC28316YFl();

    /* JADX INFO: renamed from: vc */
    private final AlY f67542vc = new AlY();
    private final RunnableC6967tN DSW = new RunnableC6967tN();
    private final RunnableC6965Sg qsH = new RunnableC6965Sg();
    private int NjR = 0;

    /* JADX INFO: renamed from: nc */
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.YFl>> f67541nc = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: eT */
    private HandlerThread f67540eT = null;
    private Handler YoT = null;
    private final LinkedList<Activity> pDU = new LinkedList<>();

    /* JADX INFO: loaded from: classes2.dex */
    class AlY implements Runnable {
        AlY() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().removeMessages(1001);
            if (C6707lG.YFl() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.p173nc.YFl.m59521Sg();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YFl$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    private static class RunnableC6965Sg implements Runnable {
        private RunnableC6965Sg() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6988Sg.YFl().m60202Sg();
            com.bytedance.sdk.openadsdk.AlY.YFl.pDU pduGnp = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().Gnp();
            if (pduGnp == null || pduGnp.YFl() || !C6122EH.qsH(C6707lG.YFl())) {
                return;
            }
            com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes13.dex */
    static class RunnableC28316YFl implements Runnable {
        RunnableC28316YFl() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6979mn.m60181tN(new com.bytedance.sdk.component.qsH.qsH("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.YFl.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YFl$tN */
    class RunnableC6967tN implements Runnable {
        RunnableC6967tN() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handlerM59522Sg = com.bytedance.sdk.openadsdk.core.pDU.m59522Sg();
                Message messageObtain = Message.obtain(handlerM59522Sg, YFl.this.f67543wN);
                messageObtain.what = 1001;
                handlerM59522Sg.sendMessageDelayed(messageObtain, 30000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YFl$wN */
    /* JADX INFO: loaded from: classes3.dex */
    public class RunnableC6968wN implements Runnable {
        private boolean AlY;

        /* JADX INFO: renamed from: Sg */
        private long f67544Sg;

        /* JADX INFO: renamed from: tN */
        private long f67545tN;

        public RunnableC6968wN(long j3, long j4, boolean z2) {
            this.f67544Sg = j3;
            this.f67545tN = j4;
            this.AlY = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.AlY) {
                C6897tN.YFl().YFl(this.f67544Sg / 1000, this.f67545tN / 1000);
            }
            YFl.this.AlY();
        }
    }

    public YFl() {
        m60138tN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        com.bytedance.sdk.openadsdk.AlY.YFl.YFl.YFl();
    }

    private void YFl(Runnable runnable) {
        if (!this.f67540eT.isAlive()) {
            m60138tN();
        }
        this.YoT.postDelayed(runnable, 1000L);
    }

    /* JADX INFO: renamed from: tN */
    private void m60138tN() {
        HandlerThread handlerThread = new HandlerThread("lifecycle", 10);
        this.f67540eT = handlerThread;
        handlerThread.start();
        this.YoT = new Handler(this.f67540eT.getLooper());
    }

    /* JADX INFO: renamed from: Sg */
    public Activity m60139Sg() {
        if (this.pDU.isEmpty()) {
            return null;
        }
        return this.pDU.getFirst();
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m60140Sg(com.bytedance.sdk.component.adexpress.YFl yFl) {
        return this.f67541nc.remove(new WeakReference(yFl));
    }

    public void YFl(com.bytedance.sdk.component.adexpress.YFl yFl) {
        this.f67541nc.add(new WeakReference<>(yFl));
    }

    public boolean YFl() {
        return this.AlY.get();
    }

    public boolean YFl(boolean z2) {
        Activity activity;
        Window window;
        return (this.f67539GA == null || (activity = this.f67539GA.get()) == null || (window = activity.getWindow()) == null) ? z2 : window.getDecorView().hasWindowFocus();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.pDU.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f67541nc != null && this.f67541nc.size() > 0) {
            for (WeakReference<com.bytedance.sdk.component.adexpress.YFl> weakReference : this.f67541nc) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().YFl(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.f67539GA != null && this.f67539GA.get() == activity) {
            this.f67539GA = null;
        }
        this.pDU.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i3 = this.NjR - 1;
        this.NjR = i3;
        if (i3 < 0) {
            this.NjR = 0;
        }
        if (ApmHelper.isIsInit()) {
            YFl(this.DSW);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        YFl(this.f67542vc);
        if (!YFl) {
            f67537Sg = System.currentTimeMillis();
            YFl = true;
        }
        this.f67539GA = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.NjR++;
        this.YoT.removeCallbacks(this.qsH);
        if (this.AlY.get()) {
            YFl(this.qsH);
        }
        this.AlY.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.NjR <= 0) {
            this.AlY.set(true);
        }
        if (YFl()) {
            YFl = false;
            com.bytedance.sdk.openadsdk.core.pDU.f66821Sg.set(false);
            f67538tN = System.currentTimeMillis();
            YFl(this.qsH);
        }
        YFl(new RunnableC6968wN(f67537Sg, f67538tN, YFl()));
    }
}
