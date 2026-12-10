package com.bytedance.sdk.openadsdk.VOe.YFl;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.VOe.YFl.Sg */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC6284Sg {
    private final AtomicLong AlY;
    private final int DSW;
    private volatile boolean NjR = false;

    /* JADX INFO: renamed from: Sg */
    protected Wwa f65259Sg;
    protected WeakReference<View> YFl;
    private final Integer qsH;

    /* JADX INFO: renamed from: tN */
    protected final AtomicBoolean f65260tN;

    /* JADX INFO: renamed from: vc */
    private final C6287wN.YFl f65261vc;

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f65262wN;

    public AbstractC6284Sg(Integer num, View view, Wwa wwa, int i3, C6287wN.YFl yFl) {
        this.qsH = num;
        this.DSW = i3;
        this.f65259Sg = wwa;
        this.f65261vc = yFl;
        YFl(view);
        this.f65260tN = new AtomicBoolean(false);
        this.AlY = new AtomicLong(-1L);
        this.f65262wN = new AtomicBoolean(false);
    }

    public static AbstractC6284Sg YFl(boolean z2, Integer num, View view, Wwa wwa, C6287wN.YFl yFl) {
        return z2 ? new qsH(num, view, wwa, yFl) : new C6285tN(num, view, wwa, yFl);
    }

    protected void AlY() {
        if (this.f65262wN.compareAndSet(false, true)) {
            AlY.YFl(this.f65259Sg, m58001wN(), this.f65261vc);
        }
    }

    public void DSW() {
        if (NjR()) {
            return;
        }
        if (!this.f65260tN.get()) {
            qsH();
        } else if (!this.AlY.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.AlY.get() >= this.DSW) {
            AlY();
        }
    }

    /* JADX INFO: renamed from: GA */
    public void m57994GA() {
        this.f65260tN.set(false);
        qsH();
    }

    public boolean NjR() {
        return this.f65262wN.get();
    }

    /* JADX INFO: renamed from: Sg */
    public int m57995Sg() {
        if (NjR()) {
            return 1;
        }
        WeakReference<View> weakReference = this.YFl;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.NjR) {
            return 3;
        }
        if (m57997eT().equals(view.getTag(33554433))) {
            return (m57997eT().equals(view.getTag(33554433)) && mo57999tN()) ? 1 : 2;
        }
        m57998nc();
        C6287wN.m58004Sg(m57997eT());
        return 3;
    }

    /* JADX INFO: renamed from: Sg */
    protected abstract void mo57996Sg(int i3);

    public void YFl() {
        if (this.f65260tN.compareAndSet(false, true)) {
            DSW.YFl(this);
        }
    }

    public void YFl(int i3) {
        if (i3 == 4) {
            YFl();
            return;
        }
        if (i3 == 8) {
            m57994GA();
        } else if (i3 == 9) {
            AlY();
        } else {
            mo57996Sg(i3);
        }
    }

    public void YFl(View view) {
        if (view != null) {
            view.setTag(33554433, m57997eT());
        }
        this.YFl = new WeakReference<>(view);
    }

    public boolean YoT() {
        return this.f65260tN.get();
    }

    /* JADX INFO: renamed from: eT */
    public Integer m57997eT() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: nc */
    public void m57998nc() {
        this.NjR = true;
        DSW.m57993Sg(this);
    }

    public void qsH() {
        this.AlY.set(-1L);
    }

    /* JADX INFO: renamed from: tN */
    protected abstract boolean mo57999tN();

    /* JADX INFO: renamed from: vc */
    public abstract int mo58000vc();

    /* JADX INFO: renamed from: wN */
    protected YFl m58001wN() {
        WeakReference<View> weakReference = this.YFl;
        if (weakReference == null) {
            return new YFl(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new YFl(0, 0, 0.0f) : new YFl(view.getWidth(), view.getHeight(), view.getAlpha());
    }
}
