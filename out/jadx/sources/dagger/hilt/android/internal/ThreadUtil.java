package dagger.hilt.android.internal;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class ThreadUtil {

    /* JADX INFO: renamed from: a */
    private static Thread f162329a;

    /* JADX INFO: renamed from: a */
    public static void m143732a() {
        if (!m143733b()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m143733b() {
        if (f162329a == null) {
            f162329a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f162329a;
    }
}
