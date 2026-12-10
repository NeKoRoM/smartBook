package com.yandex.mobile.ads.impl;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bk */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21348bk {

    /* JADX INFO: renamed from: b */
    private int f150456b;

    /* JADX INFO: renamed from: b */
    public void mo134512b() {
        this.f150456b = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m134513b(int i3) {
        this.f150456b = i3 | this.f150456b;
    }

    /* JADX INFO: renamed from: c */
    public final void m134514c() {
        this.f150456b &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    protected final boolean m134515c(int i3) {
        return (this.f150456b & i3) == i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m134516d(int i3) {
        this.f150456b = i3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m134517d() {
        return m134515c(DriveFile.MODE_READ_ONLY);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m134518e() {
        return m134515c(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m134519f() {
        return m134515c(4);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m134520g() {
        return m134515c(1);
    }
}
