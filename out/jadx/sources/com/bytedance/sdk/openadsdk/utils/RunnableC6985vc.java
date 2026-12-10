package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.vc */
/* JADX INFO: loaded from: classes11.dex */
public class RunnableC6985vc implements InterfaceC6975eT, Runnable {
    private long AlY;
    private final YFl DSW;

    /* JADX INFO: renamed from: Sg */
    private final Activity f67573Sg;
    private boolean qsH;

    /* JADX INFO: renamed from: vc */
    private boolean f67575vc;

    /* JADX INFO: renamed from: wN */
    private long f67576wN;
    private final AtomicBoolean NjR = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tN */
    private final Handler f67574tN = new Handler(Looper.getMainLooper());
    private View YFl = AlY();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.vc$YFl */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo58077Sg();

        View YFl();
    }

    private RunnableC6985vc(Activity activity, int i3, YFl yFl) {
        this.DSW = yFl;
        this.f67573Sg = activity;
        this.AlY = i3;
    }

    private View AlY() {
        YFl yFl = this.DSW;
        if (yFl != null) {
            return yFl.YFl();
        }
        return null;
    }

    private void DSW() {
        ViewParent parent = this.YFl.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.indexOfChild(this.YFl) != viewGroup.getChildCount() - 1) {
                this.YFl.bringToFront();
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m60191Sg(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }

    public static InterfaceC6975eT YFl(Activity activity, YFl yFl) {
        int iMo59621Af = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59621Af();
        return iMo59621Af < 0 ? new InterfaceC6975eT() { // from class: com.bytedance.sdk.openadsdk.utils.vc.1
            @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
            /* JADX INFO: renamed from: Sg */
            public void mo60167Sg() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
            public void YFl() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
            public void YFl(long j3) {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
            /* JADX INFO: renamed from: tN */
            public void mo60168tN() {
            }
        } : new RunnableC6985vc(activity, Math.min(iMo59621Af, 50) * 1000, yFl);
    }

    private void YFl(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: renamed from: vc */
    private void m60192vc() {
        Activity activity;
        View childAt;
        if (this.f67575vc || (activity = this.f67573Sg) == null || activity.isFinishing() || this.f67573Sg.isDestroyed()) {
            return;
        }
        if (this.YFl == null) {
            this.YFl = AlY();
        }
        View view = this.YFl;
        if (view != null) {
            if (m60191Sg(view)) {
                YFl(this.YFl);
                View view2 = this.YFl;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.YFl).getChildAt(0)) != null && m60191Sg(childAt)) {
                    YFl(childAt);
                }
                YFl yFl = this.DSW;
                if (yFl != null) {
                    yFl.mo58077Sg();
                }
            }
            DSW();
        }
        this.f67575vc = true;
    }

    /* JADX INFO: renamed from: wN */
    private void m60193wN() {
        this.qsH = false;
        this.f67576wN = SystemClock.elapsedRealtime();
        Handler handler = this.f67574tN;
        if (handler != null) {
            handler.postDelayed(this, this.AlY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
    /* JADX INFO: renamed from: Sg */
    public void mo60167Sg() {
        if (this.f67576wN <= 0 || this.f67575vc) {
            return;
        }
        if (!this.qsH) {
            this.AlY -= SystemClock.elapsedRealtime() - this.f67576wN;
        }
        this.qsH = true;
        if (this.AlY <= 0) {
            m60192vc();
            return;
        }
        Handler handler = this.f67574tN;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
    public void YFl() {
        if (this.f67576wN == 0 || !this.qsH) {
            return;
        }
        m60193wN();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
    public void YFl(long j3) {
        if (this.NjR.compareAndSet(false, true)) {
            if (j3 < 0) {
                j3 = 0;
            }
            this.AlY += j3;
            m60193wN();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        m60192vc();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT
    /* JADX INFO: renamed from: tN */
    public void mo60168tN() {
        if (this.f67575vc) {
            return;
        }
        this.f67575vc = true;
        Handler handler = this.f67574tN;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
            }
        }
    }
}
