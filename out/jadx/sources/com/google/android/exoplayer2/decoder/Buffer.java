package com.google.android.exoplayer2.decoder;

import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public abstract class Buffer {

    /* JADX INFO: renamed from: b */
    private int f75005b;

    /* JADX INFO: renamed from: a */
    public final void m69042a(int i3) {
        this.f75005b = i3 | this.f75005b;
    }

    /* JADX INFO: renamed from: b */
    public void mo69043b() {
        this.f75005b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m69044c(int i3) {
        this.f75005b = (~i3) & this.f75005b;
    }

    /* JADX INFO: renamed from: d */
    protected final boolean m69045d(int i3) {
        return (this.f75005b & i3) == i3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m69046e() {
        return m69045d(DriveFile.MODE_READ_ONLY);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m69047g() {
        return m69045d(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m69048h() {
        return m69045d(4);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m69049i() {
        return m69045d(134217728);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m69050j() {
        return m69045d(1);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m69051k() {
        return m69045d(DriveFile.MODE_WRITE_ONLY);
    }

    /* JADX INFO: renamed from: l */
    public final void m69052l(int i3) {
        this.f75005b = i3;
    }
}
