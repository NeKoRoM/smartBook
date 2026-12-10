package com.bytedance.sdk.component.qsH;

/* JADX INFO: loaded from: classes9.dex */
public abstract class qsH implements Comparable<qsH>, Runnable {

    /* JADX INFO: renamed from: Sg */
    private String f64585Sg;
    private int YFl;

    public qsH(String str) {
        this.YFl = 5;
        this.f64585Sg = str;
    }

    public qsH(String str, int i3) {
        this.YFl = 0;
        this.YFl = i3 == 0 ? 5 : i3;
        this.f64585Sg = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(qsH qsh) {
        if (getPriority() < qsh.getPriority()) {
            return 1;
        }
        return getPriority() >= qsh.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.f64585Sg;
    }

    public int getPriority() {
        return this.YFl;
    }

    public void setPriority(int i3) {
        this.YFl = i3;
    }
}
