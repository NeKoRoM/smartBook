package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.g */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC3645g {
    /* JADX INFO: renamed from: a */
    public static void m42283a(WorkLauncher workLauncher, StartStopToken workSpecId) {
        Intrinsics.m151744j(workSpecId, "workSpecId");
        workLauncher.mo42068c(workSpecId, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m42284b(WorkLauncher workLauncher, StartStopToken workSpecId) {
        Intrinsics.m151744j(workSpecId, "workSpecId");
        workLauncher.mo42069d(workSpecId, -512);
    }

    /* JADX INFO: renamed from: c */
    public static void m42285c(WorkLauncher workLauncher, StartStopToken workSpecId, int i3) {
        Intrinsics.m151744j(workSpecId, "workSpecId");
        workLauncher.mo42069d(workSpecId, i3);
    }
}
