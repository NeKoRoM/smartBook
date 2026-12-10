package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes12.dex */
public class DispatchGroup {

    /* JADX INFO: renamed from: a */
    private int f131295a = 0;

    /* JADX INFO: renamed from: b */
    private Runnable f131296b;

    /* JADX INFO: renamed from: d */
    private void m119743d() {
        Runnable runnable;
        if (this.f131295a > 0 || (runnable = this.f131296b) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m119744a() {
        this.f131295a++;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m119745b() {
        this.f131295a--;
        m119743d();
    }

    /* JADX INFO: renamed from: c */
    public void m119746c(Runnable runnable) {
        this.f131296b = runnable;
        m119743d();
    }
}
