package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppUpdateOptions {

    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract AppUpdateOptions mo78922a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo78923b(boolean z2);
    }

    /* JADX INFO: renamed from: c */
    public static AppUpdateOptions m78918c(int i3) {
        return m78919d(i3).mo78922a();
    }

    /* JADX INFO: renamed from: d */
    public static Builder m78919d(int i3) {
        zzv zzvVar = new zzv();
        zzvVar.m79000c(i3);
        zzvVar.mo78923b(false);
        return zzvVar;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo78920a();

    /* JADX INFO: renamed from: b */
    public abstract int mo78921b();
}
