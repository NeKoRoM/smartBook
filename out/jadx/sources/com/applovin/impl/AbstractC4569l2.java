package com.applovin.impl;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.applovin.impl.l2 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC4569l2 {

    /* JADX INFO: renamed from: a */
    private int f55955a;

    /* JADX INFO: renamed from: b */
    public void mo48190b() {
        this.f55955a = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m49365b(int i3) {
        this.f55955a = i3 | this.f55955a;
    }

    /* JADX INFO: renamed from: c */
    public final void m49366c(int i3) {
        this.f55955a = (~i3) & this.f55955a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m49367c() {
        return m49369d(DriveFile.MODE_READ_ONLY);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m49368d() {
        return m49369d(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: d */
    protected final boolean m49369d(int i3) {
        return (this.f55955a & i3) == i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m49370e(int i3) {
        this.f55955a = i3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49371e() {
        return m49369d(4);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m49372f() {
        return m49369d(1);
    }
}
